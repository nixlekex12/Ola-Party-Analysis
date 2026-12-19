package kshark.internal;

import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class SortedBytesMap {
    private final boolean a;
    private final int b;

    @NotNull
    private final byte[] c;
    private final int d;
    private final int e;
    private final int f;

    public SortedBytesMap(boolean r2, int r3, @NotNull byte[] r4) {
        Intrinsics.checkNotNullParameter(r4, "sortedEntries");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        if (r2 == false) goto L5;
        int r5 = 8;
    L6:
        this.d = r5;
        int r6 = r5 + r3;
        this.e = r6;
        this.f = r4.length / r6;
        return;
    L5:
        r5 = 4;
        goto L6
    }

    public static final /* synthetic */ int a(SortedBytesMap r0) {
        return r0.e;
    }

    public static final /* synthetic */ int b(SortedBytesMap r0) {
        return r0.d;
    }

    public static final /* synthetic */ int c(SortedBytesMap r0) {
        return r0.b;
    }

    public static final /* synthetic */ boolean d(SortedBytesMap r0) {
        return r0.a;
    }

    public static final /* synthetic */ byte[] e(SortedBytesMap r0) {
        return r0.c;
    }

    private final int f(long r7) {
        int r0 = this.f - 1;
        int r1 = 0;
    L3:
        if (r1 > r0) goto L11;
        int r2 = (r1 + r0) >>> 1;
        long r3 = l(r2);
        if (r3 < r7) goto L6;
        if (r3 <= r7) goto L9;
        r0 = r2 - 1;
        goto L3
    L9:
        return r2;
    L6:
        r1 = r2 + 1;
        goto L3
    L11:
        return ~r1;
    }

    @NotNull
    public final Sequence<kshark.internal.hppc.d<b>> g() {
        return kotlin.sequences.k.x(r.W(kotlin.ranges.l.o(0, this.f)), new SortedBytesMap$entrySequence$1(this));
    }

    @Nullable
    public final b h(long r1) {
        int r2 = f(r1);
        if (r2 >= 0) goto L7;
        return null;
    L7:
        return i(r2);
    }

    @NotNull
    public final b i(int r5) {
        int r6 = (r5 * this.e) + this.d;
        return new b(this.c, r6, this.b, this.a);
    }

    public final int j() {
        return this.f;
    }

    public final int k(long r1) {
        return f(r1);
    }

    public final long l(int r3) {
        int r4 = r3 * this.e;
        if (this.a == false) goto L6;
        return c.b(this.c, r4);
    L6:
        return c.a(this.c, r4);
    }
}
