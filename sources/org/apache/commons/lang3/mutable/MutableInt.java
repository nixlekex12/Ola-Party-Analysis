package org.apache.commons.lang3.mutable;

/* JADX INFO: loaded from: classes10.dex */
public class MutableInt extends Number implements Comparable<MutableInt> {
    private static final long serialVersionUID = 512176391864L;
    private int value;

    public MutableInt() {
    }

    public MutableInt(int r1) {
        this.value = r1;
    }

    public MutableInt(Number r1) {
        this.value = r1.intValue();
    }

    public MutableInt(String r1) throws NumberFormatException {
        this.value = Integer.parseInt(r1);
    }

    public void add(int r2) {
        this.value += r2;
    }

    public void add(Number r2) {
        this.value += r2.intValue();
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(MutableInt r1) {
        return compareTo2(r1);
    }

    /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
    public int compareTo2(MutableInt r2) {
        int r3 = r2.value;
        int r0 = this.value;
        if (r0 >= r3) goto L5;
        return -1;
    L5:
        if (r0 != r3) goto L7;
        return 0;
    L7:
        return 1;
    }

    public void decrement() {
        this.value--;
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return this.value;
    }

    public boolean equals(Object r3) {
        if ((r3 instanceof MutableInt) == true) goto L5;
        return false;
    L5:
        if (this.value != ((MutableInt) r3).intValue()) goto L9;
        return true;
    L9:
        return false;
    }

    @Override // java.lang.Number
    public float floatValue() {
        return this.value;
    }

    public Integer getValue() {
        return Integer.valueOf(this.value);
    }

    /* JADX INFO: renamed from: getValue, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object m1005getValue() {
        return getValue();
    }

    public int hashCode() {
        return this.value;
    }

    public void increment() {
        this.value++;
    }

    @Override // java.lang.Number
    public int intValue() {
        return this.value;
    }

    @Override // java.lang.Number
    public long longValue() {
        return this.value;
    }

    public void setValue(int r1) {
        this.value = r1;
    }

    public void setValue(Number r1) {
        this.value = r1.intValue();
    }

    public /* bridge */ /* synthetic */ void setValue(Object r1) {
        setValue((Number) r1);
    }

    public void subtract(int r2) {
        this.value -= r2;
    }

    public void subtract(Number r2) {
        this.value -= r2.intValue();
    }

    public Integer toInteger() {
        return Integer.valueOf(intValue());
    }

    public String toString() {
        return String.valueOf(this.value);
    }
}
