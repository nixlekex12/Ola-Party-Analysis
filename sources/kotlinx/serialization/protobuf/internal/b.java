package kotlinx.serialization.protobuf.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class b {

    @NotNull
    private static final a c = null;

    @Deprecated
    @NotNull
    private static final int[] d = null;

    @NotNull
    private byte[] a;
    private int b;

    @Metadata
    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        c = new a(null);
        int[] r1 = new int[65];
        int r2 = 0;
    L3:
        if (r2 >= 65) goto L5;
        r1[r2] = (63 - r2) / 7;
        r2 = r2 + 1;
        goto L3
    L5:
        d = r1;
    }

    public b() {
        this.a = new byte[32];
    }

    private final void a(long r8, int r10) {
        int r0 = 0;
    L3:
        if (r0 >= r10) goto L5;
        this.a[this.b + r0] = (byte) ((127 & r8) | 128);
        r8 = r8 >>> 7;
        r0 = r0 + 1;
        goto L3
    L5:
        byte[] r1 = this.a;
        int r2 = this.b;
        r1[r2 + r10] = (byte) r8;
        this.b = r2 + (r10 + 1);
    }

    private final void d(int r8) {
        int r0 = this.b;
        if ((r0 + r8) > this.a.length) goto L5;
        return;
    L5:
        byte[] r9 = new byte[Integer.highestOneBit(r0 + r8) << 1];
        kotlin.collections.j.i(this.a, r9, 0, 0, 0, 14, null);
        this.a = r9;
    }

    private final int g(long r2) {
        return d[Long.numberOfLeadingZeros(r2)];
    }

    public final void b(int r4) {
        d(5);
        if ((r4 & (-128)) != 0) goto L6;
        byte[] r0 = this.a;
        int r1 = this.b;
        this.b = r1 + 1;
        r0[r1] = (byte) r4;
        return;
    L6:
        long r2 = r4;
        a(r2, g(r2));
    }

    public final void c(long r3) {
        int r0 = g(r3);
        d(r0 + 1);
        a(r3, r0);
    }

    public final int e() {
        return this.b;
    }

    @NotNull
    public final byte[] f() {
        int r4 = this.b;
        byte[] r7 = new byte[r4];
        kotlin.collections.j.i(this.a, r7, 0, 0, r4, 2, null);
        return r7;
    }

    public final void h(@NotNull b r5) {
        Intrinsics.checkNotNullParameter(r5, "output");
        int r0 = r5.e();
        d(r0);
        kotlin.collections.j.g(r5.a, this.a, this.b, 0, r0);
        this.b += r0;
    }

    public final void i(@NotNull byte[] r5) {
        Intrinsics.checkNotNullParameter(r5, "buffer");
        int r0 = r5.length;
        if (r0 != 0) goto L5;
        return;
    L5:
        d(r0);
        kotlin.collections.j.g(r5, this.a, this.b, 0, r0);
        this.b += r0;
    }

    public final void j(int r5) {
        d(4);
        int r0 = 3;
    L4:
        if ((-1) >= r0) goto L6;
        byte[] r1 = this.a;
        int r2 = this.b;
        this.b = r2 + 1;
        r1[r2] = (byte) (r5 >> (r0 * 8));
        r0 = r0 - 1;
        goto L4
    }

    public final void k(long r6) {
        d(8);
        int r0 = 7;
    L4:
        if ((-1) >= r0) goto L6;
        byte[] r1 = this.a;
        int r2 = this.b;
        this.b = r2 + 1;
        r1[r2] = (byte) (r6 >> (r0 * 8));
        r0 = r0 - 1;
        goto L4
    }
}
