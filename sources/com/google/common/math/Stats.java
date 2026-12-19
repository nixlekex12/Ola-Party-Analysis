package com.google.common.math;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.j;
import com.google.common.base.l;
import com.google.common.base.o;
import com.google.common.primitives.Doubles;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Iterator;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@ElementTypesAreNonnullByDefault
@Beta
@GwtIncompatible
public final class Stats implements Serializable {
    private static final long serialVersionUID = 0;
    private final long count;
    private final double max;
    private final double mean;
    private final double min;
    private final double sumOfSquaresOfDeltas;

    Stats(long r1, double r3, double r5, double r7, double r9) {
        this.count = r1;
        this.mean = r3;
        this.sumOfSquaresOfDeltas = r5;
        this.min = r7;
        this.max = r9;
    }

    public static Stats fromByteArray(byte[] r4) {
        o.p(r4);
        if (r4.length != 40) goto L5;
        boolean r0 = true;
    L6:
        o.g(r0, "Expected Stats.BYTES = %s remaining , got %s", 40, r4.length);
        return readFrom(ByteBuffer.wrap(r4).order(ByteOrder.LITTLE_ENDIAN));
    L5:
        r0 = false;
        goto L6
    }

    public static double meanOf(Iterable<? extends Number> r2) {
        return meanOf(r2.iterator());
    }

    public static double meanOf(Iterator<? extends Number> r10) {
        o.d(r10.hasNext());
        double r0 = r10.next().doubleValue();
        long r4 = 1;
    L4:
        if (r10.hasNext() == false) goto L11;
        double r6 = r10.next().doubleValue();
        r4 = r4 + 1;
        if (Doubles.f(r6) == false) goto L10;
        if (Doubles.f(r0) == false) goto L10;
        r0 = r0 + ((r6 - r0) / r4);
    L10:
        r0 = f.g(r0, r6);
        goto L4
    L11:
        return r0;
    }

    public static double meanOf(double... r7) {
        int r2 = 1;
        if (r7.length <= 0) goto L5;
        boolean r0 = true;
    L6:
        o.d(r0);
        double r1 = r7[0];
    L8:
        if (r2 >= r7.length) goto L16;
        double r3 = r7[r2];
        if (Doubles.f(r3) == true) goto L12;
    L14:
        r1 = f.g(r1, r3);
    L15:
        r2 = r2 + 1;
        goto L8
    L12:
        if (Doubles.f(r1) == false) goto L14;
        r1 = r1 + ((r3 - r1) / ((double) (r2 + 1)));
        goto L15
    L16:
        return r1;
    L5:
        r0 = false;
        goto L6
    }

    public static double meanOf(int... r7) {
        int r2 = 1;
        if (r7.length <= 0) goto L5;
        boolean r0 = true;
    L6:
        o.d(r0);
        double r1 = r7[0];
    L8:
        if (r2 >= r7.length) goto L16;
        double r3 = r7[r2];
        if (Doubles.f(r3) == true) goto L12;
    L14:
        r1 = f.g(r1, r3);
    L15:
        r2 = r2 + 1;
        goto L8
    L12:
        if (Doubles.f(r1) == false) goto L14;
        r1 = r1 + ((r3 - r1) / ((double) (r2 + 1)));
        goto L15
    L16:
        return r1;
    L5:
        r0 = false;
        goto L6
    }

    public static double meanOf(long... r7) {
        int r2 = 1;
        if (r7.length <= 0) goto L5;
        boolean r0 = true;
    L6:
        o.d(r0);
        double r1 = r7[0];
    L8:
        if (r2 >= r7.length) goto L16;
        double r3 = r7[r2];
        if (Doubles.f(r3) == true) goto L12;
    L14:
        r1 = f.g(r1, r3);
    L15:
        r2 = r2 + 1;
        goto L8
    L12:
        if (Doubles.f(r1) == false) goto L14;
        r1 = r1 + ((r3 - r1) / ((double) (r2 + 1)));
        goto L15
    L16:
        return r1;
    L5:
        r0 = false;
        goto L6
    }

    public static Stats of(Iterable<? extends Number> r1) {
        f r0 = new f();
        r0.b(r1);
        return r0.h();
    }

    public static Stats of(Iterator<? extends Number> r1) {
        f r0 = new f();
        r0.c(r1);
        return r0.h();
    }

    public static Stats of(double... r1) {
        f r0 = new f();
        r0.d(r1);
        return r0.h();
    }

    public static Stats of(int... r1) {
        f r0 = new f();
        r0.e(r1);
        return r0.h();
    }

    public static Stats of(long... r1) {
        f r0 = new f();
        r0.f(r1);
        return r0.h();
    }

    static Stats readFrom(ByteBuffer r15) {
        o.p(r15);
        if (r15.remaining() < 40) goto L5;
        boolean r0 = true;
    L6:
        o.g(r0, "Expected at least Stats.BYTES = %s remaining , got %s", 40, r15.remaining());
        return new Stats(r15.getLong(), r15.getDouble(), r15.getDouble(), r15.getDouble(), r15.getDouble());
    L5:
        r0 = false;
        goto L6
    }

    public long count() {
        return this.count;
    }

    public boolean equals(@CheckForNull Object r7) {
        if (r7 != null) goto L6;
        return false;
    L6:
        if (Stats.class == r7.getClass()) goto L8;
        return false;
    L8:
        Stats r8 = (Stats) r7;
        if (this.count == r8.count) goto L11;
        return false;
    L11:
        if (Double.doubleToLongBits(this.mean) == Double.doubleToLongBits(r8.mean)) goto L13;
        return false;
    L13:
        if (Double.doubleToLongBits(this.sumOfSquaresOfDeltas) == Double.doubleToLongBits(r8.sumOfSquaresOfDeltas)) goto L15;
        return false;
    L15:
        if (Double.doubleToLongBits(this.min) == Double.doubleToLongBits(r8.min)) goto L17;
        return false;
    L17:
        if (Double.doubleToLongBits(this.max) != Double.doubleToLongBits(r8.max)) goto L24;
        return true;
    L24:
        return false;
    }

    public int hashCode() {
        return l.b(new Object[]{Long.valueOf(this.count), Double.valueOf(this.mean), Double.valueOf(this.sumOfSquaresOfDeltas), Double.valueOf(this.min), Double.valueOf(this.max)});
    }

    public double max() {
        if (this.count == 0) goto L5;
        boolean r0 = true;
    L6:
        o.v(r0);
        return this.max;
    L5:
        r0 = false;
        goto L6
    }

    public double mean() {
        if (this.count == 0) goto L5;
        boolean r0 = true;
    L6:
        o.v(r0);
        return this.mean;
    L5:
        r0 = false;
        goto L6
    }

    public double min() {
        if (this.count == 0) goto L5;
        boolean r0 = true;
    L6:
        o.v(r0);
        return this.min;
    L5:
        r0 = false;
        goto L6
    }

    public double populationStandardDeviation() {
        return Math.sqrt(populationVariance());
    }

    public double populationVariance() {
        if (this.count <= 0) goto L5;
        boolean r0 = true;
    L6:
        o.v(r0);
        if (Double.isNaN(this.sumOfSquaresOfDeltas) == false) goto L11;
        return Double.NaN;
    L11:
        if (this.count != 1) goto L15;
        return 0.0d;
    L15:
        return b.a(this.sumOfSquaresOfDeltas) / count();
    L5:
        r0 = false;
        goto L6
    }

    public double sampleStandardDeviation() {
        return Math.sqrt(sampleVariance());
    }

    public double sampleVariance() {
        if (this.count <= 1) goto L5;
        boolean r0 = true;
    L6:
        o.v(r0);
        if (Double.isNaN(this.sumOfSquaresOfDeltas) == false) goto L11;
        return Double.NaN;
    L11:
        return b.a(this.sumOfSquaresOfDeltas) / (this.count - 1);
    L5:
        r0 = false;
        goto L6
    }

    public double sum() {
        return this.mean * this.count;
    }

    double sumOfSquaresOfDeltas() {
        return this.sumOfSquaresOfDeltas;
    }

    public byte[] toByteArray() {
        ByteBuffer r0 = ByteBuffer.allocate(40).order(ByteOrder.LITTLE_ENDIAN);
        writeTo(r0);
        return r0.array();
    }

    public String toString() {
        long r0 = count();
        j.b r1 = j.b(this).c("count", this.count);
        if (r0 <= 0) goto L7;
        return r1.a("mean", this.mean).a("populationStandardDeviation", populationStandardDeviation()).a("min", this.min).a("max", this.max).toString();
    L7:
        return r1.toString();
    }

    void writeTo(ByteBuffer r5) {
        o.p(r5);
        if (r5.remaining() < 40) goto L5;
        boolean r0 = true;
    L6:
        o.g(r0, "Expected at least Stats.BYTES = %s remaining , got %s", 40, r5.remaining());
        r5.putLong(this.count).putDouble(this.mean).putDouble(this.sumOfSquaresOfDeltas).putDouble(this.min).putDouble(this.max);
        return;
    L5:
        r0 = false;
        goto L6
    }
}
