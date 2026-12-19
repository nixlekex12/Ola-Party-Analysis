package org.conscrypt;

import java.math.BigInteger;
import java.security.spec.ECPoint;

/* JADX INFO: loaded from: classes12.dex */
final class OpenSSLECPointContext {
    private final OpenSSLECGroupContext group;
    private final NativeRef.EC_POINT pointCtx;

    OpenSSLECPointContext(OpenSSLECGroupContext r1, NativeRef.EC_POINT r2) {
        this.group = r1;
        this.pointCtx = r2;
    }

    static OpenSSLECPointContext getInstance(OpenSSLECGroupContext r4, ECPoint r5) {
        OpenSSLECPointContext r0 = new OpenSSLECPointContext(r4, new NativeRef.EC_POINT(NativeCrypto.EC_POINT_new(r4.getNativeRef())));
        NativeCrypto.EC_POINT_set_affine_coordinates(r4.getNativeRef(), r0.getNativeRef(), r5.getAffineX().toByteArray(), r5.getAffineY().toByteArray());
        return r0;
    }

    public boolean equals(Object r2) {
        throw new IllegalArgumentException("OpenSSLECPointContext.equals is not defined.");
    }

    ECPoint getECPoint() {
        byte[][] r0 = NativeCrypto.EC_POINT_get_affine_coordinates(this.group.getNativeRef(), this.pointCtx);
        return new ECPoint(new BigInteger(r0[0]), new BigInteger(r0[1]));
    }

    NativeRef.EC_POINT getNativeRef() {
        return this.pointCtx;
    }

    public int hashCode() {
        return super.hashCode();
    }
}
