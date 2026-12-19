package org.conscrypt;

import java.math.BigInteger;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.KeyPairGeneratorSpi;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.RSAKeyGenParameterSpec;

/* JADX INFO: loaded from: classes12.dex */
public final class OpenSSLRSAKeyPairGenerator extends KeyPairGeneratorSpi {
    private int modulusBits;
    private byte[] publicExponent;

    public OpenSSLRSAKeyPairGenerator() {
        this.publicExponent = new byte[]{1, 0, 1};
        this.modulusBits = 2048;
    }

    @Override // java.security.KeyPairGeneratorSpi
    public KeyPair generateKeyPair() {
        OpenSSLKey r0 = new OpenSSLKey(NativeCrypto.RSA_generate_key_ex(this.modulusBits, this.publicExponent));
        OpenSSLRSAPrivateKey r1 = OpenSSLRSAPrivateKey.getInstance(r0);
        return new KeyPair(new OpenSSLRSAPublicKey(r0), r1);
    }

    @Override // java.security.KeyPairGeneratorSpi
    public void initialize(int r1, SecureRandom r2) {
        this.modulusBits = r1;
    }

    @Override // java.security.KeyPairGeneratorSpi
    public void initialize(AlgorithmParameterSpec r1, SecureRandom r2) throws InvalidAlgorithmParameterException {
        if ((r1 instanceof RSAKeyGenParameterSpec) == false) goto L10;
        RSAKeyGenParameterSpec r3 = (RSAKeyGenParameterSpec) r1;
        BigInteger r4 = r3.getPublicExponent();
        if (r4 == null) goto L7;
        this.publicExponent = r4.toByteArray();
    L7:
        this.modulusBits = r3.getKeysize();
        return;
    L10:
        throw new InvalidAlgorithmParameterException("Only RSAKeyGenParameterSpec supported");
    }
}
