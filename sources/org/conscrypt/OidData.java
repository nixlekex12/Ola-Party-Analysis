package org.conscrypt;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes12.dex */
final class OidData {
    private static final Map<String, String> OID_TO_NAME_MAP = null;

    static {
        HashMap r0 = new HashMap();
        OID_TO_NAME_MAP = r0;
        r0.put("1.2.840.113549.1.1.2", "MD2withRSA");
        r0.put("1.2.840.113549.1.1.4", "MD5withRSA");
        r0.put("1.2.840.113549.1.1.5", "SHA1withRSA");
        r0.put("1.2.840.10040.4.3", "SHA1withDSA");
        r0.put("1.2.840.10045.4.1", "SHA1withECDSA");
        r0.put("1.2.840.113549.1.1.14", "SHA224withRSA");
        r0.put("1.2.840.113549.1.1.11", "SHA256withRSA");
        r0.put("1.2.840.113549.1.1.12", "SHA384withRSA");
        r0.put("1.2.840.113549.1.1.13", "SHA512withRSA");
        r0.put("2.16.840.1.101.3.4.3.1", "SHA224withDSA");
        r0.put("2.16.840.1.101.3.4.3.2", "SHA256withDSA");
        r0.put("1.2.840.10045.4.3.1", "SHA224withECDSA");
        r0.put("1.2.840.10045.4.3.2", "SHA256withECDSA");
        r0.put("1.2.840.10045.4.3.3", "SHA384withECDSA");
        r0.put("1.2.840.10045.4.3.4", "SHA512withECDSA");
    }

    private OidData() {
    }

    public static String oidToAlgorithmName(String r1) {
        return OID_TO_NAME_MAP.get(r1);
    }
}
