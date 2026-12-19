package org.conscrypt.ct;

import java.io.OutputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import org.conscrypt.OpenSSLX509Certificate;

/* JADX INFO: loaded from: classes12.dex */
public class CertificateEntry {
    private final byte[] certificate;
    private final LogEntryType entryType;
    private final byte[] issuerKeyHash;

    public static final enum LogEntryType extends Enum<LogEntryType> {
        private static final /* synthetic */ LogEntryType[] $VALUES = null;
        public static final LogEntryType PRECERT_ENTRY = null;
        public static final LogEntryType X509_ENTRY = null;

        static {
            LogEntryType r0 = new LogEntryType("X509_ENTRY", 0);
            X509_ENTRY = r0;
            LogEntryType r1 = new LogEntryType("PRECERT_ENTRY", 1);
            PRECERT_ENTRY = r1;
            $VALUES = new LogEntryType[]{r0, r1};
        }

        private LogEntryType(String r1, int r2) {
            super(r1, r2);
        }

        public static LogEntryType valueOf(String r1) {
            return (LogEntryType) Enum.valueOf(LogEntryType.class, r1);
        }

        public static LogEntryType[] values() {
            return (LogEntryType[]) $VALUES.clone();
        }
    }

    private CertificateEntry(LogEntryType r3, byte[] r4, byte[] r5) {
        if (r3 != LogEntryType.PRECERT_ENTRY) goto L9;
        if (r5 != null) goto L9;
        throw new IllegalArgumentException("issuerKeyHash missing for precert entry.");
    L9:
        if (r3 != LogEntryType.X509_ENTRY) goto L14;
        if (r5 == null) goto L14;
        throw new IllegalArgumentException("unexpected issuerKeyHash for X509 entry.");
    L14:
        if (r5 != null) goto L16;
    L20:
        this.entryType = r3;
        this.issuerKeyHash = r5;
        this.certificate = r4;
        return;
    L16:
        if (r5.length == 32) goto L20;
        throw new IllegalArgumentException("issuerKeyHash must be 32 bytes long");
    }

    public static CertificateEntry createForPrecertificate(OpenSSLX509Certificate r2, OpenSSLX509Certificate r3) throws CertificateException {
    L9:
        e = move-exception;
        throw new RuntimeException(e);
    L4:
        if (r2.getNonCriticalExtensionOIDs().contains("1.3.6.1.4.1.11129.2.4.2") == false) goto L8;
        byte[] r4 = r2.withDeletedExtension("1.3.6.1.4.1.11129.2.4.2").getTBSCertificate();     // Catch: NoSuchAlgorithmException -> L9
        byte[] r5 = r3.getPublicKey().getEncoded();     // Catch: NoSuchAlgorithmException -> L9
        MessageDigest r0 = MessageDigest.getInstance("SHA-256");     // Catch: NoSuchAlgorithmException -> L9
        r0.update(r5);     // Catch: NoSuchAlgorithmException -> L9
        return createForPrecertificate(r4, r0.digest());
    L8:
        throw new CertificateException("Certificate does not contain embedded signed timestamps");     // Catch: NoSuchAlgorithmException -> L9
    }

    public static CertificateEntry createForPrecertificate(byte[] r2, byte[] r3) {
        return new CertificateEntry(LogEntryType.PRECERT_ENTRY, r2, r3);
    }

    public static CertificateEntry createForX509Certificate(X509Certificate r0) throws CertificateEncodingException {
        return createForX509Certificate(r0.getEncoded());
    }

    public static CertificateEntry createForX509Certificate(byte[] r3) {
        return new CertificateEntry(LogEntryType.X509_ENTRY, r3, null);
    }

    public void encode(OutputStream r4) throws SerializationException {
        Serialization.writeNumber(r4, this.entryType.ordinal(), 2);
        if (this.entryType != LogEntryType.PRECERT_ENTRY) goto L5;
        Serialization.writeFixedBytes(r4, this.issuerKeyHash);
    L5:
        Serialization.writeVariableBytes(r4, this.certificate, 3);
    }

    public byte[] getCertificate() {
        return this.certificate;
    }

    public LogEntryType getEntryType() {
        return this.entryType;
    }

    public byte[] getIssuerKeyHash() {
        return this.issuerKeyHash;
    }
}
