package org.apache.commons.lang3.mutable;

/* JADX INFO: loaded from: classes10.dex */
public class MutableFloat extends Number implements Comparable<MutableFloat> {
    private static final long serialVersionUID = 5787169186L;
    private float value;

    public MutableFloat() {
    }

    public MutableFloat(float r1) {
        this.value = r1;
    }

    public MutableFloat(Number r1) {
        this.value = r1.floatValue();
    }

    public MutableFloat(String r1) throws NumberFormatException {
        this.value = Float.parseFloat(r1);
    }

    public void add(float r2) {
        this.value += r2;
    }

    public void add(Number r2) {
        this.value += r2.floatValue();
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(MutableFloat r1) {
        return compareTo2(r1);
    }

    /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
    public int compareTo2(MutableFloat r2) {
        float r3 = r2.value;
        return Float.compare(this.value, r3);
    }

    public void decrement() {
        this.value -= 1.0f;
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return this.value;
    }

    public boolean equals(Object r2) {
        if ((r2 instanceof MutableFloat) == true) goto L5;
    L7:
        return false;
    L5:
        if (Float.floatToIntBits(((MutableFloat) r2).value) != Float.floatToIntBits(this.value)) goto L7;
        return true;
    }

    @Override // java.lang.Number
    public float floatValue() {
        return this.value;
    }

    public Float getValue() {
        return Float.valueOf(this.value);
    }

    /* JADX INFO: renamed from: getValue, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object m1004getValue() {
        return getValue();
    }

    public int hashCode() {
        return Float.floatToIntBits(this.value);
    }

    public void increment() {
        this.value += 1.0f;
    }

    @Override // java.lang.Number
    public int intValue() {
        return (int) this.value;
    }

    public boolean isInfinite() {
        return Float.isInfinite(this.value);
    }

    public boolean isNaN() {
        return Float.isNaN(this.value);
    }

    @Override // java.lang.Number
    public long longValue() {
        return (long) this.value;
    }

    public void setValue(float r1) {
        this.value = r1;
    }

    public void setValue(Number r1) {
        this.value = r1.floatValue();
    }

    public /* bridge */ /* synthetic */ void setValue(Object r1) {
        setValue((Number) r1);
    }

    public void subtract(float r2) {
        this.value -= r2;
    }

    public void subtract(Number r2) {
        this.value -= r2.floatValue();
    }

    public Float toFloat() {
        return Float.valueOf(floatValue());
    }

    public String toString() {
        return String.valueOf(this.value);
    }
}
