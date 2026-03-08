-- Credit Card Origination System Database Initialization
-- Run this script against your PostgreSQL instance before starting the services

CREATE USER creditcard WITH PASSWORD 'creditcard123';

CREATE DATABASE creditcard_application OWNER creditcard;
CREATE DATABASE creditcard_kyc OWNER creditcard;
CREATE DATABASE creditcard_fraud OWNER creditcard;
CREATE DATABASE creditcard_credit OWNER creditcard;
CREATE DATABASE creditcard_income OWNER creditcard;
CREATE DATABASE creditcard_issuance OWNER creditcard;

GRANT ALL PRIVILEGES ON DATABASE creditcard_application TO creditcard;
GRANT ALL PRIVILEGES ON DATABASE creditcard_kyc TO creditcard;
GRANT ALL PRIVILEGES ON DATABASE creditcard_fraud TO creditcard;
GRANT ALL PRIVILEGES ON DATABASE creditcard_credit TO creditcard;
GRANT ALL PRIVILEGES ON DATABASE creditcard_income TO creditcard;
GRANT ALL PRIVILEGES ON DATABASE creditcard_issuance TO creditcard;
