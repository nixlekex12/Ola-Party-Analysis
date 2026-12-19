package kotlinx.serialization.internal;

import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@PublishedApi
public final class c0 {

    @NotNull
    private static final a e = null;

    @Deprecated
    @NotNull
    private static final long[] f = null;

    @NotNull
    private final kotlinx.serialization.descriptors.f a;

    @NotNull
    private final Function2<kotlinx.serialization.descriptors.f, Integer, Boolean> b;
    private long c;

    @NotNull
    private final long[] d;

    @Metadata
    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        e = new a(null);
        f = new long[0];
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c0(@NotNull kotlinx.serialization.descriptors.f r3, @NotNull Function2<? super kotlinx.serialization.descriptors.f, ? super Integer, Boolean> r4) {
        Intrinsics.checkNotNullParameter(r3, "descriptor");
        Intrinsics.checkNotNullParameter(r4, "readIfAbsent");
        this.a = r3;
        this.b = r4;
        int r5 = r3.f();
        long r0 = 0;
        if (r5 > 64) goto L8;
        if (r5 == 64) goto L7;
        r0 = (-1) << r5;
    L7:
        this.c = r0;
        this.d = f;
        return;
    L8:
        this.c = 0;
        this.d = e(r5);
    }

    private final void b(int r7) {
        int r0 = (r7 >>> 6) - 1;
        long[] r1 = this.d;
        r1[r0] = r1[r0] | (1 << (r7 & 63));
    }

    private final int c() {
        int r0 = this.d.length;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L12;
        int r2 = r1 + 1;
        int r3 = r2 * 64;
        long r5 = this.d[r1];
    L6:
        if (r5 == (-1)) goto L11;
        int r4 = Long.numberOfTrailingZeros(~r5);
        r5 = r5 | (1 << r4);
        int r6 = r4 + r3;
        if (this.b.invoke(this.a, Integer.valueOf(r6)).booleanValue() == false) goto L6;
        this.d[r1] = r5;
        return r6;
    L11:
        this.d[r1] = r5;
        r1 = r2;
        goto L3
    L12:
        return -1;
    }

    private final long[] e(int r5) {
        long[] r0 = new long[(r5 - 1) >>> 6];
        if ((r5 & 63) == 0) goto L5;
        r0[kotlin.collections.j.J(r0)] = (-1) << r5;
    L5:
        return r0;
    }

    public final void a(int r5) {
        if (r5 >= 64) goto L5;
        this.c |= 1 << r5;
        return;
    L5:
        b(r5);
    }

    public final int d() {
        int r0 = this.a.f();
    L3:
        long r1 = this.c;
        if (r1 == (-1)) goto L9;
        int r2 = Long.numberOfTrailingZeros(~r1);
        this.c |= 1 << r2;
        if (this.b.invoke(this.a, Integer.valueOf(r2)).booleanValue() == false) goto L3;
        return r2;
    L9:
        if (r0 > 64) goto L11;
        return -1;
    L11:
        return c();
    }
}
