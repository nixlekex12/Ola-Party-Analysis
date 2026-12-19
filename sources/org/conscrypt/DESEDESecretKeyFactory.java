package org.conscrypt;

import java.security.InvalidKeyException;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactorySpi;
import javax.crypto.spec.DESedeKeySpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes12.dex */
public class DESEDESecretKeyFactory extends SecretKeyFactorySpi {
    public DESEDESecretKeyFactory() {
    }

    @Override // javax.crypto.SecretKeyFactorySpi
    protected SecretKey engineGenerateSecret(KeySpec r4) throws InvalidKeySpecException {
        if (r4 == null) goto L21;
        if ((r4 instanceof SecretKeySpec) == false) goto L15;
        SecretKeySpec r5 = (SecretKeySpec) r4;
    L11:
        e = move-exception;
        throw new InvalidKeySpecException(e);
    L7:
        if (DESedeKeySpec.isParityAdjusted(r5.getEncoded(), 0) == false) goto L10;
        return r5;
    L10:
        throw new InvalidKeySpecException("SecretKeySpec is not a parity-adjusted DESEDE key");     // Catch: InvalidKeyException -> L11
    L15:
        if ((r4 instanceof DESedeKeySpec) == false) goto L19;
        return new SecretKeySpec(((DESedeKeySpec) r4).getKey(), "DESEDE");
    L19:
        throw new InvalidKeySpecException("Unsupported KeySpec class: " + r4.getClass().getName());
    L21:
        throw new InvalidKeySpecException("Null KeySpec");
    }

    @Override // javax.crypto.SecretKeyFactorySpi
    protected KeySpec engineGetKeySpec(SecretKey r3, Class r4) throws InvalidKeySpecException {
        if (r3 == null) goto L28;
        if (r4 != SecretKeySpec.class) goto L19;
    L15:
        e = move-exception;
        throw new InvalidKeySpecException(e);
    L6:
        if (DESedeKeySpec.isParityAdjusted(r3.getEncoded(), 0) == false) goto L14;
        if ((r3 instanceof SecretKeySpec) == false) goto L12;
        return (KeySpec) r3;
    L12:
        return new SecretKeySpec(r3.getEncoded(), "DESEDE");
    L14:
        throw new InvalidKeySpecException("SecretKey is not a parity-adjusted DESEDE key");     // Catch: InvalidKeyException -> L15
    L19:
        if (r4 != DESedeKeySpec.class) goto L26;
        return new DESedeKeySpec(r3.getEncoded());
    L22:
        e = move-exception;
        throw new InvalidKeySpecException(e);
    L26:
        throw new InvalidKeySpecException("Unsupported KeySpec class: " + r4);
    L28:
        throw new InvalidKeySpecException("Null SecretKey");
    }

    @Override // javax.crypto.SecretKeyFactorySpi
    protected SecretKey engineTranslateKey(SecretKey r3) throws InvalidKeyException {
        if (r3 == null) goto L6;
        return new SecretKeySpec(r3.getEncoded(), r3.getAlgorithm());
    L6:
        throw new InvalidKeyException("Null SecretKey");
    }
}
