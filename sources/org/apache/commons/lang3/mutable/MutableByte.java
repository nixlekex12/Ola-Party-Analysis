package org.apache.commons.lang3.mutable;

/* JADX INFO: loaded from: classes10.dex */
public class MutableByte extends Number implements Comparable<MutableByte> {
    private static final long serialVersionUID = -1585823265;
    private byte value;

    public MutableByte() {
    }

    public MutableByte(byte r1) {
        this.value = r1;
    }

    public MutableByte(Number r1) {
        this.value = r1.byteValue();
    }

    public MutableByte(String r1) throws NumberFormatException {
        this.value = Byte.parseByte(r1);
    }

    public void add(byte r2) {
        this.value = (byte) (this.value + r2);
    }

    public void add(Number r2) {
        this.value = (byte) (this.value + r2.byteValue());
    }

    @Override // java.lang.Number
    public byte byteValue() {
        return this.value;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(MutableByte r1) {
        return compareTo2(r1);
    }

    /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
    public int compareTo2(MutableByte r2) {
        byte r3 = r2.value;
        byte r0 = this.value;
        if (r0 >= r3) goto L5;
        return -1;
    L5:
        if (r0 != r3) goto L7;
        return 0;
    L7:
        return 1;
    }

    public void decrement() {
        this.value = (byte) (this.value - 1);
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return this.value;
    }

    public boolean equals(Object r3) {
        if ((r3 instanceof MutableByte) == true) goto L5;
        return false;
    L5:
        if (this.value != ((MutableByte) r3).byteValue()) goto L9;
        return true;
    L9:
        return false;
    }

    @Override // java.lang.Number
    public float floatValue() {
        return this.value;
    }

    public Byte getValue() {
        return Byte.valueOf(this.value);
    }

    /* JADX INFO: renamed from: getValue, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object m1002getValue() {
        return getValue();
    }

    public int hashCode() {
        return this.value;
    }

    public void increment() {
        this.value = (byte) (this.value + 1);
    }

    @Override // java.lang.Number
    public int intValue() {
        return this.value;
    }

    @Override // java.lang.Number
    public long longValue() {
        return this.value;
    }

    public void setValue(byte r1) {
        this.value = r1;
    }

    public void setValue(Number r1) {
        this.value = r1.byteValue();
    }

    public /* bridge */ /* synthetic */ void setValue(Object r1) {
        setValue((Number) r1);
    }

    public void subtract(byte r2) {
        this.value = (byte) (this.value - r2);
    }

    public void subtract(Number r2) {
        this.value = (byte) (this.value - r2.byteValue());
    }

    public Byte toByte() {
        return Byte.valueOf(byteValue());
    }

    public String toString() {
        return String.valueOf(this.value);
    }
}
