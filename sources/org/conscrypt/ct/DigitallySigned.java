package org.conscrypt.ct;

import java.io.ByteArrayInputStream;
import java.io.InputStream;

/* JADX INFO: loaded from: classes12.dex */
public class DigitallySigned {
    private final HashAlgorithm hashAlgorithm;
    private final byte[] signature;
    private final SignatureAlgorithm signatureAlgorithm;

    public static final enum HashAlgorithm extends Enum<HashAlgorithm> {
        private static final /* synthetic */ HashAlgorithm[] $VALUES = null;
        public static final HashAlgorithm MD5 = null;
        public static final HashAlgorithm NONE = null;
        public static final HashAlgorithm SHA1 = null;
        public static final HashAlgorithm SHA224 = null;
        public static final HashAlgorithm SHA256 = null;
        public static final HashAlgorithm SHA384 = null;
        public static final HashAlgorithm SHA512 = null;
        private static HashAlgorithm[] values;

        static {
            HashAlgorithm r0 = new HashAlgorithm("NONE", 0);
            NONE = r0;
            HashAlgorithm r1 = new HashAlgorithm("MD5", 1);
            MD5 = r1;
            HashAlgorithm r3 = new HashAlgorithm("SHA1", 2);
            SHA1 = r3;
            HashAlgorithm r5 = new HashAlgorithm("SHA224", 3);
            SHA224 = r5;
            HashAlgorithm r7 = new HashAlgorithm("SHA256", 4);
            SHA256 = r7;
            HashAlgorithm r9 = new HashAlgorithm("SHA384", 5);
            SHA384 = r9;
            HashAlgorithm r11 = new HashAlgorithm("SHA512", 6);
            SHA512 = r11;
            $VALUES = new HashAlgorithm[]{r0, r1, r3, r5, r7, r9, r11};
            values = values();
        }

        private HashAlgorithm(String r1, int r2) {
            super(r1, r2);
        }

        public static HashAlgorithm valueOf(int r4) {
            return values[r4];
        L4:
            e = move-exception;
            throw new IllegalArgumentException("Invalid hash algorithm " + r4, e);
        }

        public static HashAlgorithm valueOf(String r1) {
            return (HashAlgorithm) Enum.valueOf(HashAlgorithm.class, r1);
        }

        public static HashAlgorithm[] values() {
            return (HashAlgorithm[]) $VALUES.clone();
        }
    }

    public static final enum SignatureAlgorithm extends Enum<SignatureAlgorithm> {
        private static final /* synthetic */ SignatureAlgorithm[] $VALUES = null;
        public static final SignatureAlgorithm ANONYMOUS = null;
        public static final SignatureAlgorithm DSA = null;
        public static final SignatureAlgorithm ECDSA = null;
        public static final SignatureAlgorithm RSA = null;
        private static SignatureAlgorithm[] values;

        static {
            SignatureAlgorithm r0 = new SignatureAlgorithm("ANONYMOUS", 0);
            ANONYMOUS = r0;
            SignatureAlgorithm r1 = new SignatureAlgorithm("RSA", 1);
            RSA = r1;
            SignatureAlgorithm r3 = new SignatureAlgorithm("DSA", 2);
            DSA = r3;
            SignatureAlgorithm r5 = new SignatureAlgorithm("ECDSA", 3);
            ECDSA = r5;
            $VALUES = new SignatureAlgorithm[]{r0, r1, r3, r5};
            values = values();
        }

        private SignatureAlgorithm(String r1, int r2) {
            super(r1, r2);
        }

        public static SignatureAlgorithm valueOf(int r4) {
            return values[r4];
        L4:
            e = move-exception;
            throw new IllegalArgumentException("Invalid signature algorithm " + r4, e);
        }

        public static SignatureAlgorithm valueOf(String r1) {
            return (SignatureAlgorithm) Enum.valueOf(SignatureAlgorithm.class, r1);
        }

        public static SignatureAlgorithm[] values() {
            return (SignatureAlgorithm[]) $VALUES.clone();
        }
    }

    public DigitallySigned(int r1, int r2, byte[] r3) {
        this(HashAlgorithm.valueOf(r1), SignatureAlgorithm.valueOf(r2), r3);
    }

    public DigitallySigned(HashAlgorithm r1, SignatureAlgorithm r2, byte[] r3) {
        this.hashAlgorithm = r1;
        this.signatureAlgorithm = r2;
        this.signature = r3;
    }

    public static DigitallySigned decode(InputStream r4) throws SerializationException {
        return new DigitallySigned(Serialization.readNumber(r4, 1), Serialization.readNumber(r4, 1), Serialization.readVariableBytes(r4, 2));
    L4:
        e = move-exception;
        throw new SerializationException(e);
    }

    public static DigitallySigned decode(byte[] r1) throws SerializationException {
        return decode(new ByteArrayInputStream(r1));
    }

    public String getAlgorithm() {
        return String.format("%swith%s", new Object[]{this.hashAlgorithm, this.signatureAlgorithm});
    }

    public HashAlgorithm getHashAlgorithm() {
        return this.hashAlgorithm;
    }

    public byte[] getSignature() {
        return this.signature;
    }

    public SignatureAlgorithm getSignatureAlgorithm() {
        return this.signatureAlgorithm;
    }
}
