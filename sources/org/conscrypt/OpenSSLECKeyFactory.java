package org.conscrypt;

import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyFactorySpi;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECPrivateKeySpec;
import java.security.spec.ECPublicKeySpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;

/* JADX INFO: loaded from: classes12.dex */
public final class OpenSSLECKeyFactory extends KeyFactorySpi {
    public OpenSSLECKeyFactory() {
    }

    @Override // java.security.KeyFactorySpi
    protected PrivateKey engineGeneratePrivate(KeySpec r4) throws InvalidKeySpecException {
        if (r4 == null) goto L14;
        if ((r4 instanceof ECPrivateKeySpec) == false) goto L8;
        return new OpenSSLECPrivateKey((ECPrivateKeySpec) r4);
    L8:
        if ((r4 instanceof PKCS8EncodedKeySpec) == false) goto L12;
        return OpenSSLKey.getPrivateKey((PKCS8EncodedKeySpec) r4, 408);
    L12:
        throw new InvalidKeySpecException("Must use ECPrivateKeySpec or PKCS8EncodedKeySpec; was " + r4.getClass().getName());
    L14:
        throw new InvalidKeySpecException("keySpec == null");
    }

    @Override // java.security.KeyFactorySpi
    protected PublicKey engineGeneratePublic(KeySpec r4) throws InvalidKeySpecException {
        if (r4 == null) goto L14;
        if ((r4 instanceof ECPublicKeySpec) == false) goto L8;
        return new OpenSSLECPublicKey((ECPublicKeySpec) r4);
    L8:
        if ((r4 instanceof X509EncodedKeySpec) == false) goto L12;
        return OpenSSLKey.getPublicKey((X509EncodedKeySpec) r4, 408);
    L12:
        throw new InvalidKeySpecException("Must use ECPublicKeySpec or X509EncodedKeySpec; was " + r4.getClass().getName());
    L14:
        throw new InvalidKeySpecException("keySpec == null");
    }

    @Override // java.security.KeyFactorySpi
    protected <T extends KeySpec> T engineGetKeySpec(Key r6, Class<T> r7) throws InvalidKeySpecException {
        if (r6 == null) goto L72;
        if (r7 == null) goto L70;
        if ("EC".equals(r6.getAlgorithm()) == false) goto L68;
        if ((r6 instanceof ECPublicKey) == true) goto L9;
    L12:
        boolean r0 = r6 instanceof PublicKey;
        if (r0 == false) goto L24;
        if (ECPublicKeySpec.class.isAssignableFrom(r7) == false) goto L24;
        byte[] r8 = r6.getEncoded();
        if ("X.509".equals(r6.getFormat()) == false) goto L22;
        if (r8 == null) goto L22;
        ECPublicKey r9 = (ECPublicKey) engineGeneratePublic(new X509EncodedKeySpec(r8));
        return new ECPublicKeySpec(r9.getW(), r9.getParams());
    L22:
        throw new InvalidKeySpecException("Not a valid X.509 encoding");
    L24:
        if ((r6 instanceof ECPrivateKey) == true) goto L26;
    L29:
        boolean r2 = r6 instanceof PrivateKey;
        if (r2 == false) goto L41;
        if (ECPrivateKeySpec.class.isAssignableFrom(r7) == false) goto L41;
        byte[] r10 = r6.getEncoded();
        if ("PKCS#8".equals(r6.getFormat()) == false) goto L39;
        if (r10 == null) goto L39;
        ECPrivateKey r11 = (ECPrivateKey) engineGeneratePrivate(new PKCS8EncodedKeySpec(r10));
        return new ECPrivateKeySpec(r11.getS(), r11.getParams());
    L39:
        throw new InvalidKeySpecException("Not a valid PKCS#8 encoding");
    L41:
        if (r2 == true) goto L43;
    L53:
        if (r0 == false) goto L66;
        if (X509EncodedKeySpec.class.isAssignableFrom(r7) == false) goto L66;
        byte[] r12 = r6.getEncoded();
        if ("X.509".equals(r6.getFormat()) == false) goto L64;
        if (r12 == null) goto L62;
        return new X509EncodedKeySpec(r12);
    L62:
        throw new InvalidKeySpecException("Key is not encodable");
    L64:
        throw new InvalidKeySpecException("Encoding type must be X.509; was " + r6.getFormat());
    L66:
        throw new InvalidKeySpecException("Unsupported key type and key spec combination; key=" + r6.getClass().getName() + ", keySpec=" + r7.getName());
    L43:
        if (PKCS8EncodedKeySpec.class.isAssignableFrom(r7) == false) goto L53;
        byte[] r13 = r6.getEncoded();
        if ("PKCS#8".equals(r6.getFormat()) == false) goto L52;
        if (r13 == null) goto L50;
        return new PKCS8EncodedKeySpec(r13);
    L50:
        throw new InvalidKeySpecException("Key is not encodable");
    L52:
        throw new InvalidKeySpecException("Encoding type must be PKCS#8; was " + r6.getFormat());
    L26:
        if (ECPrivateKeySpec.class.isAssignableFrom(r7) == false) goto L29;
        ECPrivateKey r14 = (ECPrivateKey) r6;
        return new ECPrivateKeySpec(r14.getS(), r14.getParams());
    L9:
        if (ECPublicKeySpec.class.isAssignableFrom(r7) == false) goto L12;
        ECPublicKey r15 = (ECPublicKey) r6;
        return new ECPublicKeySpec(r15.getW(), r15.getParams());
    L68:
        throw new InvalidKeySpecException("Key must be an EC key");
    L70:
        throw new InvalidKeySpecException("keySpec == null");
    L72:
        throw new InvalidKeySpecException("key == null");
    }

    @Override // java.security.KeyFactorySpi
    protected Key engineTranslateKey(Key r4) throws InvalidKeyException {
        if (r4 == null) goto L54;
        if ((r4 instanceof OpenSSLECPublicKey) == false) goto L6;
    L52:
        return r4;
    L6:
        if ((r4 instanceof OpenSSLECPrivateKey) == true) goto L52;
        if ((r4 instanceof ECPublicKey) == false) goto L17;
        ECPublicKey r5 = (ECPublicKey) r4;
        return engineGeneratePublic(new ECPublicKeySpec(r5.getW(), r5.getParams()));
    L13:
        e = move-exception;
        throw new InvalidKeyException(e);
    L17:
        if ((r4 instanceof ECPrivateKey) == false) goto L25;
        ECPrivateKey r6 = (ECPrivateKey) r4;
        return engineGeneratePrivate(new ECPrivateKeySpec(r6.getS(), r6.getParams()));
    L21:
        e = move-exception;
        throw new InvalidKeyException(e);
    L25:
        if ((r4 instanceof PrivateKey) == false) goto L38;
        if ("PKCS#8".equals(r4.getFormat()) == false) goto L38;
        byte[] r7 = r4.getEncoded();
        if (r7 == null) goto L36;
        return engineGeneratePrivate(new PKCS8EncodedKeySpec(r7));
    L32:
        e = move-exception;
        throw new InvalidKeyException(e);
    L36:
        throw new InvalidKeyException("Key does not support encoding");
    L38:
        if ((r4 instanceof PublicKey) == false) goto L51;
        if ("X.509".equals(r4.getFormat()) == false) goto L51;
        byte[] r8 = r4.getEncoded();
        if (r8 == null) goto L49;
        return engineGeneratePublic(new X509EncodedKeySpec(r8));
    L45:
        e = move-exception;
        throw new InvalidKeyException(e);
    L49:
        throw new InvalidKeyException("Key does not support encoding");
    L51:
        throw new InvalidKeyException("Key must be EC public or private key; was " + r4.getClass().getName());
    L54:
        throw new InvalidKeyException("key == null");
    }
}
