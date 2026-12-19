package com.google.common.math;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.j;
import com.google.common.base.l;
import com.google.common.base.o;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@ElementTypesAreNonnullByDefault
@Beta
@GwtIncompatible
public final class PairedStats implements Serializable {
    private static final long serialVersionUID = 0;
    private final double sumOfProductsOfDeltas;
    private final Stats xStats;
    private final Stats yStats;

    PairedStats(Stats r1, Stats r2, double r3) {
        this.xStats = r1;
        this.yStats = r2;
        this.sumOfProductsOfDeltas = r3;
    }

    private static double ensureInUnitRange(double r3) {
        if (r3 < 1.0d) goto L6;
        return 1.0d;
    L6:
        if (r3 > (-1.0d)) goto L8;
        return -1.0d;
    L8:
        return r3;
    }

    private static double ensurePositive(double r3) {
        if (r3 <= 0.0d) goto L5;
        return r3;
    L5:
        return Double.MIN_VALUE;
    }

    public static PairedStats fromByteArray(byte[] r4) {
        o.p(r4);
        if (r4.length != 88) goto L5;
        boolean r0 = true;
    L6:
        o.g(r0, "Expected PairedStats.BYTES = %s, got %s", 88, r4.length);
        ByteBuffer r5 = ByteBuffer.wrap(r4).order(ByteOrder.LITTLE_ENDIAN);
        return new PairedStats(Stats.readFrom(r5), Stats.readFrom(r5), r5.getDouble());
    L5:
        r0 = false;
        goto L6
    }

    public long count() {
        return this.xStats.count();
    }

    public boolean equals(@CheckForNull Object r6) {
        if (r6 != null) goto L6;
        return false;
    L6:
        if (PairedStats.class == r6.getClass()) goto L8;
        return false;
    L8:
        PairedStats r7 = (PairedStats) r6;
        if (this.xStats.equals(r7.xStats) == true) goto L11;
        return false;
    L11:
        if (this.yStats.equals(r7.yStats) == true) goto L13;
        return false;
    L13:
        if (Double.doubleToLongBits(this.sumOfProductsOfDeltas) != Double.doubleToLongBits(r7.sumOfProductsOfDeltas)) goto L18;
        return true;
    L18:
        return false;
    }

    public int hashCode() {
        return l.b(new Object[]{this.xStats, this.yStats, Double.valueOf(this.sumOfProductsOfDeltas)});
    }

    public d leastSquaresFit() {
        boolean r2 = true;
        if (count() <= 1) goto L5;
        boolean r0 = true;
    L6:
        o.v(r0);
        if (Double.isNaN(this.sumOfProductsOfDeltas) == true) goto L9;
        double r1 = this.xStats.sumOfSquaresOfDeltas();
        if (r1 <= 0.0d) goto L19;
        if (this.yStats.sumOfSquaresOfDeltas() <= 0.0d) goto L17;
        return d.c(this.xStats.mean(), this.yStats.mean()).a(this.sumOfProductsOfDeltas / r1);
    L17:
        return d.b(this.yStats.mean());
    L19:
        if (this.yStats.sumOfSquaresOfDeltas() > 0.0d) goto L22;
        r2 = false;
    L22:
        o.v(r2);
        return d.d(this.xStats.mean());
    L9:
        return d.a();
    L5:
        r0 = false;
        goto L6
    }

    public double pearsonsCorrelationCoefficient() {
        boolean r2 = true;
        if (count() <= 1) goto L5;
        boolean r0 = true;
    L6:
        o.v(r0);
        if (Double.isNaN(this.sumOfProductsOfDeltas) == false) goto L10;
        return Double.NaN;
    L10:
        double r1 = xStats().sumOfSquaresOfDeltas();
        double r4 = yStats().sumOfSquaresOfDeltas();
        if (r1 <= 0.0d) goto L13;
        boolean r8 = true;
    L14:
        o.v(r8);
        if (r4 > 0.0d) goto L18;
        r2 = false;
    L18:
        o.v(r2);
        double r3 = ensurePositive(r1 * r4);
        return ensureInUnitRange(this.sumOfProductsOfDeltas / Math.sqrt(r3));
    L13:
        r8 = false;
        goto L14
    L5:
        r0 = false;
        goto L6
    }

    public double populationCovariance() {
        if (count() == 0) goto L5;
        boolean r0 = true;
    L6:
        o.v(r0);
        return this.sumOfProductsOfDeltas / count();
    L5:
        r0 = false;
        goto L6
    }

    public double sampleCovariance() {
        if (count() <= 1) goto L5;
        boolean r0 = true;
    L6:
        o.v(r0);
        return this.sumOfProductsOfDeltas / (count() - 1);
    L5:
        r0 = false;
        goto L6
    }

    double sumOfProductsOfDeltas() {
        return this.sumOfProductsOfDeltas;
    }

    public byte[] toByteArray() {
        ByteBuffer r0 = ByteBuffer.allocate(88).order(ByteOrder.LITTLE_ENDIAN);
        this.xStats.writeTo(r0);
        this.yStats.writeTo(r0);
        r0.putDouble(this.sumOfProductsOfDeltas);
        return r0.array();
    }

    public String toString() {
        long r0 = count();
        j.b r1 = j.b(this).d("xStats", this.xStats).d("yStats", this.yStats);
        if (r0 <= 0) goto L7;
        return r1.a("populationCovariance", populationCovariance()).toString();
    L7:
        return r1.toString();
    }

    public Stats xStats() {
        return this.xStats;
    }

    public Stats yStats() {
        return this.yStats;
    }
}
