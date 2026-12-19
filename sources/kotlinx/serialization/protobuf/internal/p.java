package kotlinx.serialization.protobuf.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.protobuf.ProtoIntegerType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class p {

    @NotNull
    private final b a;

    @Metadata
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[ProtoIntegerType.values().length];
            r0[ProtoIntegerType.FIXED.ordinal()] = 1;
            r0[ProtoIntegerType.DEFAULT.ordinal()] = 2;
            r0[ProtoIntegerType.SIGNED.ordinal()] = 3;
            a = r0;
        }
    }

    public p(@NotNull b r2) {
        Intrinsics.checkNotNullParameter(r2, "out");
        this.a = r2;
    }

    private final void a(b r2, int r3, ProtoIntegerType r4) {
        int r5 = a.a[r4.ordinal()];
        if (r5 != 1) goto L5;
        this.a.j(c.a(r3));
        return;
    L5:
        if (r5 != 2) goto L7;
        r2.c(r3);
        return;
    L7:
        if (r5 != 3) goto L15;
        r2.b((r3 >> 31) ^ (r3 << 1));
        return;
    }

    static /* synthetic */ void b(p r0, b r1, int r2, ProtoIntegerType r3, int r4, Object r5) {
        if ((r4 & 2) == 0) goto L5;
        r3 = ProtoIntegerType.DEFAULT;
    L5:
        r0.a(r1, r2, r3);
    }

    private final void c(b r3, long r4, ProtoIntegerType r6) {
        int r7 = a.a[r6.ordinal()];
        if (r7 != 1) goto L5;
        this.a.k(c.b(r4));
        return;
    L5:
        if (r7 != 2) goto L7;
    L10:
        r3.c(r4);
        return;
    L7:
        if (r7 != 3) goto L14;
        long r0 = r4 << 1;
        r4 = (r4 >> 63) ^ r0;
        goto L10
    }

    static /* synthetic */ void d(p r0, b r1, long r2, ProtoIntegerType r4, int r5, Object r6) {
        if ((r5 & 2) == 0) goto L5;
        r4 = ProtoIntegerType.DEFAULT;
    L5:
        r0.c(r1, r2, r4);
    }

    private final int e(float r1) {
        return c.a(Float.floatToRawIntBits(r1));
    }

    private final long f(double r1) {
        return c.b(Double.doubleToRawLongBits(r1));
    }

    public final void g(@NotNull byte[] r8) {
        Intrinsics.checkNotNullParameter(r8, "bytes");
        b(this, this.a, r8.length, null, 2, null);
        this.a.i(r8);
    }

    public final void h(@NotNull byte[] r8, int r9) {
        Intrinsics.checkNotNullParameter(r8, "bytes");
        b(this, this.a, (r9 << 3) | 2, null, 2, null);
        g(r8);
    }

    public final void i(double r2) {
        this.a.k(f(r2));
    }

    public final void j(double r7, int r9) {
        b(this, this.a, (r9 << 3) | 1, null, 2, null);
        this.a.k(f(r7));
    }

    public final void k(float r2) {
        this.a.j(e(r2));
    }

    public final void l(float r7, int r8) {
        b(this, this.a, (r8 << 3) | 5, null, 2, null);
        this.a.j(e(r7));
    }

    public final void m(int r7) {
        b(this, this.a, r7, null, 2, null);
    }

    public final void n(int r8, int r9, @NotNull ProtoIntegerType r10) {
        Intrinsics.checkNotNullParameter(r10, "format");
        if (r10 != ProtoIntegerType.FIXED) goto L5;
        int r0 = 5;
    L6:
        b(this, this.a, (r9 << 3) | r0, null, 2, null);
        a(this.a, r8, r10);
        return;
    L5:
        r0 = 0;
        goto L6
    }

    public final void o(long r8) {
        d(this, this.a, r8, null, 2, null);
    }

    public final void p(long r8, int r10, @NotNull ProtoIntegerType r11) {
        Intrinsics.checkNotNullParameter(r11, "format");
        if (r11 != ProtoIntegerType.FIXED) goto L5;
        int r0 = 1;
    L6:
        b(this, this.a, (r10 << 3) | r0, null, 2, null);
        c(this.a, r8, r11);
        return;
    L5:
        r0 = 0;
        goto L6
    }

    public final void q(@NotNull b r8) {
        Intrinsics.checkNotNullParameter(r8, "output");
        b(this, this.a, r8.e(), null, 2, null);
        this.a.h(r8);
    }

    public final void r(@NotNull b r8, int r9) {
        Intrinsics.checkNotNullParameter(r8, "output");
        b(this, this.a, (r9 << 3) | 2, null, 2, null);
        q(r8);
    }

    public final void s(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        g(kotlin.text.h.w(r2));
    }

    public final void t(@NotNull String r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "value");
        h(kotlin.text.h.w(r2), r3);
    }
}
