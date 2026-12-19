package org.conscrypt.ct;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes12.dex */
public class SignedCertificateTimestamp {
    private final byte[] extensions;
    private final byte[] logId;
    private final Origin origin;
    private final DigitallySigned signature;
    private final long timestamp;
    private final Version version;

    public static final enum Origin extends Enum<Origin> {
        private static final /* synthetic */ Origin[] $VALUES = null;
        public static final Origin EMBEDDED = null;
        public static final Origin OCSP_RESPONSE = null;
        public static final Origin TLS_EXTENSION = null;

        static {
            Origin r0 = new Origin("EMBEDDED", 0);
            EMBEDDED = r0;
            Origin r1 = new Origin("TLS_EXTENSION", 1);
            TLS_EXTENSION = r1;
            Origin r3 = new Origin("OCSP_RESPONSE", 2);
            OCSP_RESPONSE = r3;
            $VALUES = new Origin[]{r0, r1, r3};
        }

        private Origin(String r1, int r2) {
            super(r1, r2);
        }

        public static Origin valueOf(String r1) {
            return (Origin) Enum.valueOf(Origin.class, r1);
        }

        public static Origin[] values() {
            return (Origin[]) $VALUES.clone();
        }
    }

    public static final enum SignatureType extends Enum<SignatureType> {
        private static final /* synthetic */ SignatureType[] $VALUES = null;
        public static final SignatureType CERTIFICATE_TIMESTAMP = null;
        public static final SignatureType TREE_HASH = null;

        static {
            SignatureType r0 = new SignatureType("CERTIFICATE_TIMESTAMP", 0);
            CERTIFICATE_TIMESTAMP = r0;
            SignatureType r1 = new SignatureType("TREE_HASH", 1);
            TREE_HASH = r1;
            $VALUES = new SignatureType[]{r0, r1};
        }

        private SignatureType(String r1, int r2) {
            super(r1, r2);
        }

        public static SignatureType valueOf(String r1) {
            return (SignatureType) Enum.valueOf(SignatureType.class, r1);
        }

        public static SignatureType[] values() {
            return (SignatureType[]) $VALUES.clone();
        }
    }

    public static final enum Version extends Enum<Version> {
        private static final /* synthetic */ Version[] $VALUES = null;
        public static final Version V1 = null;

        static {
            Version r0 = new Version("V1", 0);
            V1 = r0;
            $VALUES = new Version[]{r0};
        }

        private Version(String r1, int r2) {
            super(r1, r2);
        }

        public static Version valueOf(String r1) {
            return (Version) Enum.valueOf(Version.class, r1);
        }

        public static Version[] values() {
            return (Version[]) $VALUES.clone();
        }
    }

    public SignedCertificateTimestamp(Version r1, byte[] r2, long r3, byte[] r5, DigitallySigned r6, Origin r7) {
        this.version = r1;
        this.logId = r2;
        this.timestamp = r3;
        this.extensions = r5;
        this.signature = r6;
        this.origin = r7;
    }

    public static SignedCertificateTimestamp decode(InputStream r9, Origin r10) throws SerializationException {
        int r0 = Serialization.readNumber(r9, 1);
        Version r2 = Version.V1;
        if (r0 != r2.ordinal()) goto L7;
        return new SignedCertificateTimestamp(r2, Serialization.readFixedBytes(r9, 32), Serialization.readLong(r9, 8), Serialization.readVariableBytes(r9, 2), DigitallySigned.decode(r9), r10);
    L7:
        throw new SerializationException("Unsupported SCT version " + r0);
    }

    public static SignedCertificateTimestamp decode(byte[] r1, Origin r2) throws SerializationException {
        return decode(new ByteArrayInputStream(r1), r2);
    }

    public void encodeTBS(OutputStream r4, CertificateEntry r5) throws SerializationException {
        Serialization.writeNumber(r4, this.version.ordinal(), 1);
        Serialization.writeNumber(r4, SignatureType.CERTIFICATE_TIMESTAMP.ordinal(), 1);
        Serialization.writeNumber(r4, this.timestamp, 8);
        r5.encode(r4);
        Serialization.writeVariableBytes(r4, this.extensions, 2);
    }

    public byte[] encodeTBS(CertificateEntry r2) throws SerializationException {
        ByteArrayOutputStream r0 = new ByteArrayOutputStream();
        encodeTBS(r0, r2);
        return r0.toByteArray();
    }

    public byte[] getExtensions() {
        return this.extensions;
    }

    public byte[] getLogID() {
        return this.logId;
    }

    public Origin getOrigin() {
        return this.origin;
    }

    public DigitallySigned getSignature() {
        return this.signature;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public Version getVersion() {
        return this.version;
    }
}
