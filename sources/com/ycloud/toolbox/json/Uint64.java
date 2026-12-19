package com.ycloud.toolbox.json;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public class Uint64 extends Number implements Comparable<Uint64> {
    private static final long serialVersionUID = -1441706982311794007L;
    private BigInteger v;

    public Uint64(int r9) {
        if (r9 >= 0) goto L5;
        long r0 = r9;
        this.v = new BigInteger(1, new byte[]{(byte) (r0 >> 56), (byte) (r0 >> 48), (byte) (r0 >> 40), (byte) (r0 >> 32), (byte) (r0 >> 24), (byte) (r0 >> 16), (byte) (r0 >> 8), (byte) r0});
        return;
    L5:
        this.v = new BigInteger(String.valueOf(r9));
    }

    public Uint64(long r8) {
        this.v = new BigInteger(1, new byte[]{(byte) (r8 >> 56), (byte) (r8 >> 48), (byte) (r8 >> 40), (byte) (r8 >> 32), (byte) (r8 >> 24), (byte) (r8 >> 16), (byte) (r8 >> 8), (byte) r8});
    }

    public Uint64(String r2) {
        this.v = new BigInteger(r2);
    }

    public static Uint64 toUInt(int r1) {
        return new Uint64(r1);
    }

    public static Uint64 toUInt(long r1) {
        return new Uint64(r1);
    }

    /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
    public int compareTo2(Uint64 r2) {
        return this.v.divide(r2.v).intValue();
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Uint64 r1) {
        return compareTo2(r1);
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return this.v.doubleValue();
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L9;
        return false;
    L9:
        if (getClass() == r5.getClass()) goto L12;
        return false;
    L12:
        if (this.v == ((Uint64) r5).v) goto L14;
        return false;
    L14:
        return true;
    }

    @Override // java.lang.Number
    public float floatValue() {
        return this.v.floatValue();
    }

    public int hashCode() {
        return 31 + ((int) (this.v.longValue() ^ (this.v.longValue() >>> 32)));
    }

    @Override // java.lang.Number
    public int intValue() {
        return this.v.intValue();
    }

    @Override // java.lang.Number
    public long longValue() {
        return this.v.longValue();
    }

    public String toString() {
        return this.v.toString();
    }
}
