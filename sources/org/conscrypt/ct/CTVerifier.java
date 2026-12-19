package org.conscrypt.ct;

import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.conscrypt.NativeCrypto;
import org.conscrypt.OpenSSLX509Certificate;

/* JADX INFO: loaded from: classes12.dex */
public class CTVerifier {
    private final CTLogStore store;

    public CTVerifier(CTLogStore r1) {
        this.store = r1;
    }

    private List<SignedCertificateTimestamp> getSCTsFromOCSPResponse(byte[] r11, OpenSSLX509Certificate[] r12) {
        if (r11 == null) goto L15;
        if (r12.length < 2) goto L15;
        byte[] r13 = NativeCrypto.get_ocsp_single_extension(r11, "1.3.6.1.4.1.11129.2.4.5", r12[0].getContext(), r12[0], r12[1].getContext(), r12[1]);
        if (r13 == null) goto L9;
        return getSCTsFromSCTList(Serialization.readDEROctetString(Serialization.readDEROctetString(r13)), SignedCertificateTimestamp.Origin.OCSP_RESPONSE);
    L13:
        return Collections.emptyList();
    L9:
        return Collections.emptyList();
    L15:
        return Collections.emptyList();
    }

    private static List<SignedCertificateTimestamp> getSCTsFromSCTList(byte[] r4, SignedCertificateTimestamp.Origin r5) {
        if (r4 != null) goto L16;
        return Collections.emptyList();
    L16:
        byte[][] r6 = Serialization.readList(r4, 2, 2);     // Catch: SerializationException -> L13
        ArrayList r0 = new ArrayList();
        int r1 = r6.length;
        int r2 = 0;
    L8:
        if (r2 >= r1) goto L12;
        r0.add(SignedCertificateTimestamp.decode(r6[r2], r5));     // Catch: SerializationException -> L15
    L11:
        r2 = r2 + 1;
        goto L8
    L12:
        return r0;
    L14:
        return Collections.emptyList();
    }

    private List<SignedCertificateTimestamp> getSCTsFromTLSExtension(byte[] r2) {
        return getSCTsFromSCTList(r2, SignedCertificateTimestamp.Origin.TLS_EXTENSION);
    }

    private List<SignedCertificateTimestamp> getSCTsFromX509Extension(OpenSSLX509Certificate r2) {
        byte[] r3 = r2.getExtensionValue("1.3.6.1.4.1.11129.2.4.2");
        if (r3 == null) goto L5;
        return getSCTsFromSCTList(Serialization.readDEROctetString(Serialization.readDEROctetString(r3)), SignedCertificateTimestamp.Origin.EMBEDDED);
    L9:
        return Collections.emptyList();
    L5:
        return Collections.emptyList();
    }

    private void markSCTsAsInvalid(List<SignedCertificateTimestamp> r4, CTVerificationResult r5) {
        Iterator<SignedCertificateTimestamp> r6 = r4.iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        r5.add(new VerifiedSCT(r6.next(), VerifiedSCT.Status.INVALID_SCT));
        goto L4
    }

    private void verifyEmbeddedSCTs(List<SignedCertificateTimestamp> r4, OpenSSLX509Certificate[] r5, CTVerificationResult r6) {
        if (r4.isEmpty() == false) goto L5;
        return;
    L5:
        CertificateEntry r0 = null;
        if (r5.length >= 2) goto L19;
    L11:
        if (r0 != null) goto L14;
        markSCTsAsInvalid(r4, r6);
        return;
    L14:
        Iterator<SignedCertificateTimestamp> r7 = r4.iterator();
    L16:
        if (r7.hasNext() == false) goto L18;
        SignedCertificateTimestamp r8 = r7.next();
        r6.add(new VerifiedSCT(r8, verifySingleSCT(r8, r0)));
        goto L16
    L18:
        return;
    L19:
        r0 = CertificateEntry.createForPrecertificate(r5[0], r5[1]);     // Catch: CertificateException -> L10
        goto L11
    }

    private void verifyExternalSCTs(List<SignedCertificateTimestamp> r4, OpenSSLX509Certificate r5, CTVerificationResult r6) {
        if (r4.isEmpty() == false) goto L13;
        return;
    L13:
        CertificateEntry r7 = CertificateEntry.createForX509Certificate(r5);     // Catch: CertificateException -> L11
        Iterator<SignedCertificateTimestamp> r8 = r4.iterator();
    L8:
        if (r8.hasNext() == false) goto L10;
        SignedCertificateTimestamp r0 = r8.next();
        r6.add(new VerifiedSCT(r0, verifySingleSCT(r0, r7)));
        goto L8
    L10:
        return;
    L11:
        markSCTsAsInvalid(r4, r6);
    }

    private VerifiedSCT.Status verifySingleSCT(SignedCertificateTimestamp r3, CertificateEntry r4) {
        CTLogInfo r0 = this.store.getKnownLog(r3.getLogID());
        if (r0 != null) goto L7;
        return VerifiedSCT.Status.UNKNOWN_LOG;
    L7:
        return r0.verifySingleSCT(r3, r4);
    }

    public CTVerificationResult verifySignedCertificateTimestamps(List<X509Certificate> r5, byte[] r6, byte[] r7) throws CertificateEncodingException {
        OpenSSLX509Certificate[] r0 = new OpenSSLX509Certificate[r5.size()];
        Iterator<X509Certificate> r8 = r5.iterator();
        int r1 = 0;
    L4:
        if (r8.hasNext() == false) goto L7;
        r0[r1] = OpenSSLX509Certificate.fromCertificate(r8.next());
        r1 = r1 + 1;
        goto L4
    L7:
        return verifySignedCertificateTimestamps(r0, r6, r7);
    }

    public CTVerificationResult verifySignedCertificateTimestamps(OpenSSLX509Certificate[] r4, byte[] r5, byte[] r6) throws CertificateEncodingException {
        if (r4.length == 0) goto L7;
        OpenSSLX509Certificate r1 = r4[0];
        CTVerificationResult r2 = new CTVerificationResult();
        verifyExternalSCTs(getSCTsFromTLSExtension(r5), r1, r2);
        verifyExternalSCTs(getSCTsFromOCSPResponse(r6, r4), r1, r2);
        verifyEmbeddedSCTs(getSCTsFromX509Extension(r4[0]), r4, r2);
        return r2;
    L7:
        throw new IllegalArgumentException("Chain of certificates mustn't be empty.");
    }
}
