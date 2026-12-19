package org.conscrypt;

import java.security.PublicKey;
import java.security.cert.X509Certificate;
import java.security.interfaces.ECPublicKey;
import java.security.interfaces.RSAPublicKey;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes12.dex */
public final class CertificatePriorityComparator implements Comparator<X509Certificate> {
    private static final Map<String, Integer> ALGORITHM_OID_PRIORITY_MAP = null;
    private static final Integer PRIORITY_MD5 = null;
    private static final Integer PRIORITY_SHA1 = null;
    private static final Integer PRIORITY_SHA224 = null;
    private static final Integer PRIORITY_SHA256 = null;
    private static final Integer PRIORITY_SHA384 = null;
    private static final Integer PRIORITY_SHA512 = null;
    private static final Integer PRIORITY_UNKNOWN = null;

    static {
        PRIORITY_MD5 = 6;
        PRIORITY_SHA1 = 5;
        PRIORITY_SHA224 = 4;
        PRIORITY_SHA256 = 3;
        PRIORITY_SHA384 = 2;
        PRIORITY_SHA512 = 1;
        PRIORITY_UNKNOWN = -1;
        HashMap r6 = new HashMap();
        ALGORITHM_OID_PRIORITY_MAP = r6;
        r6.put("1.2.840.113549.1.1.13", 1);
        r6.put("1.2.840.113549.1.1.12", 2);
        r6.put("1.2.840.113549.1.1.11", 3);
        r6.put("1.2.840.113549.1.1.14", 4);
        r6.put("1.2.840.113549.1.1.5", 5);
        r6.put("1.2.840.113549.1.1.4", 6);
        r6.put("1.2.840.10045.4.3.4", 1);
        r6.put("1.2.840.10045.4.3.3", 2);
        r6.put("1.2.840.10045.4.3.2", 3);
        r6.put("1.2.840.10045.4.3.1", 4);
        r6.put("1.2.840.10045.4.1", 5);
    }

    public CertificatePriorityComparator() {
    }

    private int compareKeyAlgorithm(PublicKey r1, PublicKey r2) {
        String r3 = r1.getAlgorithm();
        if (r3.equalsIgnoreCase(r2.getAlgorithm()) == false) goto L7;
        return 0;
    L7:
        if ("EC".equalsIgnoreCase(r3) == false) goto L10;
        return 1;
    L10:
        return -1;
    }

    private int compareKeySize(PublicKey r3, PublicKey r4) {
        if (r3.getAlgorithm().equalsIgnoreCase(r4.getAlgorithm()) == false) goto L7;
        return getKeySize(r3) - getKeySize(r4);
    L7:
        throw new IllegalArgumentException("Keys are not of the same type");
    }

    private int compareSignatureAlgorithm(X509Certificate r2, X509Certificate r3) {
        Map<String, Integer> r0 = ALGORITHM_OID_PRIORITY_MAP;
        Integer r4 = r0.get(r2.getSigAlgOID());
        Integer r5 = r0.get(r3.getSigAlgOID());
        if (r4 != null) goto L5;
        r4 = PRIORITY_UNKNOWN;
    L5:
        if (r5 != null) goto L8;
        r5 = PRIORITY_UNKNOWN;
    L8:
        return r5.intValue() - r4.intValue();
    }

    private int compareStrength(X509Certificate r4, X509Certificate r5) {
        PublicKey r0 = r4.getPublicKey();
        PublicKey r1 = r5.getPublicKey();
        int r2 = compareKeyAlgorithm(r0, r1);
        if (r2 == 0) goto L5;
        return r2;
    L5:
        int r3 = compareKeySize(r0, r1);
        if (r3 == 0) goto L9;
        return r3;
    L9:
        return compareSignatureAlgorithm(r4, r5);
    }

    private int getKeySize(PublicKey r4) {
        if ((r4 instanceof ECPublicKey) == false) goto L7;
        return ((ECPublicKey) r4).getParams().getCurve().getField().getFieldSize();
    L7:
        if ((r4 instanceof RSAPublicKey) == false) goto L11;
        return ((RSAPublicKey) r4).getModulus().bitLength();
    L11:
        throw new IllegalArgumentException("Unsupported public key type: " + r4.getClass().getName());
    }

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(X509Certificate r1, X509Certificate r2) {
        return compare2(r1, r2);
    }

    /* JADX INFO: renamed from: compare, reason: avoid collision after fix types in other method */
    public int compare2(X509Certificate r4, X509Certificate r5) {
        boolean r0 = r4.getSubjectDN().equals(r4.getIssuerDN());
        boolean r1 = r5.getSubjectDN().equals(r5.getIssuerDN());
        if (r0 == r1) goto L8;
        if (r1 == false) goto L6;
        return 1;
    L6:
        return -1;
    L8:
        int r2 = compareStrength(r5, r4);
        if (r2 == 0) goto L11;
        return r2;
    L11:
        Date r3 = r4.getNotAfter();
        int r6 = r5.getNotAfter().compareTo(r3);
        if (r6 == 0) goto L14;
        return r6;
    L14:
        Date r7 = r4.getNotBefore();
        return r5.getNotBefore().compareTo(r7);
    }
}
