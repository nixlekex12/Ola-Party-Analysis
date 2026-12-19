package org.apache.commons.lang3.mutable;

/* JADX INFO: loaded from: classes10.dex */
public class MutableLong extends Number implements Comparable<MutableLong> {
    private static final long serialVersionUID = 62986528375L;
    private long value;

    public MutableLong() {
    }

    public MutableLong(long r1) {
        this.value = r1;
    }

    public MutableLong(Number r3) {
        this.value = r3.longValue();
    }

    public MutableLong(String r3) throws NumberFormatException {
        this.value = Long.parseLong(r3);
    }

    public void add(long r3) {
        this.value += r3;
    }

    public void add(Number r5) {
        this.value += r5.longValue();
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(MutableLong r1) {
        return compareTo2(r1);
    }

    /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
    public int compareTo2(MutableLong r5) {
        long r0 = r5.value;
        long r2 = this.value;
        if (r2 >= r0) goto L6;
        return -1;
    L6:
        if (r2 != r0) goto L8;
        return 0;
    L8:
        return 1;
    }

    public void decrement() {
        this.value--;
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return this.value;
    }

    public boolean equals(Object r7) {
        if ((r7 instanceof MutableLong) == true) goto L5;
        return false;
    L5:
        if (this.value != ((MutableLong) r7).longValue()) goto L9;
        return true;
    L9:
        return false;
    }

    @Override // java.lang.Number
    public float floatValue() {
        return this.value;
    }

    public Long getValue() {
        return Long.valueOf(this.value);
    }

    /* JADX INFO: renamed from: getValue, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object m1006getValue() {
        return getValue();
    }

    public int hashCode() {
        long r0 = this.value;
        return (int) (r0 ^ (r0 >>> 32));
    }

    public void increment() {
        this.value++;
    }

    @Override // java.lang.Number
    public int intValue() {
        return (int) this.value;
    }

    @Override // java.lang.Number
    public long longValue() {
        return this.value;
    }

    public void setValue(long r1) {
        this.value = r1;
    }

    public void setValue(Number r3) {
        this.value = r3.longValue();
    }

    public /* bridge */ /* synthetic */ void setValue(Object r1) {
        setValue((Number) r1);
    }

    public void subtract(long r3) {
        this.value -= r3;
    }

    public void subtract(Number r5) {
        this.value -= r5.longValue();
    }

    public Long toLong() {
        return Long.valueOf(longValue());
    }

    public String toString() {
        return String.valueOf(this.value);
    }
}
