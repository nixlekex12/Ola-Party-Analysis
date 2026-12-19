package org.conscrypt;

import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyFactorySpi;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.RSAPrivateCrtKeySpec;
import java.security.spec.RSAPrivateKeySpec;
import java.security.spec.RSAPublicKeySpec;
import java.security.spec.X509EncodedKeySpec;

/* JADX INFO: loaded from: classes12.dex */
public final class OpenSSLRSAKeyFactory extends KeyFactorySpi {
    public OpenSSLRSAKeyFactory() {
    }

    @Override // java.security.KeyFactorySpi
    protected PrivateKey engineGeneratePrivate(KeySpec r4) throws InvalidKeySpecException {
        if (r4 == null) goto L18;
        if ((r4 instanceof RSAPrivateCrtKeySpec) == false) goto L8;
        return new OpenSSLRSAPrivateCrtKey((RSAPrivateCrtKeySpec) r4);
    L8:
        if ((r4 instanceof RSAPrivateKeySpec) == false) goto L12;
        return new OpenSSLRSAPrivateKey((RSAPrivateKeySpec) r4);
    L12:
        if ((r4 instanceof PKCS8EncodedKeySpec) == false) goto L16;
        return OpenSSLKey.getPrivateKey((PKCS8EncodedKeySpec) r4, 6);
    L16:
        throw new InvalidKeySpecException("Must use RSAPublicKeySpec or PKCS8EncodedKeySpec; was " + r4.getClass().getName());
    L18:
        throw new InvalidKeySpecException("keySpec == null");
    }

    @Override // java.security.KeyFactorySpi
    protected PublicKey engineGeneratePublic(KeySpec r4) throws InvalidKeySpecException {
        if (r4 == null) goto L14;
        if ((r4 instanceof RSAPublicKeySpec) == false) goto L8;
        return new OpenSSLRSAPublicKey((RSAPublicKeySpec) r4);
    L8:
        if ((r4 instanceof X509EncodedKeySpec) == false) goto L12;
        return OpenSSLKey.getPublicKey((X509EncodedKeySpec) r4, 6);
    L12:
        throw new InvalidKeySpecException("Must use RSAPublicKeySpec or X509EncodedKeySpec; was " + r4.getClass().getName());
    L14:
        throw new InvalidKeySpecException("keySpec == null");
    }

    @Override // java.security.KeyFactorySpi
    protected <T extends KeySpec> T engineGetKeySpec(Key r10, Class<T> r11) throws InvalidKeySpecException {
        if (r10 == null) goto L97;
        if (r11 == null) goto L95;
        if ("RSA".equals(r10.getAlgorithm()) == false) goto L93;
        if ((r10 instanceof RSAPublicKey) == true) goto L9;
    L12:
        boolean r0 = r10 instanceof PublicKey;
        if (r0 == true) goto L15;
    L23:
        boolean r2 = r10 instanceof RSAPrivateCrtKey;
        if (r2 == true) goto L26;
    L29:
        if (r2 == false) goto L35;
        if (RSAPrivateKeySpec.class.isAssignableFrom(r11) == false) goto L35;
        RSAPrivateCrtKey r12 = (RSAPrivateCrtKey) r10;
        return new RSAPrivateKeySpec(r12.getModulus(), r12.getPrivateExponent());
    L35:
        if ((r10 instanceof RSAPrivateKey) == true) goto L37;
    L40:
        boolean r3 = r10 instanceof PrivateKey;
        if (r3 == true) goto L43;
    L55:
        if (r3 == false) goto L66;
        if (RSAPrivateKeySpec.class.isAssignableFrom(r11) == false) goto L66;
        byte[] r13 = r10.getEncoded();
        if ("PKCS#8".equals(r10.getFormat()) == false) goto L64;
        if (r13 == null) goto L64;
        RSAPrivateKey r14 = (RSAPrivateKey) engineGeneratePrivate(new PKCS8EncodedKeySpec(r13));
        return new RSAPrivateKeySpec(r14.getModulus(), r14.getPrivateExponent());
    L64:
        throw new InvalidKeySpecException("Not a valid PKCS#8 encoding");
    L66:
        if (r3 == true) goto L68;
    L78:
        if (r0 == false) goto L91;
        if (X509EncodedKeySpec.class.isAssignableFrom(r11) == false) goto L91;
        byte[] r15 = r10.getEncoded();
        if ("X.509".equals(r10.getFormat()) == false) goto L89;
        if (r15 == null) goto L87;
        return new X509EncodedKeySpec(r15);
    L87:
        throw new InvalidKeySpecException("Key is not encodable");
    L89:
        throw new InvalidKeySpecException("Encoding type must be X.509; was " + r10.getFormat());
    L91:
        throw new InvalidKeySpecException("Unsupported key type and key spec combination; key=" + r10.getClass().getName() + ", keySpec=" + r11.getName());
    L68:
        if (PKCS8EncodedKeySpec.class.isAssignableFrom(r11) == false) goto L78;
        byte[] r16 = r10.getEncoded();
        if ("PKCS#8".equals(r10.getFormat()) == false) goto L77;
        if (r16 == null) goto L75;
        return new PKCS8EncodedKeySpec(r16);
    L75:
        throw new InvalidKeySpecException("Key is not encodable");
    L77:
        throw new InvalidKeySpecException("Encoding type must be PKCS#8; was " + r10.getFormat());
    L43:
        if (RSAPrivateCrtKeySpec.class.isAssignableFrom(r11) == false) goto L55;
        byte[] r17 = r10.getEncoded();
        if ("PKCS#8".equals(r10.getFormat()) == false) goto L54;
        if (r17 == null) goto L54;
        RSAPrivateKey r18 = (RSAPrivateKey) engineGeneratePrivate(new PKCS8EncodedKeySpec(r17));
        if ((r18 instanceof RSAPrivateCrtKey) == false) goto L52;
        RSAPrivateCrtKey r19 = (RSAPrivateCrtKey) r18;
        return new RSAPrivateCrtKeySpec(r19.getModulus(), r19.getPublicExponent(), r19.getPrivateExponent(), r19.getPrimeP(), r19.getPrimeQ(), r19.getPrimeExponentP(), r19.getPrimeExponentQ(), r19.getCrtCoefficient());
    L52:
        throw new InvalidKeySpecException("Encoded key is not an RSAPrivateCrtKey");
    L54:
        throw new InvalidKeySpecException("Not a valid PKCS#8 encoding");
    L37:
        if (RSAPrivateKeySpec.class.isAssignableFrom(r11) == false) goto L40;
        RSAPrivateKey r110 = (RSAPrivateKey) r10;
        return new RSAPrivateKeySpec(r110.getModulus(), r110.getPrivateExponent());
    L26:
        if (RSAPrivateCrtKeySpec.class.isAssignableFrom(r11) == false) goto L29;
        RSAPrivateCrtKey r111 = (RSAPrivateCrtKey) r10;
        return new RSAPrivateCrtKeySpec(r111.getModulus(), r111.getPublicExponent(), r111.getPrivateExponent(), r111.getPrimeP(), r111.getPrimeQ(), r111.getPrimeExponentP(), r111.getPrimeExponentQ(), r111.getCrtCoefficient());
    L15:
        if (RSAPublicKeySpec.class.isAssignableFrom(r11) == false) goto L23;
        byte[] r112 = r10.getEncoded();
        if ("X.509".equals(r10.getFormat()) == false) goto L22;
        if (r112 == null) goto L22;
        RSAPublicKey r113 = (RSAPublicKey) engineGeneratePublic(new X509EncodedKeySpec(r112));
        return new RSAPublicKeySpec(r113.getModulus(), r113.getPublicExponent());
    L22:
        throw new InvalidKeySpecException("Not a valid X.509 encoding");
    L9:
        if (RSAPublicKeySpec.class.isAssignableFrom(r11) == false) goto L12;
        RSAPublicKey r114 = (RSAPublicKey) r10;
        return new RSAPublicKeySpec(r114.getModulus(), r114.getPublicExponent());
    L93:
        throw new InvalidKeySpecException("Key must be a RSA key");
    L95:
        throw new InvalidKeySpecException("keySpec == null");
    L97:
        throw new InvalidKeySpecException("key == null");
    }

    @Override // java.security.KeyFactorySpi
    protected Key engineTranslateKey(Key r10) throws InvalidKeyException {
        if (r10 == null) goto L62;
        if ((r10 instanceof OpenSSLRSAPublicKey) == false) goto L6;
    L60:
        return r10;
    L6:
        if ((r10 instanceof OpenSSLRSAPrivateKey) == true) goto L60;
        if ((r10 instanceof RSAPublicKey) == false) goto L17;
        RSAPublicKey r11 = (RSAPublicKey) r10;
        return engineGeneratePublic(new RSAPublicKeySpec(r11.getModulus(), r11.getPublicExponent()));
    L13:
        e = move-exception;
        throw new InvalidKeyException(e);
    L17:
        if ((r10 instanceof RSAPrivateCrtKey) == false) goto L25;
        RSAPrivateCrtKey r12 = (RSAPrivateCrtKey) r10;
        return engineGeneratePrivate(new RSAPrivateCrtKeySpec(r12.getModulus(), r12.getPublicExponent(), r12.getPrivateExponent(), r12.getPrimeP(), r12.getPrimeQ(), r12.getPrimeExponentP(), r12.getPrimeExponentQ(), r12.getCrtCoefficient()));
    L21:
        e = move-exception;
        throw new InvalidKeyException(e);
    L25:
        if ((r10 instanceof RSAPrivateKey) == false) goto L33;
        RSAPrivateKey r13 = (RSAPrivateKey) r10;
        return engineGeneratePrivate(new RSAPrivateKeySpec(r13.getModulus(), r13.getPrivateExponent()));
    L29:
        e = move-exception;
        throw new InvalidKeyException(e);
    L33:
        if ((r10 instanceof PrivateKey) == false) goto L46;
        if ("PKCS#8".equals(r10.getFormat()) == false) goto L46;
        byte[] r14 = r10.getEncoded();
        if (r14 == null) goto L44;
        return engineGeneratePrivate(new PKCS8EncodedKeySpec(r14));
    L40:
        e = move-exception;
        throw new InvalidKeyException(e);
    L44:
        throw new InvalidKeyException("Key does not support encoding");
    L46:
        if ((r10 instanceof PublicKey) == false) goto L59;
        if ("X.509".equals(r10.getFormat()) == false) goto L59;
        byte[] r15 = r10.getEncoded();
        if (r15 == null) goto L57;
        return engineGeneratePublic(new X509EncodedKeySpec(r15));
    L53:
        e = move-exception;
        throw new InvalidKeyException(e);
    L57:
        throw new InvalidKeyException("Key does not support encoding");
    L59:
        throw new InvalidKeyException("Key must be an RSA public or private key; was " + r10.getClass().getName());
    L62:
        throw new InvalidKeyException("key == null");
    }
}
