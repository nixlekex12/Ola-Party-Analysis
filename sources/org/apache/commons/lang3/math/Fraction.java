package org.apache.commons.lang3.math;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes10.dex */
public final class Fraction extends Number implements Comparable<Fraction> {
    public static final Fraction FOUR_FIFTHS = null;
    public static final Fraction ONE = null;
    public static final Fraction ONE_FIFTH = null;
    public static final Fraction ONE_HALF = null;
    public static final Fraction ONE_QUARTER = null;
    public static final Fraction ONE_THIRD = null;
    public static final Fraction THREE_FIFTHS = null;
    public static final Fraction THREE_QUARTERS = null;
    public static final Fraction TWO_FIFTHS = null;
    public static final Fraction TWO_QUARTERS = null;
    public static final Fraction TWO_THIRDS = null;
    public static final Fraction ZERO = null;
    private static final long serialVersionUID = 65382027393090L;
    private final int denominator;
    private transient int hashCode;
    private final int numerator;
    private transient String toProperString;
    private transient String toString;

    static {
        ZERO = new Fraction(0, 1);
        ONE = new Fraction(1, 1);
        ONE_HALF = new Fraction(1, 2);
        ONE_THIRD = new Fraction(1, 3);
        TWO_THIRDS = new Fraction(2, 3);
        ONE_QUARTER = new Fraction(1, 4);
        TWO_QUARTERS = new Fraction(2, 4);
        THREE_QUARTERS = new Fraction(3, 4);
        ONE_FIFTH = new Fraction(1, 5);
        TWO_FIFTHS = new Fraction(2, 5);
        THREE_FIFTHS = new Fraction(3, 5);
        FOUR_FIFTHS = new Fraction(4, 5);
    }

    private Fraction(int r1, int r2) {
        this.numerator = r1;
        this.denominator = r2;
    }

    private static int addAndCheck(int r3, int r4) {
        long r0 = ((long) r3) + ((long) r4);
        if (r0 < (-2147483648L)) goto L9;
        if (r0 > 2147483647L) goto L9;
        return (int) r0;
    L9:
        throw new ArithmeticException("overflow: add");
    }

    private Fraction addSub(Fraction r6, boolean r7) {
        if (r6 == null) goto L35;
        if (this.numerator != 0) goto L10;
        if (r7 == false) goto L8;
        return r6;
    L8:
        return r6.negate();
    L10:
        if (r6.numerator != 0) goto L12;
        return this;
    L12:
        int r0 = greatestCommonDivisor(this.denominator, r6.denominator);
        if (r0 != 1) goto L20;
        int r1 = mulAndCheck(this.numerator, r6.denominator);
        int r2 = mulAndCheck(r6.numerator, this.denominator);
        if (r7 == false) goto L17;
        int r8 = addAndCheck(r1, r2);
    L19:
        return new Fraction(r8, mulPosAndCheck(this.denominator, r6.denominator));
    L17:
        r8 = subAndCheck(r1, r2);
        goto L19
    L20:
        BigInteger r3 = BigInteger.valueOf(this.numerator).multiply(BigInteger.valueOf(r6.denominator / r0));
        BigInteger r4 = BigInteger.valueOf(r6.numerator).multiply(BigInteger.valueOf(this.denominator / r0));
        if (r7 == false) goto L23;
        BigInteger r9 = r3.add(r4);
    L24:
        int r5 = r9.mod(BigInteger.valueOf(r0)).intValue();
        if (r5 != 0) goto L27;
        int r10 = r0;
    L28:
        BigInteger r11 = r9.divide(BigInteger.valueOf(r10));
        if (r11.bitLength() > 31) goto L33;
        return new Fraction(r11.intValue(), mulPosAndCheck(this.denominator / r0, r6.denominator / r10));
    L33:
        throw new ArithmeticException("overflow: numerator too large after multiply");
    L27:
        r10 = greatestCommonDivisor(r5, r0);
        goto L28
    L23:
        r9 = r3.subtract(r4);
        goto L24
    L35:
        throw new IllegalArgumentException("The fraction must not be null");
    }

    public static Fraction getFraction(double r23) {
        if (r23 >= 0.0d) goto L5;
        int r1 = -1;
    L6:
        double r2 = Math.abs(r23);
        if (r2 > 2.147483647E9d) goto L27;
        if (Double.isNaN(r2) == true) goto L27;
        int r4 = (int) r2;
        double r3 = r2 - ((double) r4);
        int r5 = (int) r3;
        double r6 = 1.0d;
        double r8 = r3 - ((double) r5);
        double r10 = Double.MAX_VALUE;
        int r17 = r1;
        int r12 = 1;
        int r13 = 0;
        int r14 = 0;
        int r15 = 1;
        int r16 = 1;
    L11:
        int r0 = (int) (r6 / r8);
        double r24 = r10;
        double r7 = r6 - (((double) r0) * r8);
        int r9 = (r5 * r12) + r13;
        int r11 = (r5 * r14) + r15;
        r10 = Math.abs(r3 - (((double) r9) / ((double) r11)));
        int r18 = r16 + 1;
        if (r24 <= r10) goto L20;
        if (r11 > 10000) goto L20;
        if (r11 <= 0) goto L20;
        int r19 = 25;
        if (r18 >= 25) goto L21;
        r16 = r18;
        int r20 = r14;
        r14 = r11;
        r5 = r0;
        r13 = r12;
        r12 = r9;
        r15 = r20;
        r6 = r8;
        r8 = r7;
    L21:
        if (r18 == r19) goto L25;
        return getReducedFraction((r12 + (r4 * r14)) * r17, r14);
    L25:
        throw new ArithmeticException("Unable to convert double to fraction");
    L20:
        r19 = 25;
    L27:
        throw new ArithmeticException("The value must not be greater than Integer.MAX_VALUE or NaN");
    L5:
        r1 = 1;
        goto L6
    }

    public static Fraction getFraction(int r1, int r2) {
        if (r2 == 0) goto L13;
        if (r2 >= 0) goto L11;
        if (r1 == Integer.MIN_VALUE) goto L9;
        if (r2 == Integer.MIN_VALUE) goto L9;
        r1 = -r1;
        r2 = -r2;
    L9:
        throw new ArithmeticException("overflow: can't negate");
    L11:
        return new Fraction(r1, r2);
    L13:
        throw new ArithmeticException("The denominator must not be zero");
    }

    public static Fraction getFraction(int r4, int r5, int r6) {
        if (r6 == 0) goto L22;
        if (r6 < 0) goto L20;
        if (r5 < 0) goto L18;
        long r0 = ((long) r4) * ((long) r6);
        if (r4 >= 0) goto L8;
        long r1 = r0 - ((long) r5);
    L10:
        if (r1 < (-2147483648L)) goto L16;
        if (r1 > 2147483647L) goto L16;
        return new Fraction((int) r1, r6);
    L16:
        throw new ArithmeticException("Numerator too large to represent as an Integer.");
    L8:
        r1 = r0 + ((long) r5);
        goto L10
    L18:
        throw new ArithmeticException("The numerator must not be negative");
    L20:
        throw new ArithmeticException("The denominator must not be negative");
    L22:
        throw new ArithmeticException("The denominator must not be zero");
    }

    public static Fraction getFraction(String r5) {
        if (r5 == null) goto L22;
        if (r5.indexOf(46) >= 0) goto L6;
        int r0 = r5.indexOf(32);
        if (r0 <= 0) goto L15;
        int r4 = Integer.parseInt(r5.substring(0, r0));
        String r6 = r5.substring(r0 + 1);
        int r1 = r6.indexOf(47);
        if (r1 < 0) goto L14;
        return getFraction(r4, Integer.parseInt(r6.substring(0, r1)), Integer.parseInt(r6.substring(r1 + 1)));
    L14:
        throw new NumberFormatException("The fraction could not be parsed as the format X Y/Z");
    L15:
        int r2 = r5.indexOf(47);
        if (r2 >= 0) goto L20;
        return getFraction(Integer.parseInt(r5), 1);
    L20:
        return getFraction(Integer.parseInt(r5.substring(0, r2)), Integer.parseInt(r5.substring(r2 + 1)));
    L6:
        return getFraction(Double.parseDouble(r5));
    L22:
        throw new IllegalArgumentException("The string must not be null");
    }

    public static Fraction getReducedFraction(int r2, int r3) {
        if (r3 == 0) goto L20;
        if (r2 != 0) goto L7;
        return ZERO;
    L7:
        if (r3 == Integer.MIN_VALUE) goto L9;
    L11:
        if (r3 >= 0) goto L17;
        if (r2 == Integer.MIN_VALUE) goto L16;
        if (r3 == Integer.MIN_VALUE) goto L16;
        r2 = -r2;
        r3 = -r3;
    L16:
        throw new ArithmeticException("overflow: can't negate");
    L17:
        int r0 = greatestCommonDivisor(r2, r3);
        return new Fraction(r2 / r0, r3 / r0);
    L9:
        if ((r2 & 1) != 0) goto L11;
        r2 = r2 / 2;
        r3 = r3 / 2;
        goto L11
    L20:
        throw new ArithmeticException("The denominator must not be zero");
    }

    private static int greatestCommonDivisor(int r6, int r7) {
        if (r6 == 0) goto L40;
        if (r7 == 0) goto L40;
        if (Math.abs(r6) != 1) goto L9;
    L38:
        return 1;
    L9:
        if (Math.abs(r7) == 1) goto L38;
        if (r6 <= 0) goto L13;
        r6 = -r6;
    L13:
        if (r7 <= 0) goto L15;
        r7 = -r7;
    L15:
        int r1 = 0;
    L16:
        int r3 = r6 & 1;
        if (r3 != 0) goto L22;
        if ((r7 & 1) != 0) goto L22;
        if (r1 >= 31) goto L22;
        r6 = r6 / 2;
        r7 = r7 / 2;
        r1 = r1 + 1;
    L22:
        if (r1 == 31) goto L37;
        if (r3 != 1) goto L25;
        int r0 = r7;
    L27:
        if ((r0 & 1) == 0) goto L28;
        if (r0 <= 0) goto L31;
        r6 = -r0;
    L32:
        r0 = (r7 - r6) / 2;
        if (r0 != 0) goto L27;
        return (-r6) * (1 << r1);
    L31:
        r7 = r0;
        goto L32
    L28:
        r0 = r0 / 2;
        goto L27
    L25:
        r0 = -(r6 / 2);
        goto L27
    L37:
        throw new ArithmeticException("overflow: gcd is 2^31");
    L40:
        if (r6 == Integer.MIN_VALUE) goto L45;
        if (r7 == Integer.MIN_VALUE) goto L45;
        return Math.abs(r6) + Math.abs(r7);
    L45:
        throw new ArithmeticException("overflow: gcd is 2^31");
    }

    private static int mulAndCheck(int r3, int r4) {
        long r0 = ((long) r3) * ((long) r4);
        if (r0 < (-2147483648L)) goto L9;
        if (r0 > 2147483647L) goto L9;
        return (int) r0;
    L9:
        throw new ArithmeticException("overflow: mul");
    }

    private static int mulPosAndCheck(int r3, int r4) {
        long r0 = ((long) r3) * ((long) r4);
        if (r0 > 2147483647L) goto L7;
        return (int) r0;
    L7:
        throw new ArithmeticException("overflow: mulPos");
    }

    private static int subAndCheck(int r3, int r4) {
        long r0 = ((long) r3) - ((long) r4);
        if (r0 < (-2147483648L)) goto L9;
        if (r0 > 2147483647L) goto L9;
        return (int) r0;
    L9:
        throw new ArithmeticException("overflow: add");
    }

    public Fraction abs() {
        if (this.numerator < 0) goto L6;
        return this;
    L6:
        return negate();
    }

    public Fraction add(Fraction r2) {
        return addSub(r2, true);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Fraction r1) {
        return compareTo2(r1);
    }

    /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
    public int compareTo2(Fraction r8) {
        if (this != r8) goto L5;
        return 0;
    L5:
        int r1 = this.numerator;
        int r2 = r8.numerator;
        if (r1 == r2) goto L8;
    L10:
        long r3 = ((long) r1) * ((long) r8.denominator);
        long r4 = ((long) r2) * ((long) this.denominator);
        if (r3 != r4) goto L13;
        return 0;
    L13:
        if (r3 >= r4) goto L16;
        return -1;
    L16:
        return 1;
    L8:
        if (this.denominator != r8.denominator) goto L10;
        return 0;
    }

    public Fraction divideBy(Fraction r2) {
        if (r2 == null) goto L10;
        if (r2.numerator == 0) goto L8;
        return multiplyBy(r2.invert());
    L8:
        throw new ArithmeticException("The fraction to divide by must not be zero");
    L10:
        throw new IllegalArgumentException("The fraction must not be null");
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return ((double) this.numerator) / ((double) this.denominator);
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Fraction) == true) goto L8;
        return false;
    L8:
        Fraction r6 = (Fraction) r5;
        if (getNumerator() == r6.getNumerator()) goto L11;
    L13:
        return false;
    L11:
        if (getDenominator() != r6.getDenominator()) goto L13;
        return true;
    }

    @Override // java.lang.Number
    public float floatValue() {
        return this.numerator / this.denominator;
    }

    public int getDenominator() {
        return this.denominator;
    }

    public int getNumerator() {
        return this.numerator;
    }

    public int getProperNumerator() {
        return Math.abs(this.numerator % this.denominator);
    }

    public int getProperWhole() {
        return this.numerator / this.denominator;
    }

    public int hashCode() {
        if (this.hashCode != 0) goto L6;
        this.hashCode = ((getNumerator() + 629) * 37) + getDenominator();
    L6:
        return this.hashCode;
    }

    @Override // java.lang.Number
    public int intValue() {
        return this.numerator / this.denominator;
    }

    public Fraction invert() {
        int r0 = this.numerator;
        if (r0 == 0) goto L15;
        if (r0 == Integer.MIN_VALUE) goto L13;
        int r2 = this.denominator;
        if (r0 >= 0) goto L11;
        return new Fraction(-r2, -r0);
    L11:
        return new Fraction(r2, r0);
    L13:
        throw new ArithmeticException("overflow: can't negate numerator");
    L15:
        throw new ArithmeticException("Unable to invert zero.");
    }

    @Override // java.lang.Number
    public long longValue() {
        return ((long) this.numerator) / ((long) this.denominator);
    }

    public Fraction multiplyBy(Fraction r5) {
        if (r5 == null) goto L13;
        int r0 = this.numerator;
        if (r0 == 0) goto L11;
        if (r5.numerator == 0) goto L11;
        int r1 = greatestCommonDivisor(r0, r5.denominator);
        int r2 = greatestCommonDivisor(r5.numerator, this.denominator);
        return getReducedFraction(mulAndCheck(this.numerator / r1, r5.numerator / r2), mulPosAndCheck(this.denominator / r2, r5.denominator / r1));
    L11:
        return ZERO;
    L13:
        throw new IllegalArgumentException("The fraction must not be null");
    }

    public Fraction negate() {
        int r0 = this.numerator;
        if (r0 == Integer.MIN_VALUE) goto L7;
        return new Fraction(-r0, this.denominator);
    L7:
        throw new ArithmeticException("overflow: too large to negate");
    }

    public Fraction pow(int r4) {
        if (r4 != 1) goto L5;
        return this;
    L5:
        if (r4 != 0) goto L9;
        return ONE;
    L9:
        if (r4 < 0) goto L11;
        Fraction r1 = multiplyBy(this);
        int r2 = r4 % 2;
        int r5 = r4 / 2;
        if (r2 == 0) goto L19;
        return r1.pow(r5).multiplyBy(this);
    L23:
        th = move-exception;
        throw th;
    L19:
        return r1.pow(r5);
    L11:
        if (r4 != Integer.MIN_VALUE) goto L15;
        return invert().pow(2).pow(-(r4 / 2));
    L15:
        return invert().pow(-r4);
    }

    public Fraction reduce() {
        int r0 = this.numerator;
        if (r0 != 0) goto L8;
        Fraction r1 = ZERO;
        if (equals(r1) == true) goto L7;
        return r1;
    L7:
        return this;
    L8:
        int r2 = greatestCommonDivisor(Math.abs(r0), this.denominator);
        if (r2 != 1) goto L12;
        return this;
    L12:
        return getFraction(this.numerator / r2, this.denominator / r2);
    }

    public Fraction subtract(Fraction r2) {
        return addSub(r2, false);
    }

    public String toProperString() {
        if (this.toProperString != null) goto L24;
        int r0 = this.numerator;
        if (r0 != 0) goto L8;
        String r1 = "0";
    L7:
        this.toProperString = r1;
        goto L24
    L8:
        int r2 = this.denominator;
        if (r0 != r2) goto L12;
        r1 = "1";
        goto L7
    L12:
        if (r0 != (r2 * (-1))) goto L14;
        r1 = "-1";
        goto L7
    L14:
        if (r0 <= 0) goto L17;
        r0 = -r0;
    L17:
        if (r0 >= (-r2)) goto L22;
        int r3 = getProperNumerator();
        if (r3 != 0) goto L21;
        r1 = Integer.toString(getProperWhole());
        goto L7
    L21:
        StringBuilder r4 = new StringBuilder(32);
        r4.append(getProperWhole());
        r4.append(' ');
        r4.append(r3);
        r4.append('/');
        r4.append(getDenominator());
        r1 = r4.toString();
        goto L7
    L22:
        StringBuilder r5 = new StringBuilder(32);
        r5.append(getNumerator());
        r5.append('/');
        r5.append(getDenominator());
        r1 = r5.toString();
    L24:
        return this.toProperString;
    }

    public String toString() {
        if (this.toString != null) goto L6;
        StringBuilder r0 = new StringBuilder(32);
        r0.append(getNumerator());
        r0.append('/');
        r0.append(getDenominator());
        this.toString = r0.toString();
    L6:
        return this.toString;
    }
}
