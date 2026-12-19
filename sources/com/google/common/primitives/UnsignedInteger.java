package com.google.common.primitives;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.o;
import java.math.BigInteger;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
public final class UnsignedInteger extends Number implements Comparable<UnsignedInteger> {
    public static final UnsignedInteger MAX_VALUE = null;
    public static final UnsignedInteger ONE = null;
    public static final UnsignedInteger ZERO = null;
    private final int value;

    static {
        ZERO = fromIntBits(0);
        ONE = fromIntBits(1);
        MAX_VALUE = fromIntBits(-1);
    }

    private UnsignedInteger(int r1) {
        this.value = r1 & (-1);
    }

    public static UnsignedInteger fromIntBits(int r1) {
        return new UnsignedInteger(r1);
    }

    public static UnsignedInteger valueOf(long r3) {
        if ((4294967295L & r3) != r3) goto L5;
        boolean r0 = true;
    L6:
        o.h(r0, "value (%s) is outside the range for an unsigned integer value", r3);
        return fromIntBits((int) r3);
    L5:
        r0 = false;
        goto L6
    }

    public static UnsignedInteger valueOf(String r1) {
        return valueOf(r1, 10);
    }

    public static UnsignedInteger valueOf(String r0, int r1) {
        return fromIntBits(UnsignedInts.d(r0, r1));
    }

    public static UnsignedInteger valueOf(BigInteger r2) {
        o.p(r2);
        if (r2.signum() >= 0) goto L5;
    L7:
        boolean r0 = false;
    L8:
        o.k(r0, "value (%s) is outside the range for an unsigned integer value", r2);
        return fromIntBits(r2.intValue());
    L5:
        if (r2.bitLength() > 32) goto L7;
        r0 = true;
        goto L8
    }

    public BigInteger bigIntegerValue() {
        return BigInteger.valueOf(longValue());
    }

    /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
    public int compareTo2(UnsignedInteger r2) {
        o.p(r2);
        return UnsignedInts.a(this.value, r2.value);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(UnsignedInteger r1) {
        return compareTo2(r1);
    }

    public UnsignedInteger dividedBy(UnsignedInteger r2) {
        return fromIntBits(UnsignedInts.b(this.value, ((UnsignedInteger) o.p(r2)).value));
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return longValue();
    }

    public boolean equals(@CheckForNull Object r3) {
        if ((r3 instanceof UnsignedInteger) == true) goto L5;
        return false;
    L5:
        if (this.value != ((UnsignedInteger) r3).value) goto L9;
        return true;
    L9:
        return false;
    }

    @Override // java.lang.Number
    public float floatValue() {
        return longValue();
    }

    public int hashCode() {
        return this.value;
    }

    @Override // java.lang.Number
    public int intValue() {
        return this.value;
    }

    @Override // java.lang.Number
    public long longValue() {
        return UnsignedInts.f(this.value);
    }

    public UnsignedInteger minus(UnsignedInteger r2) {
        return fromIntBits(this.value - ((UnsignedInteger) o.p(r2)).value);
    }

    public UnsignedInteger mod(UnsignedInteger r2) {
        return fromIntBits(UnsignedInts.e(this.value, ((UnsignedInteger) o.p(r2)).value));
    }

    public UnsignedInteger plus(UnsignedInteger r2) {
        return fromIntBits(this.value + ((UnsignedInteger) o.p(r2)).value);
    }

    @GwtIncompatible
    public UnsignedInteger times(UnsignedInteger r2) {
        return fromIntBits(this.value * ((UnsignedInteger) o.p(r2)).value);
    }

    public String toString() {
        return toString(10);
    }

    public String toString(int r2) {
        return UnsignedInts.g(this.value, r2);
    }
}
