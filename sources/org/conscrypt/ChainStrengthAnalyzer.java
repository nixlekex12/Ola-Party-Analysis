package org.conscrypt;

import java.security.PublicKey;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.security.interfaces.DSAPublicKey;
import java.security.interfaces.ECPublicKey;
import java.security.interfaces.RSAPublicKey;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes12.dex */
public final class ChainStrengthAnalyzer {
    private static final String[] SIGNATURE_ALGORITHM_OID_BLACKLIST = null;

    static {
        SIGNATURE_ALGORITHM_OID_BLACKLIST = new String[]{"1.2.840.113549.1.1.2", "1.2.840.113549.1.1.3", "1.2.840.113549.1.1.4", "1.2.840.113549.1.1.5", "1.2.840.10040.4.3", "1.2.840.10045.4.1"};
    }

    public ChainStrengthAnalyzer() {
    }

    public static final void check(List<X509Certificate> r4) throws CertificateException {
        Iterator<X509Certificate> r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L11;
        X509Certificate r0 = r5.next();
        checkCert(r0);     // Catch: CertificateException -> L8
    L8:
        e = move-exception;
        throw new CertificateException("Unacceptable certificate: " + r0.getSubjectX500Principal(), e);
    }

    public static final void check(X509Certificate[] r4) throws CertificateException {
        int r0 = r4.length;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L10;
        X509Certificate r2 = r4[r1];
        checkCert(r2);     // Catch: CertificateException -> L7
        r1 = r1 + 1;
    L7:
        e = move-exception;
        throw new CertificateException("Unacceptable certificate: " + r2.getSubjectX500Principal(), e);
    }

    public static final void checkCert(X509Certificate r0) throws CertificateException {
        checkKeyLength(r0);
        checkSignatureAlgorithm(r0);
    }

    private static void checkKeyLength(X509Certificate r3) throws CertificateException {
        PublicKey r4 = r3.getPublicKey();
        if ((r4 instanceof RSAPublicKey) == false) goto L10;
        if (((RSAPublicKey) r4).getModulus().bitLength() < 1024) goto L8;
        return;
    L8:
        throw new CertificateException("RSA modulus is < 1024 bits");
    L10:
        if ((r4 instanceof ECPublicKey) == false) goto L17;
        if (((ECPublicKey) r4).getParams().getCurve().getField().getFieldSize() < 160) goto L15;
        return;
    L15:
        throw new CertificateException("EC key field size is < 160 bits");
    L17:
        if ((r4 instanceof DSAPublicKey) == false) goto L25;
        DSAPublicKey r5 = (DSAPublicKey) r4;
        int r0 = r5.getParams().getP().bitLength();
        int r6 = r5.getParams().getQ().bitLength();
        if (r0 < 1024) goto L23;
        if (r6 < 160) goto L23;
        return;
    L23:
        throw new CertificateException("DSA key length is < (1024, 160) bits");
    L25:
        throw new CertificateException("Rejecting unknown key class " + r4.getClass().getName());
    }

    private static void checkSignatureAlgorithm(X509Certificate r4) throws CertificateException {
        String r5 = r4.getSigAlgOID();
        String[] r0 = SIGNATURE_ALGORITHM_OID_BLACKLIST;
        int r1 = r0.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L9;
        if (r5.equals(r0[r2]) == true) goto L8;
        r2 = r2 + 1;
        goto L3
    L8:
        throw new CertificateException("Signature uses an insecure hash function: " + r5);
    }
}
