package com.ycloud.toolbox.json;

/* JADX INFO: loaded from: classes5.dex */
public class Uint16 extends Number implements Comparable<Uint16> {
    private static final long serialVersionUID = 3955020413111712056L;
    private long v;

    public Uint16(int r5) {
        this.v = ((long) r5) & 4294967295L;
    }

    public Uint16(long r1) {
        this.v = r1;
    }

    public Uint16(String r3) {
        this.v = Long.valueOf(r3).longValue();
    }

    public static Uint16 toUInt(int r1) {
        return new Uint16(r1);
    }

    /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
    public int compareTo2(Uint16 r5) {
        return (int) (this.v - r5.longValue());
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Uint16 r1) {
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
        if (this.v == ((Uint16) r7).v) goto L14;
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

    public String toString() {
        return Long.toString(this.v);
    }
}
