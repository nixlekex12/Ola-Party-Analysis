package org.apache.commons.lang3.mutable;

/* JADX INFO: loaded from: classes10.dex */
public class MutableDouble extends Number implements Comparable<MutableDouble> {
    private static final long serialVersionUID = 1587163916;
    private double value;

    public MutableDouble() {
    }

    public MutableDouble(double r1) {
        this.value = r1;
    }

    public MutableDouble(Number r3) {
        this.value = r3.doubleValue();
    }

    public MutableDouble(String r3) throws NumberFormatException {
        this.value = Double.parseDouble(r3);
    }

    public void add(double r3) {
        this.value += r3;
    }

    public void add(Number r5) {
        this.value += r5.doubleValue();
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(MutableDouble r1) {
        return compareTo2(r1);
    }

    /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
    public int compareTo2(MutableDouble r5) {
        double r0 = r5.value;
        return Double.compare(this.value, r0);
    }

    public void decrement() {
        this.value -= 1.0d;
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return this.value;
    }

    public boolean equals(Object r5) {
        if ((r5 instanceof MutableDouble) == true) goto L5;
    L7:
        return false;
    L5:
        if (Double.doubleToLongBits(((MutableDouble) r5).value) != Double.doubleToLongBits(this.value)) goto L7;
        return true;
    }

    @Override // java.lang.Number
    public float floatValue() {
        return (float) this.value;
    }

    public Double getValue() {
        return Double.valueOf(this.value);
    }

    /* JADX INFO: renamed from: getValue, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object m1003getValue() {
        return getValue();
    }

    public int hashCode() {
        long r0 = Double.doubleToLongBits(this.value);
        return (int) (r0 ^ (r0 >>> 32));
    }

    public void increment() {
        this.value += 1.0d;
    }

    @Override // java.lang.Number
    public int intValue() {
        return (int) this.value;
    }

    public boolean isInfinite() {
        return Double.isInfinite(this.value);
    }

    public boolean isNaN() {
        return Double.isNaN(this.value);
    }

    @Override // java.lang.Number
    public long longValue() {
        return (long) this.value;
    }

    public void setValue(double r1) {
        this.value = r1;
    }

    public void setValue(Number r3) {
        this.value = r3.doubleValue();
    }

    public /* bridge */ /* synthetic */ void setValue(Object r1) {
        setValue((Number) r1);
    }

    public void subtract(double r3) {
        this.value -= r3;
    }

    public void subtract(Number r5) {
        this.value -= r5.doubleValue();
    }

    public Double toDouble() {
        return Double.valueOf(doubleValue());
    }

    public String toString() {
        return String.valueOf(this.value);
    }
}
