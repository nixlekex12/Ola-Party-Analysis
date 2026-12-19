package com.bykv.vk.openvk.preload.a.b;

import java.math.BigDecimal;

/* JADX INFO: loaded from: classes.dex */
public final class g extends Number {
    private final String a;

    public g(String r1) {
        this.a = r1;
    }

    @Override // java.lang.Number
    public final double doubleValue() {
        return Double.parseDouble(this.a);
    }

    public final boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof g) == false) goto L14;
        String r1 = this.a;
        String r5 = ((g) r4).a;
        if (r1 != r5) goto L10;
    L13:
        return true;
    L10:
        if (r1.equals(r5) == true) goto L13;
        return false;
    L14:
        return false;
    }

    @Override // java.lang.Number
    public final float floatValue() {
        return Float.parseFloat(this.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // java.lang.Number
    public final int intValue() {
        return Integer.parseInt(this.a);
    L4:
        return (int) Long.parseLong(this.a);
    L8:
        return new BigDecimal(this.a).intValue();
    }

    @Override // java.lang.Number
    public final long longValue() {
        return Long.parseLong(this.a);
    L5:
        return new BigDecimal(this.a).longValue();
    }

    public final String toString() {
        return this.a;
    }
}
