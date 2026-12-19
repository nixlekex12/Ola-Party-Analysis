package com.google.common.util.concurrent;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.primitives.ImmutableLongArray;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicLongArray;

/* JADX INFO: loaded from: classes2.dex */
@ElementTypesAreNonnullByDefault
@GwtIncompatible
public class AtomicDoubleArray implements Serializable {
    private static final long serialVersionUID = 0;
    private transient AtomicLongArray longs;

    public AtomicDoubleArray(int r2) {
        this.longs = new AtomicLongArray(r2);
    }

    public AtomicDoubleArray(double[] r6) {
        int r0 = r6.length;
        long[] r1 = new long[r0];
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L5;
        r1[r2] = Double.doubleToRawLongBits(r6[r2]);
        r2 = r2 + 1;
        goto L3
    L5:
        this.longs = new AtomicLongArray(r1);
    }

    private void readObject(ObjectInputStream r6) throws IOException, ClassNotFoundException {
        r6.defaultReadObject();
        int r0 = r6.readInt();
        ImmutableLongArray.b r1 = ImmutableLongArray.builder();
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L5;
        r1.a(Double.doubleToRawLongBits(r6.readDouble()));
        r2 = r2 + 1;
        goto L3
    L5:
        this.longs = new AtomicLongArray(r1.d().toArray());
    }

    private void writeObject(ObjectOutputStream r5) throws IOException {
        r5.defaultWriteObject();
        int r0 = length();
        r5.writeInt(r0);
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L5;
        r5.writeDouble(get(r1));
        r1 = r1 + 1;
        goto L3
    }

    @CanIgnoreReturnValue
    public double addAndGet(int r10, double r11) {
    L2:
        long r3 = this.longs.get(r10);
        double r7 = Double.longBitsToDouble(r3) + r11;
        long r5 = Double.doubleToRawLongBits(r7);
        if (this.longs.compareAndSet(r10, r3, r5) == false) goto L2;
        return r7;
    }

    public final boolean compareAndSet(int r7, double r8, double r10) {
        return this.longs.compareAndSet(r7, Double.doubleToRawLongBits(r8), Double.doubleToRawLongBits(r10));
    }

    public final double get(int r3) {
        return Double.longBitsToDouble(this.longs.get(r3));
    }

    @CanIgnoreReturnValue
    public final double getAndAdd(int r10, double r11) {
    L2:
        long r3 = this.longs.get(r10);
        double r7 = Double.longBitsToDouble(r3);
        long r5 = Double.doubleToRawLongBits(r7 + r11);
        if (this.longs.compareAndSet(r10, r3, r5) == false) goto L2;
        return r7;
    }

    public final double getAndSet(int r2, double r3) {
        long r4 = Double.doubleToRawLongBits(r3);
        return Double.longBitsToDouble(this.longs.getAndSet(r2, r4));
    }

    public final void lazySet(int r2, double r3) {
        long r4 = Double.doubleToRawLongBits(r3);
        this.longs.lazySet(r2, r4);
    }

    public final int length() {
        return this.longs.length();
    }

    public final void set(int r2, double r3) {
        long r4 = Double.doubleToRawLongBits(r3);
        this.longs.set(r2, r4);
    }

    public String toString() {
        int r0 = length() - 1;
        if (r0 != (-1)) goto L6;
        return "[]";
    L6:
        StringBuilder r1 = new StringBuilder((r0 + 1) * 19);
        r1.append('[');
        int r2 = 0;
    L7:
        r1.append(Double.longBitsToDouble(this.longs.get(r2)));
        if (r2 == r0) goto L9;
        r1.append(',');
        r1.append(' ');
        r2 = r2 + 1;
        goto L7
    L9:
        r1.append(']');
        return r1.toString();
    }

    public final boolean weakCompareAndSet(int r7, double r8, double r10) {
        return this.longs.weakCompareAndSet(r7, Double.doubleToRawLongBits(r8), Double.doubleToRawLongBits(r10));
    }
}
