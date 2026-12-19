package org.conscrypt;

import java.io.IOException;
import java.io.NotSerializableException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.security.InvalidKeyException;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.interfaces.RSAPrivateKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.RSAPrivateCrtKeySpec;

/* JADX INFO: loaded from: classes12.dex */
final class OpenSSLRSAPrivateCrtKey extends OpenSSLRSAPrivateKey implements RSAPrivateCrtKey {
    private static final long serialVersionUID = 3785291944868707197L;
    private BigInteger crtCoefficient;
    private BigInteger primeExponentP;
    private BigInteger primeExponentQ;
    private BigInteger primeP;
    private BigInteger primeQ;
    private BigInteger publicExponent;

    OpenSSLRSAPrivateCrtKey(RSAPrivateCrtKeySpec r1) throws InvalidKeySpecException {
        super(init(r1));
    }

    OpenSSLRSAPrivateCrtKey(OpenSSLKey r1) {
        super(r1);
    }

    OpenSSLRSAPrivateCrtKey(OpenSSLKey r1, byte[][] r2) {
        super(r1, r2);
    }

    static OpenSSLKey getInstance(RSAPrivateCrtKey r17) throws InvalidKeyException {
        if (r17.getFormat() == null) goto L5;
        BigInteger r0 = r17.getModulus();
        BigInteger r1 = r17.getPrivateExponent();
        if (r0 == null) goto L37;
        if (r1 == null) goto L35;
        BigInteger r2 = r17.getPublicExponent();     // Catch: Exception -> L31
        BigInteger r3 = r17.getPrimeP();     // Catch: Exception -> L31
        BigInteger r4 = r17.getPrimeQ();     // Catch: Exception -> L31
        BigInteger r5 = r17.getPrimeExponentP();     // Catch: Exception -> L31
        BigInteger r6 = r17.getPrimeExponentQ();     // Catch: Exception -> L31
        BigInteger r7 = r17.getCrtCoefficient();     // Catch: Exception -> L31
        byte[] r9 = r0.toByteArray();     // Catch: Exception -> L31
        byte[] r8 = null;
        if (r2 != null) goto L12;
        byte[] r10 = null;
    L13:
        byte[] r11 = r1.toByteArray();     // Catch: Exception -> L31
        if (r3 != null) goto L16;
        byte[] r12 = null;
    L17:
        if (r4 != null) goto L19;
        byte[] r13 = null;
    L20:
        if (r5 != null) goto L22;
        byte[] r14 = null;
    L23:
        if (r6 != null) goto L25;
        byte[] r15 = null;
    L26:
        if (r7 == null) goto L29;
        r8 = r7.toByteArray();     // Catch: Exception -> L31
    L29:
        return new OpenSSLKey(NativeCrypto.EVP_PKEY_new_RSA(r9, r10, r11, r12, r13, r14, r15, r8));
    L25:
        r15 = r6.toByteArray();     // Catch: Exception -> L31
        goto L26
    L22:
        r14 = r5.toByteArray();     // Catch: Exception -> L31
        goto L23
    L19:
        r13 = r4.toByteArray();     // Catch: Exception -> L31
        goto L20
    L16:
        r12 = r3.toByteArray();     // Catch: Exception -> L31
        goto L17
    L12:
        r10 = r2.toByteArray();     // Catch: Exception -> L31
    L31:
        e = move-exception;
        throw new InvalidKeyException(e);
    L35:
        throw new InvalidKeyException("privateExponent == null");
    L37:
        throw new InvalidKeyException("modulus == null");
    L5:
        return OpenSSLRSAPrivateKey.wrapPlatformKey(r17);
    }

    private static OpenSSLKey init(RSAPrivateCrtKeySpec r17) throws InvalidKeySpecException {
        BigInteger r0 = r17.getModulus();
        BigInteger r1 = r17.getPrivateExponent();
        if (r0 == null) goto L33;
        if (r1 == null) goto L31;
        BigInteger r2 = r17.getPublicExponent();     // Catch: Exception -> L27
        BigInteger r3 = r17.getPrimeP();     // Catch: Exception -> L27
        BigInteger r4 = r17.getPrimeQ();     // Catch: Exception -> L27
        BigInteger r5 = r17.getPrimeExponentP();     // Catch: Exception -> L27
        BigInteger r6 = r17.getPrimeExponentQ();     // Catch: Exception -> L27
        BigInteger r7 = r17.getCrtCoefficient();     // Catch: Exception -> L27
        byte[] r9 = r0.toByteArray();     // Catch: Exception -> L27
        byte[] r8 = null;
        if (r2 != null) goto L8;
        byte[] r10 = null;
    L9:
        byte[] r11 = r1.toByteArray();     // Catch: Exception -> L27
        if (r3 != null) goto L12;
        byte[] r12 = null;
    L13:
        if (r4 != null) goto L15;
        byte[] r13 = null;
    L16:
        if (r5 != null) goto L18;
        byte[] r14 = null;
    L19:
        if (r6 != null) goto L21;
        byte[] r15 = null;
    L22:
        if (r7 == null) goto L25;
        r8 = r7.toByteArray();     // Catch: Exception -> L27
    L25:
        return new OpenSSLKey(NativeCrypto.EVP_PKEY_new_RSA(r9, r10, r11, r12, r13, r14, r15, r8));
    L21:
        r15 = r6.toByteArray();     // Catch: Exception -> L27
        goto L22
    L18:
        r14 = r5.toByteArray();     // Catch: Exception -> L27
        goto L19
    L15:
        r13 = r4.toByteArray();     // Catch: Exception -> L27
        goto L16
    L12:
        r12 = r3.toByteArray();     // Catch: Exception -> L27
        goto L13
    L8:
        r10 = r2.toByteArray();     // Catch: Exception -> L27
    L27:
        e = move-exception;
        throw new InvalidKeySpecException(e);
    L31:
        throw new InvalidKeySpecException("privateExponent == null");
    L33:
        throw new InvalidKeySpecException("modulus == null");
    }

    private void readObject(ObjectInputStream r10) throws IOException, ClassNotFoundException {
        r10.defaultReadObject();
        byte[] r1 = this.modulus.toByteArray();
        BigInteger r0 = this.publicExponent;
        byte[] r2 = null;
        if (r0 != null) goto L5;
        byte[] r3 = null;
    L6:
        byte[] r4 = this.privateExponent.toByteArray();
        BigInteger r5 = this.primeP;
        if (r5 != null) goto L9;
        byte[] r6 = null;
    L10:
        BigInteger r7 = this.primeQ;
        if (r7 != null) goto L13;
        byte[] r8 = null;
    L14:
        BigInteger r9 = this.primeExponentP;
        if (r9 != null) goto L17;
        byte[] r11 = null;
    L18:
        BigInteger r12 = this.primeExponentQ;
        if (r12 != null) goto L21;
        byte[] r13 = null;
    L22:
        BigInteger r14 = this.crtCoefficient;
        if (r14 == null) goto L26;
        r2 = r14.toByteArray();
    L26:
        this.key = new OpenSSLKey(NativeCrypto.EVP_PKEY_new_RSA(r1, r3, r4, r6, r8, r11, r13, r2));
        this.fetchedParams = true;
        return;
    L21:
        r13 = r12.toByteArray();
        goto L22
    L17:
        r11 = r9.toByteArray();
        goto L18
    L13:
        r8 = r7.toByteArray();
        goto L14
    L9:
        r6 = r5.toByteArray();
        goto L10
    L5:
        r3 = r0.toByteArray();
        goto L6
    }

    private void writeObject(ObjectOutputStream r2) throws IOException {
        if (getOpenSSLKey().isHardwareBacked() == true) goto L7;
        ensureReadParams();
        r2.defaultWriteObject();
        return;
    L7:
        throw new NotSerializableException("Hardware backed keys cannot be serialized");
    }

    @Override // org.conscrypt.OpenSSLRSAPrivateKey
    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof OpenSSLRSAPrivateKey) == false) goto L10;
        return getOpenSSLKey().equals(((OpenSSLRSAPrivateKey) r5).getOpenSSLKey());
    L10:
        if ((r5 instanceof RSAPrivateCrtKey) == false) goto L40;
        ensureReadParams();
        RSAPrivateCrtKey r6 = (RSAPrivateCrtKey) r5;
        if (getOpenSSLKey().isHardwareBacked() == false) goto L21;
        if (getModulus().equals(r6.getModulus()) == true) goto L16;
    L18:
        return false;
    L16:
        if (this.publicExponent.equals(r6.getPublicExponent()) == false) goto L18;
        return true;
    L21:
        if (getModulus().equals(r6.getModulus()) == true) goto L23;
    L37:
        return false;
    L23:
        if (this.publicExponent.equals(r6.getPublicExponent()) == false) goto L37;
        if (getPrivateExponent().equals(r6.getPrivateExponent()) == false) goto L37;
        if (this.primeP.equals(r6.getPrimeP()) == false) goto L37;
        if (this.primeQ.equals(r6.getPrimeQ()) == false) goto L37;
        if (this.primeExponentP.equals(r6.getPrimeExponentP()) == false) goto L37;
        if (this.primeExponentQ.equals(r6.getPrimeExponentQ()) == false) goto L37;
        if (this.crtCoefficient.equals(r6.getCrtCoefficient()) == false) goto L37;
        return true;
    L40:
        if ((r5 instanceof RSAPrivateKey) == false) goto L52;
        ensureReadParams();
        RSAPrivateKey r7 = (RSAPrivateKey) r5;
        if (getOpenSSLKey().isHardwareBacked() == false) goto L46;
        return getModulus().equals(r7.getModulus());
    L46:
        if (getModulus().equals(r7.getModulus()) == true) goto L48;
    L50:
        return false;
    L48:
        if (getPrivateExponent().equals(r7.getPrivateExponent()) == false) goto L50;
        return true;
    L52:
        return false;
    }

    @Override // java.security.interfaces.RSAPrivateCrtKey
    public BigInteger getCrtCoefficient() {
        ensureReadParams();
        return this.crtCoefficient;
    }

    @Override // java.security.interfaces.RSAPrivateCrtKey
    public BigInteger getPrimeExponentP() {
        ensureReadParams();
        return this.primeExponentP;
    }

    @Override // java.security.interfaces.RSAPrivateCrtKey
    public BigInteger getPrimeExponentQ() {
        ensureReadParams();
        return this.primeExponentQ;
    }

    @Override // java.security.interfaces.RSAPrivateCrtKey
    public BigInteger getPrimeP() {
        ensureReadParams();
        return this.primeP;
    }

    @Override // java.security.interfaces.RSAPrivateCrtKey
    public BigInteger getPrimeQ() {
        ensureReadParams();
        return this.primeQ;
    }

    @Override // java.security.interfaces.RSAPrivateCrtKey
    public BigInteger getPublicExponent() {
        ensureReadParams();
        return this.publicExponent;
    }

    @Override // org.conscrypt.OpenSSLRSAPrivateKey
    public final int hashCode() {
        int r0 = super.hashCode();
        BigInteger r1 = this.publicExponent;
        if (r1 != null) goto L5;
        return r0;
    L5:
        return r0 ^ r1.hashCode();
    }

    @Override // org.conscrypt.OpenSSLRSAPrivateKey
    synchronized void readParams(byte[][] r3) {
        monitor-enter(this);
        super.readParams(r3);     // Catch: Throwable -> L23
        if (r3[1] == null) goto L7;
        this.publicExponent = new BigInteger(r3[1]);     // Catch: Throwable -> L23
    L7:
        if (r3[3] == null) goto L10;
        this.primeP = new BigInteger(r3[3]);     // Catch: Throwable -> L23
    L10:
        if (r3[4] == null) goto L13;
        this.primeQ = new BigInteger(r3[4]);     // Catch: Throwable -> L23
    L13:
        if (r3[5] == null) goto L16;
        this.primeExponentP = new BigInteger(r3[5]);     // Catch: Throwable -> L23
    L16:
        if (r3[6] == null) goto L19;
        this.primeExponentQ = new BigInteger(r3[6]);     // Catch: Throwable -> L23
    L19:
        if (r3[7] == null) goto L21;
        this.crtCoefficient = new BigInteger(r3[7]);     // Catch: Throwable -> L23
    L21:
        monitor-exit(this);
        return;
    L23:
        th = move-exception;
        throw th;
    }

    @Override // org.conscrypt.OpenSSLRSAPrivateKey
    public String toString() {
        StringBuilder r0 = new StringBuilder("OpenSSLRSAPrivateCrtKey{");
        ensureReadParams();
        r0.append("modulus=");
        r0.append(getModulus().toString(16));
        if (this.publicExponent == null) goto L5;
        r0.append(',');
        r0.append("publicExponent=");
        r0.append(this.publicExponent.toString(16));
    L5:
        r0.append('}');
        return r0.toString();
    }
}
