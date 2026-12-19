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

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class LongLongScatterMap {

    @NotNull
    private long[] a;

    @NotNull
    private long[] b;
    private int c;
    private int d;
    private int e;
    private boolean f;
    private double g;

    @Metadata
    public interface a {
        void a(long r1, long r3);
    }

    public LongLongScatterMap(int r3) {
        this.a = new long[0];
        this.b = new long[0];
        this.g = 0.75d;
        f(r3);
    }

    public static final /* synthetic */ boolean a(LongLongScatterMap r0) {
        return r0.f;
    }

    public static final /* synthetic */ long[] b(LongLongScatterMap r0) {
        return r0.a;
    }

    public static final /* synthetic */ long[] c(LongLongScatterMap r0) {
        return r0.b;
    }

    private final void d(int r9) {
        long[] r0 = this.a;
        long[] r1 = this.b;
        int r2 = r9 + 1;
        this.a = new long[r2];     // Catch: OutOfMemoryError -> L6
        this.b = new long[r2];     // Catch: OutOfMemoryError -> L6
        this.e = kshark.internal.hppc.a.a.a(r9, this.g);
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

    private final void e(int r8, long r9, long r11) {
        long[] r0 = this.a;
        long[] r1 = this.b;
        d(kshark.internal.hppc.a.a.d(this.d + 1, j(), this.g));
        r0[r8] = r9;
        r1[r8] = r11;
        o(r0, r1);
    }

    private final int m(long r2) {
        return kshark.internal.hppc.a.a.c(r2);
    }

    private final void o(long[] r13, long[] r14) {
        long[] r0 = this.a;
        long[] r1 = this.b;
        int r2 = this.d;
        int r3 = r13.length - 1;
        r0[r0.length - 1] = r13[r3];
        r1[r1.length - 1] = r14[r3];
    L3:
        r3 = r3 - 1;
        if (r3 < 0) goto L12;
        long r4 = r13[r3];
        if (r4 == 0) goto L3;
        int r8 = m(r4);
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
        long[] r1 = this.b;
        d(kshark.internal.hppc.a.a.b(r6, this.g));
        if (n() == true) goto L9;
        o(r0, r1);
        return;
    L9:
        return;
    }

    @NotNull
    public final Sequence<c> g() {
        final int r0 = this.d + 1;
        final Ref$IntRef r1 = new Ref$IntRef();
        r1.element = -1;
        return k.i(new LongLongScatterMap$entrySequence$1(r1, r0, this));
    }

    public final void h(@NotNull a r8) {
        Intrinsics.checkNotNullParameter(r8, "forEachCallback");
        int r0 = this.d + 1;
        int r1 = -1;
    L4:
        if (r1 >= r0) goto L10;
    L5:
        r1 = r1 + 1;
        if (r1 >= r0) goto L10;
        long r5 = this.a[r1];
        if (r5 == 0) goto L5;
        r8.a(r5, this.b[r1]);
    L10:
        if (r1 != r0) goto L14;
        if (this.f == false) goto L24;
        r1 = r1 + 1;
        r8.a(0, this.b[r0]);
        goto L4
    L24:
        return;
    }

    public final long i(long r3) {
        int r0 = k(r3);
        if (r0 == (-1)) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == false) goto L10;
        return l(r0);
    L10:
        throw new IllegalArgumentException(("Unknown key " + r3).toString());
    L5:
        r1 = false;
        goto L6
    }

    public final int j() {
        return this.c + (this.f ? 1 : 0);
    }

    public final int k(long r10) {
        if (r10 == 0) goto L5;
        long[] r3 = this.a;
        int r4 = this.d;
        int r5 = m(r10) & r4;
        long r6 = r3[r5];
    L10:
        if (r6 == 0) goto L15;
        if (r6 == r10) goto L13;
        r5 = (r5 + 1) & r4;
        r6 = r3[r5];
        goto L10
    L13:
        return r5;
    L15:
        return -1;
    L5:
        if (this.f == true) goto L7;
        return -1;
    L7:
        return this.d + 1;
    }

    public final long l(int r4) {
        return this.b[r4];
    }

    public final boolean n() {
        if (j() != 0) goto L5;
        return true;
    L5:
        return false;
    }

    public final void p() {
        this.c = 0;
        this.f = false;
        d(kshark.internal.hppc.a.a.b(4, this.g));
    }

    public final long q(long r10, long r12) {
        int r0 = this.d;
        if (r10 != 0) goto L6;
        this.f = true;
        long[] r1 = this.b;
        int r2 = r0 + 1;
        long r3 = r1[r2];
        r1[r2] = r12;
        return r3;
    L6:
        long[] r4 = this.a;
        int r5 = m(r10) & r0;
        long r6 = r4[r5];
    L8:
        if (r6 == 0) goto L15;
        if (r6 == r10) goto L11;
        r5 = (r5 + 1) & r0;
        r6 = r4[r5];
        goto L8
    L11:
        long[] r7 = this.b;
        long r8 = r7[r5];
        r7[r5] = r12;
        return r8;
    L15:
        if (this.c != this.e) goto L17;
        e(r5, r10, r12);
    L18:
        this.c++;
        return 0;
    L17:
        r4[r5] = r10;
        this.b[r5] = r12;
        goto L18
    }
}
