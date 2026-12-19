package org.apache.commons.lang3.mutable;

/* JADX INFO: loaded from: classes10.dex */
public class MutableShort extends Number implements Comparable<MutableShort> {
    private static final long serialVersionUID = -2135791679;
    private short value;

    public MutableShort() {
    }

    public MutableShort(Number r1) {
        this.value = r1.shortValue();
    }

    public MutableShort(String r1) throws NumberFormatException {
        this.value = Short.parseShort(r1);
    }

    public MutableShort(short r1) {
        this.value = r1;
    }

    public void add(Number r2) {
        this.value = (short) (this.value + r2.shortValue());
    }

    public void add(short r2) {
        this.value = (short) (this.value + r2);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(MutableShort r1) {
        return compareTo2(r1);
    }

    /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
    public int compareTo2(MutableShort r2) {
        short r3 = r2.value;
        short r0 = this.value;
        if (r0 >= r3) goto L5;
        return -1;
    L5:
        if (r0 != r3) goto L7;
        return 0;
    L7:
        return 1;
    }

    public void decrement() {
        this.value = (short) (this.value - 1);
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return this.value;
    }

    public boolean equals(Object r3) {
        if ((r3 instanceof MutableShort) == true) goto L5;
        return false;
    L5:
        if (this.value != ((MutableShort) r3).shortValue()) goto L9;
        return true;
    L9:
        return false;
    }

    @Override // java.lang.Number
    public float floatValue() {
        return this.value;
    }

    public /* bridge */ /* synthetic */ Object getValue() {
        return m1007getValue();
    }

    /* JADX INFO: renamed from: getValue, reason: collision with other method in class */
    public Short m1007getValue() {
        return Short.valueOf(this.value);
    }

    public int hashCode() {
        return this.value;
    }

    public void increment() {
        this.value = (short) (this.value + 1);
    }

    @Override // java.lang.Number
    public int intValue() {
        return this.value;
    }

    @Override // java.lang.Number
    public long longValue() {
        return this.value;
    }

    public void setValue(Number r1) {
        this.value = r1.shortValue();
    }

    public /* bridge */ /* synthetic */ void setValue(Object r1) {
        setValue((Number) r1);
    }

    public void setValue(short r1) {
        this.value = r1;
    }

    @Override // java.lang.Number
    public short shortValue() {
        return this.value;
    }

    public void subtract(Number r2) {
        this.value = (short) (this.value - r2.shortValue());
    }

    public void subtract(short r2) {
        this.value = (short) (this.value - r2);
    }

    public Short toShort() {
        return Short.valueOf(shortValue());
    }

    public String toString() {
        return String.valueOf(this.value);
    }
}
