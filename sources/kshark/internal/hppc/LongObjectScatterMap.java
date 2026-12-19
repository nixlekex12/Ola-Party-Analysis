package kshark.internal.hppc;

import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.d0;
import kotlin.sequences.Sequence;
import kotlin.sequences.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class LongObjectScatterMap<T> {

    @NotNull
    private long[] a;

    @NotNull
    private T[] b;
    private int c;
    private int d;
    private int e;
    private boolean f;
    private double g;

    public LongObjectScatterMap() {
        this.a = new long[0];
        this.b = (T[]) new Object[0];
        this.g = 0.75d;
        f(4);
    }

    public static final /* synthetic */ boolean a(LongObjectScatterMap r0) {
        return r0.f;
    }

    public static final /* synthetic */ long[] b(LongObjectScatterMap r0) {
        return r0.a;
    }

    public static final /* synthetic */ Object[] c(LongObjectScatterMap r0) {
        return r0.b;
    }

    private final void d(int r9) {
        long[] r0 = this.a;
        T[] r1 = this.b;
        int r2 = r9 + 1;
        this.a = new long[r2];     // Catch: OutOfMemoryError -> L6
        this.b = (T[]) new Object[r2];     // Catch: OutOfMemoryError -> L6
        this.e = a.a.a(r9, this.g);
        this.d = r9 - 1;
        return;
    L6:
        e = move-exception;
        this.a = r0;
        this.b = r1;
        d0 r3 = d0.a;
        String r10 = String.format(Locale.ROOT, "Not enough memory to allocate buffers for rehashing: %,d -> %,d", Arrays.copyOf(new Object[]{Integer.valueOf(this.d + 1), Integer.valueOf(r9)}, 2));
        Intrinsics.checkNotNullExpressionValue(r10, "format(locale, format, *args)");
        throw new RuntimeException(r10, e);
    }

    private final void e(int r8, long r9, T r11) {
        long[] r0 = this.a;
        T[] r1 = this.b;
        d(a.a.d(this.d + 1, i(), this.g));
        r0[r8] = r9;
        r1[r8] = r11;
        l(r0, r1);
    }

    private final int j(long r2) {
        return a.a.c(r2);
    }

    private final void l(long[] r13, T[] r14) {
        long[] r0 = this.a;
        T[] r1 = this.b;
        int r2 = this.d;
        int r3 = r13.length - 1;
        r0[r0.length - 1] = r13[r3];
        r1[r1.length - 1] = r14[r3];
    L3:
        r3 = r3 - 1;
        if (r3 < 0) goto L12;
        long r4 = r13[r3];
        if (r4 == 0) goto L3;
        int r8 = j(r4);
    L8:
        int r9 = r8 & r2;
        if (r0[r9] == 0) goto L11;
        r8 = r9 + 1;
        goto L8
    L11:
        r0[r9] = r4;
        r1[r9] = r14[r3];
        goto L3
    }

    public final void f(int r6) {
        if (r6 <= this.e) goto L8;
        long[] r0 = this.a;
        T[] r1 = this.b;
        d(a.a.b(r6, this.g));
        if (k() == true) goto L9;
        l(r0, r1);
        return;
    L9:
        return;
    }

    @NotNull
    public final Sequence<d<T>> g() {
        final int r0 = this.d + 1;
        final Ref$IntRef r1 = new Ref$IntRef();
        r1.element = -1;
        return k.i(new LongObjectScatterMap$entrySequence$1(r1, r0, this));
    }

    @Nullable
    public final T h(long r10) {
        if (r10 == 0) goto L5;
        long[] r3 = this.a;
        int r4 = this.d;
        int r5 = j(r10) & r4;
        long r6 = r3[r5];
    L10:
        if (r6 == 0) goto L16;
        if (r6 == r10) goto L14;
        r5 = (r5 + 1) & r4;
        r6 = r3[r5];
        goto L10
    L14:
        return this.b[r5];
    L16:
        return null;
    L5:
        if (this.f == true) goto L7;
        return null;
    L7:
        return this.b[this.d + 1];
    }

    public final int i() {
        return this.c + (this.f ? 1 : 0);
    }

    public final boolean k() {
        if (i() != 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Nullable
    public final T m(long r10, T r12) {
        int r0 = this.d;
        if (r10 != 0) goto L6;
        this.f = true;
        T[] r11 = this.b;
        int r1 = r0 + 1;
        T r13 = r11[r1];
        r11[r1] = r12;
        return r13;
    L6:
        long[] r4 = this.a;
        int r5 = j(r10) & r0;
        long r6 = r4[r5];
    L8:
        if (r6 == 0) goto L15;
        if (r6 == r10) goto L11;
        r5 = (r5 + 1) & r0;
        r6 = r4[r5];
        goto L8
    L11:
        T[] r14 = this.b;
        T r15 = r14[r5];
        r14[r5] = r12;
        return r15;
    L15:
        if (this.c != this.e) goto L17;
        e(r5, r10, r12);
    L18:
        this.c++;
        return null;
    L17:
        r4[r5] = r10;
        this.b[r5] = r12;
        goto L18
    }
}
