package org.conscrypt.ct;

import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes12.dex */
public class CTLogInfo {
    private final String description;
    private final byte[] logId;
    private final PublicKey publicKey;
    private final String url;

    public CTLogInfo(PublicKey r3, String r4, String r5) {
        this.logId = MessageDigest.getInstance("SHA-256").digest(r3.getEncoded());     // Catch: NoSuchAlgorithmException -> L6
        this.publicKey = r3;
        this.description = r4;
        this.url = r5;
        return;
    L6:
        e = move-exception;
        throw new RuntimeException(e);
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof CTLogInfo) == true) goto L8;
        return false;
    L8:
        CTLogInfo r6 = (CTLogInfo) r5;
        if (this.publicKey.equals(r6.publicKey) == true) goto L11;
    L15:
        return false;
    L11:
        if (this.description.equals(r6.description) == false) goto L15;
        if (this.url.equals(r6.url) == false) goto L15;
        return true;
    }

    public String getDescription() {
        return this.description;
    }

    public byte[] getID() {
        return this.logId;
    }

    public PublicKey getPublicKey() {
        return this.publicKey;
    }

    public String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return ((((this.publicKey.hashCode() + 31) * 31) + this.description.hashCode()) * 31) + this.url.hashCode();
    }

    public VerifiedSCT.Status verifySingleSCT(SignedCertificateTimestamp r3, CertificateEntry r4) {
        if (Arrays.equals(r3.getLogID(), getID()) == false) goto L5;
        byte[] r5 = r3.encodeTBS(r4);     // Catch: SerializationException -> L22
        Signature r0 = Signature.getInstance(r3.getSignature().getAlgorithm());     // Catch: NoSuchAlgorithmException -> L20
        r0.initVerify(this.publicKey);     // Catch: InvalidKeyException -> L18
        r0.update(r5);     // Catch: SignatureException -> L15
        if (r0.verify(r3.getSignature().getSignature()) == true) goto L14;
        return VerifiedSCT.Status.INVALID_SIGNATURE;
    L14:
        return VerifiedSCT.Status.VALID;
    L15:
        e = move-exception;
        throw new RuntimeException(e);
    L19:
        return VerifiedSCT.Status.INVALID_SCT;
    L21:
        return VerifiedSCT.Status.INVALID_SCT;
    L23:
        return VerifiedSCT.Status.INVALID_SCT;
    L5:
        return VerifiedSCT.Status.UNKNOWN_LOG;
    }
}
