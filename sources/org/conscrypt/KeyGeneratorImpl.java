package org.conscrypt;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.KeyGeneratorSpi;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes12.dex */
public abstract class KeyGeneratorImpl extends KeyGeneratorSpi {
    private final String algorithm;
    private int keySizeBits;
    protected SecureRandom secureRandom;

    /* JADX INFO: renamed from: org.conscrypt.KeyGeneratorImpl$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static final class AES extends KeyGeneratorImpl {
        public AES() {
            super("AES", TJ.FLAG_FORCESSE3, null);
        }

        @Override // org.conscrypt.KeyGeneratorImpl
        protected void checkKeySize(int r2) {
            if (r2 != 128) goto L5;
            return;
        L5:
            if (r2 != 192) goto L7;
            return;
        L7:
            if (r2 != 256) goto L10;
            return;
        L10:
            throw new InvalidParameterException("Key size must be either 128, 192, or 256 bits");
        }
    }

    public static final class ARC4 extends KeyGeneratorImpl {
        public ARC4() {
            super("ARC4", TJ.FLAG_FORCESSE3, null);
        }

        @Override // org.conscrypt.KeyGeneratorImpl
        protected void checkKeySize(int r2) {
            if (r2 < 40) goto L8;
            if (2048 < r2) goto L8;
            return;
        L8:
            throw new InvalidParameterException("Key size must be between 40 and 2048 bits");
        }
    }

    public static final class ChaCha20 extends KeyGeneratorImpl {
        public ChaCha20() {
            super("ChaCha20", 256, null);
        }

        @Override // org.conscrypt.KeyGeneratorImpl
        protected void checkKeySize(int r2) {
            if (r2 != 256) goto L6;
            return;
        L6:
            throw new InvalidParameterException("Key size must be 256 bits");
        }
    }

    public static final class DESEDE extends KeyGeneratorImpl {
        public DESEDE() {
            super("DESEDE", 192, null);
        }

        @Override // org.conscrypt.KeyGeneratorImpl
        protected void checkKeySize(int r2) {
            if (r2 != 112) goto L5;
            return;
        L5:
            if (r2 != 168) goto L8;
            return;
        L8:
            throw new InvalidParameterException("Key size must be either 112 or 168 bits");
        }

        @Override // org.conscrypt.KeyGeneratorImpl
        protected byte[] doKeyGeneration(int r6) {
            byte[] r1 = new byte[24];
            this.secureRandom.nextBytes(r1);
            int r3 = 0;
        L3:
            if (r3 >= 24) goto L9;
            if ((Integer.bitCount(r1[r3]) % 2) != 0) goto L7;
            r1[r3] = (byte) (r1[r3] ^ 1);
        L7:
            r3 = r3 + 1;
            goto L3
        L9:
            if (r6 != 14) goto L11;
            System.arraycopy(r1, 0, r1, 16, 8);
        L11:
            return r1;
        }
    }

    public static final class HmacMD5 extends KeyGeneratorImpl {
        public HmacMD5() {
            super("HmacMD5", TJ.FLAG_FORCESSE3, null);
        }
    }

    public static final class HmacSHA1 extends KeyGeneratorImpl {
        public HmacSHA1() {
            super("HmacSHA1", 160, null);
        }
    }

    public static final class HmacSHA224 extends KeyGeneratorImpl {
        public HmacSHA224() {
            super("HmacSHA224", 224, null);
        }
    }

    public static final class HmacSHA256 extends KeyGeneratorImpl {
        public HmacSHA256() {
            super("HmacSHA256", 256, null);
        }
    }

    public static final class HmacSHA384 extends KeyGeneratorImpl {
        public HmacSHA384() {
            super("HmacSHA384", 384, null);
        }
    }

    public static final class HmacSHA512 extends KeyGeneratorImpl {
        public HmacSHA512() {
            super("HmacSHA512", 512, null);
        }
    }

    private KeyGeneratorImpl(String r1, int r2) {
        this.algorithm = r1;
        this.keySizeBits = r2;
    }

    /* synthetic */ KeyGeneratorImpl(String r1, int r2, AnonymousClass1 r3) {
        this(r1, r2);
    }

    protected void checkKeySize(int r2) {
        if (r2 <= 0) goto L5;
        return;
    L5:
        throw new InvalidParameterException("Key size must be positive");
    }

    protected byte[] doKeyGeneration(int r2) {
        byte[] r3 = new byte[r2];
        this.secureRandom.nextBytes(r3);
        return r3;
    }

    @Override // javax.crypto.KeyGeneratorSpi
    protected SecretKey engineGenerateKey() {
        if (this.secureRandom != null) goto L6;
        this.secureRandom = new SecureRandom();
    L6:
        return new SecretKeySpec(doKeyGeneration((this.keySizeBits + 7) / 8), this.algorithm);
    }

    @Override // javax.crypto.KeyGeneratorSpi
    protected void engineInit(int r1, SecureRandom r2) {
        checkKeySize(r1);
        this.keySizeBits = r1;
        this.secureRandom = r2;
    }

    @Override // javax.crypto.KeyGeneratorSpi
    protected void engineInit(SecureRandom r1) {
        this.secureRandom = r1;
    }

    @Override // javax.crypto.KeyGeneratorSpi
    protected void engineInit(AlgorithmParameterSpec r3, SecureRandom r4) throws InvalidAlgorithmParameterException {
        if (r3 != null) goto L6;
        throw new InvalidAlgorithmParameterException("No params provided");
    L6:
        throw new InvalidAlgorithmParameterException("Unknown param type: " + r3.getClass().getName());
    }
}
