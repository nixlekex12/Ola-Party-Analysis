package com.bykv.vk.openvk.preload.a;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes.dex */
public final class p extends k {
    public final Object a;

    public p(Boolean r1) {
        this.a = com.bykv.vk.openvk.preload.a.b.a.a(r1);
    }

    public p(Number r1) {
        this.a = com.bykv.vk.openvk.preload.a.b.a.a(r1);
    }

    public p(String r1) {
        this.a = com.bykv.vk.openvk.preload.a.b.a.a(r1);
    }

    private static boolean a(p r2) {
        Object r3 = r2.a;
        if ((r3 instanceof Number) == false) goto L18;
        Number r4 = (Number) r3;
        if ((r4 instanceof BigInteger) == false) goto L7;
        return true;
    L7:
        if ((r4 instanceof Long) == false) goto L9;
        return true;
    L9:
        if ((r4 instanceof Integer) == false) goto L11;
        return true;
    L11:
        if ((r4 instanceof Short) == false) goto L13;
        return true;
    L13:
        if ((r4 instanceof Byte) == true) goto L22;
        return false;
    L22:
        return true;
    L18:
        return false;
    }

    @Override // com.bykv.vk.openvk.preload.a.k
    public final Number a() {
        Object r0 = this.a;
        if ((r0 instanceof String) == false) goto L7;
        return new com.bykv.vk.openvk.preload.a.b.g((String) r0);
    L7:
        return (Number) r0;
    }

    @Override // com.bykv.vk.openvk.preload.a.k
    public final String b() {
        Object r0 = this.a;
        if ((r0 instanceof Number) == false) goto L7;
        return a().toString();
    L7:
        if ((r0 instanceof Boolean) == false) goto L11;
        return ((Boolean) r0).toString();
    L11:
        return (String) r0;
    }

    @Override // com.bykv.vk.openvk.preload.a.k
    public final double c() {
        if ((this.a instanceof Number) == false) goto L7;
        return a().doubleValue();
    L7:
        return Double.parseDouble(b());
    }

    @Override // com.bykv.vk.openvk.preload.a.k
    public final long d() {
        if ((this.a instanceof Number) == false) goto L7;
        return a().longValue();
    L7:
        return Long.parseLong(b());
    }

    @Override // com.bykv.vk.openvk.preload.a.k
    public final int e() {
        if ((this.a instanceof Number) == false) goto L7;
        return a().intValue();
    L7:
        return Integer.parseInt(b());
    }

    public final boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L39:
        return false;
    L8:
        if (p.class != r7.getClass()) goto L39;
        p r8 = (p) r7;
        if (this.a != null) goto L17;
        if (r8.a != null) goto L15;
        return true;
    L15:
        return false;
    L17:
        if (a(this) == true) goto L19;
    L24:
        Object r2 = this.a;
        if ((r2 instanceof Number) == false) goto L38;
        if ((r8.a instanceof Number) == false) goto L38;
        double r3 = a().doubleValue();
        double r4 = r8.a().doubleValue();
        if (r3 != r4) goto L31;
    L36:
        return true;
    L31:
        if (Double.isNaN(r3) == true) goto L33;
    L35:
        return false;
    L33:
        if (Double.isNaN(r4) == false) goto L35;
    L38:
        return r2.equals(r8.a);
    L19:
        if (a(r8) == false) goto L24;
        if (a().longValue() != r8.a().longValue()) goto L23;
        return true;
    L23:
        return false;
    }

    @Override // com.bykv.vk.openvk.preload.a.k
    public final boolean f() {
        Object r0 = this.a;
        if ((r0 instanceof Boolean) == false) goto L7;
        return ((Boolean) r0).booleanValue();
    L7:
        return Boolean.parseBoolean(b());
    }

    public final int hashCode() {
        if (this.a != null) goto L7;
        return 31;
    L7:
        if (a(this) == false) goto L11;
        long r2 = a().longValue();
    L10:
        return (int) ((r2 >>> 32) ^ r2);
    L11:
        Object r0 = this.a;
        if ((r0 instanceof Number) == false) goto L15;
        r2 = Double.doubleToLongBits(a().doubleValue());
        goto L10
    L15:
        return r0.hashCode();
    }
}
