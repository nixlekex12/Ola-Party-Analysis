package com.ycloud.toolbox.json;

/* JADX INFO: loaded from: classes5.dex */
public class Uint32 extends Number implements Comparable<Uint32> {
    private static final long serialVersionUID = 2512773791709683898L;
    private long v;

    public Uint32(int r5) {
        this.v = ((long) r5) & 4294967295L;
    }

    public Uint32(long r1) {
        this.v = r1;
    }

    public Uint32(String r3) {
        this.v = Long.valueOf(r3).longValue();
    }

    public static Uint32 toUInt(int r1) {
        return new Uint32(r1);
    }

    public static Uint32 toUInt(long r1) {
        return new Uint32(r1);
    }

    /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
    public int compareTo2(Uint32 r5) {
        return (int) (this.v - r5.longValue());
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Uint32 r1) {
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
        if (this.v == ((Uint32) r7).v) goto L14;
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
