package org.conscrypt;

import java.math.BigInteger;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidParameterException;
import java.security.spec.ECField;
import java.security.spec.ECFieldFp;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.EllipticCurve;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes12.dex */
final class OpenSSLECGroupContext {
    private static final Map<String, String> ALIASES = null;
    private final NativeRef.EC_GROUP groupCtx;

    static {
        HashMap r0 = new HashMap();
        ALIASES = r0;
        r0.put("secp256r1", "prime256v1");
        r0.put("1.3.132.0.33", "secp224r1");
        r0.put("1.3.132.0.34", "secp384r1");
        r0.put("1.3.132.0.35", "secp521r1");
        r0.put("1.2.840.10045.3.1.7", "prime256v1");
    }

    OpenSSLECGroupContext(NativeRef.EC_GROUP r1) {
        this.groupCtx = r1;
    }

    static OpenSSLECGroupContext getCurveByName(String r4) {
        Map<String, String> r0 = ALIASES;
        if (r0.containsKey(r4) == false) goto L5;
        r4 = r0.get(r4);
    L5:
        long r1 = NativeCrypto.EC_GROUP_new_by_curve_name(r4);
        if (r1 != 0) goto L10;
        return null;
    L10:
        return new OpenSSLECGroupContext(new NativeRef.EC_GROUP(r1));
    }

    static OpenSSLECGroupContext getInstance(ECParameterSpec r13) throws InvalidAlgorithmParameterException {
        String r0 = Platform.getCurveName(r13);
        if (r0 != null) goto L5;
        EllipticCurve r1 = r13.getCurve();
        ECField r2 = r1.getField();
        if ((r2 instanceof ECFieldFp) == false) goto L68;
        BigInteger r3 = ((ECFieldFp) r2).getP();
        ECPoint r4 = r13.getGenerator();
        BigInteger r5 = r1.getB();
        BigInteger r6 = r4.getAffineX();
        BigInteger r7 = r4.getAffineY();
        int r8 = r3.bitLength();
        if (r8 == 224) goto L45;
        if (r8 == 256) goto L36;
        if (r8 == 384) goto L27;
        if (r8 == 521) goto L18;
    L53:
        if (r0 != null) goto L55;
        BigInteger r9 = r1.getA();
        BigInteger r10 = r13.getOrder();
        long r11 = NativeCrypto.EC_GROUP_new_arbitrary(r3.toByteArray(), r9.toByteArray(), r5.toByteArray(), r6.toByteArray(), r7.toByteArray(), r10.toByteArray(), r13.getCofactor());     // Catch: Throwable -> L64
        if (r11 == 0) goto L63;
        return new OpenSSLECGroupContext(new NativeRef.EC_GROUP(r11));
    L63:
        throw new InvalidAlgorithmParameterException("EC_GROUP_new_arbitrary returned NULL");
    L64:
        th = move-exception;
        throw new InvalidAlgorithmParameterException("EC_GROUP_new_arbitrary failed", th);
    L55:
        return getCurveByName(r0);
    L18:
        if (r3.toString(16).equals("1ffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffff") == false) goto L53;
        if (r5.toString(16).equals("51953eb9618e1c9a1f929a21a0b68540eea2da725b99b315f3b8b489918ef109e156193951ec7e937b1652c0bd3bb1bf073573df883d2c34f1ef451fd46b503f00") == false) goto L53;
        if (r6.toString(16).equals("c6858e06b70404e9cd9e3ecb662395b4429c648139053fb521f828af606b4d3dbaa14b5e77efe75928fe1dc127a2ffa8de3348b3c1856a429bf97e7e31c2e5bd66") == false) goto L53;
        if (r7.toString(16).equals("11839296a789a3bc0045c8a5fb42c7d1bd998f54449579b446817afbd17273e662c97ee72995ef42640c550b9013fad0761353c7086a272c24088be94769fd16650") == false) goto L53;
        r0 = "secp521r1";
        goto L53
    L27:
        if (r3.toString(16).equals("fffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffeffffffff0000000000000000ffffffff") == false) goto L53;
        if (r5.toString(16).equals("b3312fa7e23ee7e4988e056be3f82d19181d9c6efe8141120314088f5013875ac656398d8a2ed19d2a85c8edd3ec2aef") == false) goto L53;
        if (r6.toString(16).equals("aa87ca22be8b05378eb1c71ef320ad746e1d3b628ba79b9859f741e082542a385502f25dbf55296c3a545e3872760ab7") == false) goto L53;
        if (r7.toString(16).equals("3617de4a96262c6f5d9e98bf9292dc29f8f41dbd289a147ce9da3113b5f0b8c00a60b1ce1d7e819d7a431d7c90ea0e5f") == false) goto L53;
        r0 = "secp384r1";
        goto L53
    L36:
        if (r3.toString(16).equals("ffffffff00000001000000000000000000000000ffffffffffffffffffffffff") == false) goto L53;
        if (r5.toString(16).equals("5ac635d8aa3a93e7b3ebbd55769886bc651d06b0cc53b0f63bce3c3e27d2604b") == false) goto L53;
        if (r6.toString(16).equals("6b17d1f2e12c4247f8bce6e563a440f277037d812deb33a0f4a13945d898c296") == false) goto L53;
        if (r7.toString(16).equals("4fe342e2fe1a7f9b8ee7eb4a7c0f9e162bce33576b315ececbb6406837bf51f5") == false) goto L53;
        r0 = "prime256v1";
        goto L53
    L45:
        if (r3.toString(16).equals("ffffffffffffffffffffffffffffffff000000000000000000000001") == false) goto L53;
        if (r5.toString(16).equals("b4050a850c04b3abf54132565044b0b7d7bfd8ba270b39432355ffb4") == false) goto L53;
        if (r6.toString(16).equals("b70e0cbd6bb4bf7f321390b94a03c1d356c21122343280d6115c1d21") == false) goto L53;
        if (r7.toString(16).equals("bd376388b5f723fb4c22dfe6cd4375a05a07476444d5819985007e34") == false) goto L53;
        r0 = "secp224r1";
        goto L53
    L68:
        throw new InvalidParameterException("unhandled field class " + r2.getClass().getName());
    L5:
        return getCurveByName(r0);
    }

    public boolean equals(Object r2) {
        throw new IllegalArgumentException("OpenSSLECGroupContext.equals is not defined");
    }

    String getCurveName() {
        return NativeCrypto.EC_GROUP_get_curve_name(this.groupCtx);
    }

    ECParameterSpec getECParameterSpec() {
        String r0 = NativeCrypto.EC_GROUP_get_curve_name(this.groupCtx);
        byte[][] r1 = NativeCrypto.EC_GROUP_get_curve(this.groupCtx);
        BigInteger r2 = new BigInteger(r1[0]);
        BigInteger r3 = new BigInteger(r1[1]);
        BigInteger r4 = new BigInteger(r1[2]);
        ECParameterSpec r5 = new ECParameterSpec(new EllipticCurve(new ECFieldFp(r2), r3, r4), new OpenSSLECPointContext(this, new NativeRef.EC_POINT(NativeCrypto.EC_GROUP_get_generator(this.groupCtx))).getECPoint(), new BigInteger(NativeCrypto.EC_GROUP_get_order(this.groupCtx)), new BigInteger(NativeCrypto.EC_GROUP_get_cofactor(this.groupCtx)).intValue());
        Platform.setCurveName(r5, r0);
        return r5;
    }

    NativeRef.EC_GROUP getNativeRef() {
        return this.groupCtx;
    }

    public int hashCode() {
        return super.hashCode();
    }
}
