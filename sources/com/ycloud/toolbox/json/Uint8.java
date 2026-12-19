package com.ycloud.toolbox.json;

/* JADX INFO: loaded from: classes5.dex */
public class Uint8 extends Number implements Comparable<Uint8> {
    private static final long serialVersionUID = -2010873547061112692L;
    private long v;

    public Uint8(int r5) {
        this.v = ((long) r5) & 4294967295L;
    }

    public Uint8(String r3) {
        this.v = Long.valueOf(r3).longValue();
    }

    public static Uint8 toUInt(int r1) {
        return new Uint8(r1);
    }

    /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
    public int compareTo2(Uint8 r5) {
        return (int) (this.v - ((long) r5.intValue()));
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Uint8 r1) {
        return compareTo2(r1);
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return this.v;
    }

    public boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L9;
        return false;
    L9:
        if (getClass() == r7.getClass()) goto L12;
        return false;
    L12:
        if (this.v == ((Uint8) r7).v) goto L14;
        return false;
    L14:
        return true;
    }

    @Override // java.lang.Number
    public float floatValue() {
        return this.v;
    }

    public int hashCode() {
        long r0 = this.v;
        return 31 + ((int) (r0 ^ (r0 >>> 32)));
    }

    @Override // java.lang.Number
    public int intValue() {
        return (int) this.v;
    }

    @Override // java.lang.Number
    public long longValue() {
        return this.v;
    }

    @Override // java.lang.Number
    public short shortValue() {
        return (short) this.v;
    }

    public String toString() {
        return Long.toString(this.v);
    }
}
