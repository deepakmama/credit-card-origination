package me.anichakra.poc.creditcard.prove.service.impl;

import me.anichakra.poc.creditcard.prove.domain.ProveVerification;
import me.anichakra.poc.creditcard.prove.service.ProveSimulatorService;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class DefaultProveSimulatorService implements ProveSimulatorService {

    // Key: "digits-only-phone:ssn4"
    private static final Map<String, ProveVerification> IDENTITY_MAP = new HashMap<>();

    static {
        ProveVerification alice = new ProveVerification();
        alice.setPhone("617-555-0001");
        alice.setFirstName("Alice");
        alice.setLastName("Johnson");
        alice.setSsn("123-45-6789");
        alice.setDob("1988-04-15");
        alice.setAddress("12 Beacon St, Boston, MA 02108");
        alice.setEmail("alice.johnson@example.com");
        alice.setVerificationStatus("VERIFIED");
        IDENTITY_MAP.put("6175550001:6789", alice);

        ProveVerification robert = new ProveVerification();
        robert.setPhone("617-555-0002");
        robert.setFirstName("Robert");
        robert.setLastName("Chen");
        robert.setSsn("333-33-3333");
        robert.setDob("1975-09-20");
        robert.setAddress("88 Newbury St, Boston, MA 02116");
        robert.setEmail("robert.chen@example.com");
        robert.setVerificationStatus("VERIFIED");
        IDENTITY_MAP.put("6175550002:3333", robert);

        ProveVerification maria = new ProveVerification();
        maria.setPhone("617-555-0003");
        maria.setFirstName("Maria");
        maria.setLastName("Garcia");
        maria.setSsn("555-55-5555");
        maria.setDob("1999-03-10");
        maria.setAddress("45 Commonwealth Ave, Boston, MA 02116");
        maria.setEmail("maria.garcia@example.com");
        maria.setVerificationStatus("VERIFIED");
        IDENTITY_MAP.put("6175550003:5555", maria);

        ProveVerification james = new ProveVerification();
        james.setPhone("617-555-0004");
        james.setFirstName("James");
        james.setLastName("Park");
        james.setSsn("444-44-4444");
        james.setDob("1982-07-28");
        james.setAddress("200 State St, Boston, MA 02109");
        james.setEmail("james.park@example.com");
        james.setVerificationStatus("VERIFIED");
        IDENTITY_MAP.put("6175550004:4444", james);

        ProveVerification deepak = new ProveVerification();
        deepak.setPhone("617-555-0005");
        deepak.setFirstName("Deepak");
        deepak.setLastName("Nayak");
        deepak.setSsn("987-65-4321");
        deepak.setDob("1985-11-22");
        deepak.setAddress("500 Boylston St, Boston, MA 02116");
        deepak.setEmail("deepak.nayak@example.com");
        deepak.setVerificationStatus("VERIFIED");
        IDENTITY_MAP.put("6175550005:4321", deepak);

        ProveVerification sarah = new ProveVerification();
        sarah.setPhone("617-555-0006");
        sarah.setFirstName("Sarah");
        sarah.setLastName("Mitchell");
        sarah.setSsn("246-80-1357");
        sarah.setDob("1992-06-05");
        sarah.setAddress("77 Summer St, Boston, MA 02110");
        sarah.setEmail("sarah.mitchell@example.com");
        sarah.setVerificationStatus("VERIFIED");
        IDENTITY_MAP.put("6175550006:1357", sarah);

        ProveVerification david = new ProveVerification();
        david.setPhone("617-555-0007");
        david.setFirstName("David");
        david.setLastName("Kim");
        david.setSsn("135-79-2468");
        david.setDob("1978-02-14");
        david.setAddress("1 Financial Center, Boston, MA 02111");
        david.setEmail("david.kim@example.com");
        david.setVerificationStatus("VERIFIED");
        IDENTITY_MAP.put("6175550007:2468", david);

        ProveVerification priya = new ProveVerification();
        priya.setPhone("617-555-0008");
        priya.setFirstName("Priya");
        priya.setLastName("Nair");
        priya.setSsn("112-23-3344");
        priya.setDob("1990-08-30");
        priya.setAddress("300 Atlantic Ave, Boston, MA 02210");
        priya.setEmail("priya.nair@example.com");
        priya.setVerificationStatus("VERIFIED");
        IDENTITY_MAP.put("6175550008:3344", priya);
    }

    private String normalize(String phone) {
        return phone == null ? "" : phone.replaceAll("[^0-9]", "");
    }

    @Override
    public ProveVerification lookupByPhoneAndSsn4(String phone, String ssn4) {
        String key = normalize(phone) + ":" + ssn4;
        if (IDENTITY_MAP.containsKey(key)) {
            return IDENTITY_MAP.get(key);
        }
        ProveVerification notFound = new ProveVerification();
        notFound.setPhone(phone);
        notFound.setVerificationStatus("NOT_FOUND");
        return notFound;
    }
}
