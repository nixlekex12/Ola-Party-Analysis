package com.google.gson;

import com.google.gson.internal.LazilyParsedNumber;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class o extends k {
    private final Object a;

    public o(Boolean r1) {
        this.a = com.google.gson.internal.a.b(r1);
    }

    public o(Number r1) {
        this.a = com.google.gson.internal.a.b(r1);
    }

    public o(String r1) {
        this.a = com.google.gson.internal.a.b(r1);
    }

    private static boolean p(o r2) {
        Object r3 = r2.a;
        if ((r3 instanceof Number) == false) goto L16;
        Number r4 = (Number) r3;
        if ((r4 instanceof BigInteger) == false) goto L7;
    L14:
        return true;
    L7:
        if ((r4 instanceof Long) == true) goto L14;
        if ((r4 instanceof Integer) == true) goto L14;
        if ((r4 instanceof Short) == true) goto L14;
        if ((r4 instanceof Byte) == true) goto L14;
        return false;
    L16:
        return false;
    }

    @Override // com.google.gson.k
    public boolean a() {
        if (o() == false) goto L7;
        return ((Boolean) this.a).booleanValue();
    L7:
        return Boolean.parseBoolean(g());
    }

    @Override // com.google.gson.k
    public float b() {
        if (q() == false) goto L6;
        return n().floatValue();
    L6:
        return Float.parseFloat(g());
    }

    @Override // com.google.gson.k
    public int c() {
        if (q() == false) goto L6;
        return n().intValue();
    L6:
        return Integer.parseInt(g());
    }

    public boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L41:
        return false;
    L8:
        if (o.class != r7.getClass()) goto L41;
        o r8 = (o) r7;
        if (this.a != null) goto L18;
        if (r8.a == null) goto L42;
        return false;
    L42:
        return true;
    L18:
        if (p(this) == true) goto L20;
    L26:
        Object r2 = this.a;
        if ((r2 instanceof Number) == false) goto L40;
        if ((r8.a instanceof Number) == false) goto L40;
        double r3 = n().doubleValue();
        double r4 = r8.n().doubleValue();
        if (r3 != r4) goto L33;
        return true;
    L33:
        if (Double.isNaN(r3) == true) goto L35;
    L37:
        return false;
    L35:
        if (Double.isNaN(r4) == false) goto L37;
        return true;
    L40:
        return r2.equals(r8.a);
    L20:
        if (p(r8) == false) goto L26;
        if (n().longValue() == r8.n().longValue()) goto L43;
        return false;
    L43:
        return true;
    }

    @Override // com.google.gson.k
    public String g() {
        if (q() == false) goto L7;
        return n().toString();
    L7:
        if (o() == false) goto L11;
        return ((Boolean) this.a).toString();
    L11:
        return (String) this.a;
    }

    public int hashCode() {
        if (this.a != null) goto L7;
        return 31;
    L7:
        if (p(this) == false) goto L11;
        long r2 = n().longValue();
    L10:
        return (int) ((r2 >>> 32) ^ r2);
    L11:
        Object r0 = this.a;
        if ((r0 instanceof Number) == false) goto L15;
        r2 = Double.doubleToLongBits(n().doubleValue());
        goto L10
    L15:
        return r0.hashCode();
    }

    public double l() {
        if (q() == false) goto L6;
        return n().doubleValue();
    L6:
        return Double.parseDouble(g());
    }

    public long m() {
        if (q() == false) goto L6;
        return n().longValue();
    L6:
        return Long.parseLong(g());
    }

    public Number n() {
        Object r0 = this.a;
        if ((r0 instanceof String) == false) goto L6;
        return new LazilyParsedNumber((String) r0);
    L6:
        return (Number) r0;
    }

    public boolean o() {
        return this.a instanceof Boolean;
    }

    public boolean q() {
        return this.a instanceof Number;
    }

    public boolean r() {
        return this.a instanceof String;
    }
}
