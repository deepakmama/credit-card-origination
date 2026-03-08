# Credit Card Origination System — Backend

A microservices-based Credit Card Loan Origination System (LOS) built on the **PILOT framework** with Spring Boot 2.5. The system orchestrates a full underwriting pipeline from application submission through card issuance and post-issuance steps.

---

## Architecture

Eight Spring Boot microservices communicate via REST. The `cc-application-service` acts as the orchestrator, calling downstream services sequentially through the pipeline.

```
┌─────────────────────────────────────────────────────────────┐
│                   cc-application-service :8100              │
│                    (Orchestrator + API Gateway)              │
└──────┬──────────────────────────────────────────────────────┘
       │  Pipeline (automatic, synchronous)
       ▼
  ┌─────────┐   ┌──────────┐   ┌──────────┐   ┌──────────┐   ┌──────────┐
  │  KYC    │──▶│  Fraud   │──▶│  Credit  │──▶│  Income  │──▶│  Card    │
  │ :8101   │   │  :8102   │   │  :8103   │   │  :8104   │   │ Issuance │
  └─────────┘   └──────────┘   └──────────┘   └──────────┘   │  :8105   │
                                                               └──────────┘
       │  Post-Issuance (customer-triggered)
       ▼
  ┌─────────────────┐   ┌──────────────────────┐
  │  Auth User      │   │  Balance Transfer     │
  │  :8106          │   │  :8107                │
  └─────────────────┘   └──────────────────────┘
```

### Services

| Service | Port | Database | Responsibility |
|---------|------|----------|----------------|
| `cc-application-service` | 8100 | `creditcard_application` | Orchestrator, REST API gateway |
| `cc-kyc-service` | 8101 | `creditcard_kyc` | Identity & watchlist verification |
| `cc-fraud-detection-service` | 8102 | `creditcard_fraud` | Fraud scoring |
| `cc-credit-decisioning-service` | 8103 | `creditcard_credit` | Drools rules + credit bureau simulation |
| `cc-income-verification-service` | 8104 | `creditcard_income` | Argyle income verification simulation |
| `cc-card-issuance-service` | 8105 | `creditcard_issuance` | Card number generation |
| `cc-auth-user-service` | 8106 | `creditcard_auth_user` | Authorized user enrollment |
| `cc-balance-transfer-service` | 8107 | `creditcard_balance_transfer` | Balance transfer initiation |

---

## Pipeline

### Automatic Pipeline (triggered on submission)

```
SUBMITTED → KYC_REVIEW → FRAUD_SCREENING → CREDIT_REVIEW → INCOME_VERIFICATION → CARD_ISSUED
                                                                                  (or DENIED / MANUAL_REVIEW)
```

### Post-Issuance Steps (customer-triggered)

```
CARD_ISSUED ──▶ AUTH_USER_ADDED    ──▶ BALANCE_TRANSFER_INITIATED  (BALANCE_TRANSFER cards only)
            └──▶ AUTH_USER_SKIPPED ──▶ BALANCE_TRANSFER_INITIATED
```

### Card Types

| Card Type | Pipeline | Post-Issuance |
|-----------|----------|---------------|
| `CASH_BACK` | Full 5-step | Auth User only |
| `BALANCE_TRANSFER` | Full 5-step | Auth User + Balance Transfer |
| `NEW_TO_CREDIT` | Full 5-step | Auth User only |

---

## Prerequisites

- Java 11
- Maven 3.6+
- PostgreSQL 14+

---

## Database Setup

Create all databases and grant privileges (run as a PostgreSQL superuser):

```sql
CREATE USER creditcard WITH PASSWORD 'creditcard123';

CREATE DATABASE creditcard_application    OWNER creditcard;
CREATE DATABASE creditcard_kyc            OWNER creditcard;
CREATE DATABASE creditcard_fraud          OWNER creditcard;
CREATE DATABASE creditcard_credit         OWNER creditcard;
CREATE DATABASE creditcard_income         OWNER creditcard;
CREATE DATABASE creditcard_issuance       OWNER creditcard;
CREATE DATABASE creditcard_auth_user      OWNER creditcard;
CREATE DATABASE creditcard_balance_transfer OWNER creditcard;
```

Or run the provided init script:

```bash
psql -U postgres -f docker/init-databases.sql
```

Hibernate DDL is set to `update` — tables are created automatically on first startup.

---

## Build

```bash
JAVA_HOME=$(/usr/libexec/java_home -v 11) mvn clean install -DskipTests
```

---

## Running the Services

Start each service from its module directory, or use the built JARs:

```bash
JAVA_HOME=$(/usr/libexec/java_home -v 11) java -jar cc-kyc-service/target/cc-kyc-service-1.0.0-SNAPSHOT.jar &
JAVA_HOME=$(/usr/libexec/java_home -v 11) java -jar cc-fraud-detection-service/target/cc-fraud-detection-service-1.0.0-SNAPSHOT.jar &
JAVA_HOME=$(/usr/libexec/java_home -v 11) java -jar cc-credit-decisioning-service/target/cc-credit-decisioning-service-1.0.0-SNAPSHOT.jar &
JAVA_HOME=$(/usr/libexec/java_home -v 11) java -jar cc-income-verification-service/target/cc-income-verification-service-1.0.0-SNAPSHOT.jar &
JAVA_HOME=$(/usr/libexec/java_home -v 11) java -jar cc-card-issuance-service/target/cc-card-issuance-service-1.0.0-SNAPSHOT.jar &
JAVA_HOME=$(/usr/libexec/java_home -v 11) java -jar cc-auth-user-service/target/cc-auth-user-service-1.0.0-SNAPSHOT.jar &
JAVA_HOME=$(/usr/libexec/java_home -v 11) java -jar cc-balance-transfer-service/target/cc-balance-transfer-service-1.0.0-SNAPSHOT.jar &
JAVA_HOME=$(/usr/libexec/java_home -v 11) java -jar cc-application-service/target/cc-application-service-1.0.0-SNAPSHOT.jar &
```

Start downstream services (8101–8107) before the application service (8100).

---

## API Reference

All endpoints are served by `cc-application-service` at `http://localhost:8100/cc-application-service/1.0`.

### Applications

| Method | Path | Description |
|--------|------|-------------|
| `POST` | `/card-application` | Submit a new application (triggers pipeline) |
| `GET` | `/card-application` | List all applications |
| `GET` | `/card-application/{id}` | Get application by ID |
| `POST` | `/card-application/{id}/reprocess` | Reprocess DENIED or MANUAL_REVIEW application |

### Post-Issuance

| Method | Path | Description |
|--------|------|-------------|
| `POST` | `/card-application/{id}/auth-user` | Add authorized user |
| `POST` | `/card-application/{id}/auth-user/skip` | Skip authorized user step |
| `POST` | `/card-application/{id}/balance-transfer` | Initiate balance transfer (BALANCE_TRANSFER cards only) |

### Documents

| Method | Path | Description |
|--------|------|-------------|
| `POST` | `/card-application/{id}/documents` | Upload a document |
| `GET` | `/card-application/{id}/documents` | List documents for an application |

### Example: Submit Application

```bash
curl -X POST http://localhost:8100/cc-application-service/1.0/card-application \
  -H "Content-Type: application/json" \
  -d '{
    "applicant": {
      "firstName": "Jane",
      "lastName": "Smith",
      "ssn": "123-45-6789",
      "dob": "1988-04-15",
      "email": "jane@example.com",
      "phone": "555-100-2000",
      "address": "100 Main St, Boston, MA",
      "employmentType": "EMPLOYED",
      "employerName": "Acme Corp",
      "annualIncome": 95000,
      "monthlyHousingPayment": 1500,
      "existingBankRelationship": true
    },
    "cardRequest": {
      "cardType": "CASH_BACK",
      "requestedCreditLimit": 5000
    }
  }'
```

### Example: Add Authorized User

```bash
curl -X POST http://localhost:8100/cc-application-service/1.0/card-application/{id}/auth-user \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "John",
    "lastName": "Smith",
    "dob": "1990-06-01",
    "relationship": "SPOUSE",
    "email": "john@example.com"
  }'
```

### Example: Initiate Balance Transfer

```bash
curl -X POST http://localhost:8100/cc-application-service/1.0/card-application/{id}/balance-transfer
```

---

## Test SSNs

The simulators use SSN patterns to produce deterministic outcomes:

| SSN | Credit Score | Outcome |
|-----|-------------|---------|
| `123-45-6789` | 750 | Approved → CARD_ISSUED |
| `444-44-4444` | 800 | Approved → CARD_ISSUED |
| `333-33-3333` | 720 | Approved → CARD_ISSUED (medium KYC risk) |
| `555-55-5555` | 610 | Borderline → may be MANUAL_REVIEW |
| `222-22-2222` | — | Fraud score 55 → APPROVE |
| `000-00-0000` | — | Identity fails KYC → DENIED |
| `999-99-9999` | — | Watchlist match → DENIED |

---

## Application Status Flow

```
SUBMITTED
    │
    ├─▶ KYC_REVIEW ──(fail)──▶ DENIED
    │       │
    │   FRAUD_SCREENING ──(score > 80)──▶ DENIED
    │       │
    │   CREDIT_REVIEW ──(denied)──▶ DENIED
    │       │              └──(manual)──▶ MANUAL_REVIEW
    │   INCOME_VERIFICATION ──(decline)──▶ DENIED
    │       │                └──(manual)──▶ MANUAL_REVIEW
    │   CARD_ISSUED
    │       │
    │       ├─▶ AUTH_USER_ADDED ──▶ BALANCE_TRANSFER_INITIATED (BT cards)
    │       └─▶ AUTH_USER_SKIPPED ──▶ BALANCE_TRANSFER_INITIATED (BT cards)
    │
    └── MANUAL_REVIEW ──(reprocess)──▶ [pipeline restart]
```

---

## PILOT Framework Patterns

- `@Microservice` on main class — bootstraps via `MicroserviceApplication.start(args)`
- `@CommandService` / `@QueryService` — CQRS write/read separation
- `@ApplicationService` — for cross-service orchestration (uses PostConsumers)
- `@EnableRestConsumers` + YAML config → `@Inject @Named("name") PostConsumer<K,V>`
- Context path auto-derived from `artifactId`: `/{artifactId}/{major}.{minor}`
