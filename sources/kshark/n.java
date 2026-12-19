package kshark;

import com.inmobi.commons.core.configs.AdConfig;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.j0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.BufferedSource;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class n {

    @NotNull
    public static final a e = null;
    private static final int f = 0;
    private static final int g = 0;
    private static final int h = 0;
    private static final int i = 0;
    private static final int j = 0;
    private static final int k = 0;
    private static final int l = 0;
    private static final int m = 0;
    private static final int n = 0;
    private static final int o = 0;
    private static final int p = 0;
    private static final int q = 0;
    private static final int r = 0;
    private static final int s = 0;

    @NotNull
    private final BufferedSource a;
    private long b;
    private final int c;

    @NotNull
    private final int[] d;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        e = new a(null);
        PrimitiveType r0 = PrimitiveType.BOOLEAN;
        f = r0.getByteSize();
        PrimitiveType r1 = PrimitiveType.CHAR;
        g = r1.getByteSize();
        PrimitiveType r2 = PrimitiveType.BYTE;
        h = r2.getByteSize();
        PrimitiveType r3 = PrimitiveType.SHORT;
        i = r3.getByteSize();
        PrimitiveType r4 = PrimitiveType.INT;
        j = r4.getByteSize();
        PrimitiveType r5 = PrimitiveType.LONG;
        k = r5.getByteSize();
        l = r0.getHprofType();
        m = r1.getHprofType();
        n = PrimitiveType.FLOAT.getHprofType();
        o = PrimitiveType.DOUBLE.getHprofType();
        p = r2.getHprofType();
        q = r3.getHprofType();
        r = r4.getHprofType();
        s = r5.getHprofType();
    }

    public n(@NotNull k r5, @NotNull BufferedSource r6) {
        Intrinsics.checkNotNullParameter(r5, "header");
        Intrinsics.checkNotNullParameter(r6, "source");
        this.a = r6;
        int r7 = r5.b();
        this.c = r7;
        Map r8 = j0.p(PrimitiveType.Companion.a(), kotlin.o.a(2, Integer.valueOf(r7)));
        Object r9 = kotlin.collections.r.w0(r8.keySet());
        Intrinsics.e(r9);
        int r10 = ((Number) r9).intValue() + 1;
        int[] r0 = new int[r10];
        int r2 = 0;
    L3:
        if (r2 >= r10) goto L9;
        Integer r3 = (Integer) r8.get(Integer.valueOf(r2));
        if (r3 == null) goto L7;
        int r4 = r3.intValue();
    L8:
        r0[r2] = r4;
        r2 = r2 + 1;
        goto L3
    L7:
        r4 = 0;
        goto L8
    L9:
        this.d = r0;
    }

    @NotNull
    public final e.h A() {
        return new e.h(o());
    }

    @NotNull
    public final e.i B() {
        return new e.i(o(), r());
    }

    @NotNull
    public final m.a.AbstractC2811a.c C() {
        long r1 = o();
        int r3 = r();
        int r0 = r();
        return new m.a.AbstractC2811a.c(r1, r3, o(), p(r0));
    }

    @NotNull
    public final m.a.AbstractC2811a.d D() {
        long r0 = o();
        int r2 = r();
        int r3 = r();
        int r4 = N();
        if (r4 != l) goto L6;
        return new m.a.AbstractC2811a.d.C2814a(r0, r2, c(r3));
    L6:
        if (r4 != m) goto L9;
        return new m.a.AbstractC2811a.d.c(r0, r2, g(r3));
    L9:
        if (r4 != n) goto L12;
        return new m.a.AbstractC2811a.d.e(r0, r2, n(r3));
    L12:
        if (r4 != o) goto L15;
        return new m.a.AbstractC2811a.d.C2815d(r0, r2, k(r3));
    L15:
        if (r4 != p) goto L18;
        return new m.a.AbstractC2811a.d.b(r0, r2, e(r3));
    L18:
        if (r4 != q) goto L21;
        return new m.a.AbstractC2811a.d.h(r0, r2, G(r3));
    L21:
        if (r4 != r) goto L24;
        return new m.a.AbstractC2811a.d.f(r0, r2, s(r3));
    L24:
        if (r4 != s) goto L28;
        return new m.a.AbstractC2811a.d.g(r0, r2, z(r3));
    L28:
        throw new IllegalStateException("Unexpected type " + r4);
    }

    @NotNull
    public final e.j E() {
        return new e.j(o());
    }

    public final short F() {
        this.b += (long) i;
        return this.a.readShort();
    }

    @NotNull
    public final short[] G(int r4) {
        short[] r0 = new short[r4];
        int r1 = 0;
    L3:
        if (r1 >= r4) goto L5;
        r0[r1] = F();
        r1 = r1 + 1;
        goto L3
    L5:
        return r0;
    }

    @NotNull
    public final e.k H() {
        return new e.k(o());
    }

    @NotNull
    public final String I(int r5, @NotNull Charset r6) {
        Intrinsics.checkNotNullParameter(r6, "charset");
        long r2 = r5;
        this.b += r2;
        String r7 = this.a.readString(r2, r6);
        Intrinsics.checkNotNullExpressionValue(r7, "source.readString(byteCount.toLong(), charset)");
        return r7;
    }

    @NotNull
    public final e.l J() {
        return new e.l(o(), r());
    }

    @NotNull
    public final e.m K() {
        return new e.m(o(), r(), r());
    }

    @NotNull
    public final e.n L() {
        return new e.n(o());
    }

    @NotNull
    public final e.o M() {
        return new e.o(o());
    }

    public final int N() {
        return d() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    }

    public final long O() {
        return ((long) r()) & 4294967295L;
    }

    public final int P() {
        return F() & 65535;
    }

    @NotNull
    public final String Q(long r3) {
        this.b += r3;
        String r4 = this.a.readUtf8(r3);
        Intrinsics.checkNotNullExpressionValue(r4, "source.readUtf8(byteCount)");
        return r4;
    }

    @NotNull
    public final c0 R(int r4) {
        if (r4 != 2) goto L6;
        return new c0.i(o());
    L6:
        if (r4 != l) goto L9;
        return new c0.a(b());
    L9:
        if (r4 != m) goto L12;
        return new c0.c(f());
    L12:
        if (r4 != n) goto L15;
        return new c0.f(m());
    L15:
        if (r4 != o) goto L18;
        return new c0.e(j());
    L18:
        if (r4 != p) goto L21;
        return new c0.b(d());
    L21:
        if (r4 != q) goto L24;
        return new c0.j(F());
    L24:
        if (r4 != r) goto L27;
        return new c0.g(r());
    L27:
        if (r4 != s) goto L31;
        return new c0.h(y());
    L31:
        throw new IllegalStateException("Unknown type " + r4);
    }

    @NotNull
    public final e.p S() {
        return new e.p(o());
    }

    public final int T(int r2) {
        return this.d[r2];
    }

    public final void U(int r5) {
        long r2 = r5;
        this.b += r2;
        this.a.skip(r2);
    }

    public final void V(long r3) {
        this.b += r3;
        this.a.skip(r3);
    }

    public final void W() {
        int r0 = P();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L5;
        U(PrimitiveType.SHORT.getByteSize());
        U(T(N()));
        r1 = r1 + 1;
        goto L3
    }

    public final void X() {
        int r0 = P();
        U((this.c + 1) * r0);
    }

    public final void Y() {
        U((j * 2) + (this.c * 7));
        W();
    }

    public final void Z() {
        int r0 = this.c;
        int r1 = j;
        U((((((((r0 + r1) + r0) + r0) + r0) + r0) + r0) + r0) + r1);
        int r2 = P();
        int r3 = 0;
        int r4 = 0;
    L3:
        if (r4 >= r2) goto L5;
        U(i);
        U(this.d[N()]);
        r4 = r4 + 1;
        goto L3
    L5:
        int r5 = P();
    L6:
        if (r3 >= r5) goto L8;
        U(this.c);
        int r6 = N();
        U(this.d[r6]);
        r3 = r3 + 1;
        goto L6
    L8:
        U(P() * (this.c + h));
    }

    public final long a() {
        return this.b;
    }

    public final void a0() {
        int r0 = P();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L9;
        U(this.c);
        int r2 = N();
        if (r2 != 2) goto L7;
        int r3 = this.c;
    L8:
        U(r3);
        r1 = r1 + 1;
        goto L3
    L7:
        r3 = ((Number) j0.i(PrimitiveType.Companion.a(), Integer.valueOf(r2))).intValue();
        goto L8
    }

    public final boolean b() {
        this.b += (long) f;
        if (this.a.readByte() == 0) goto L5;
        return true;
    L5:
        return false;
    }

    public final void b0() {
        int r0 = this.c;
        U(r0 + r0);
    }

    @NotNull
    public final boolean[] c(int r5) {
        boolean[] r0 = new boolean[r5];
        int r2 = 0;
    L3:
        if (r2 >= r5) goto L9;
        if (d() == 0) goto L7;
        boolean r3 = true;
    L8:
        r0[r2] = r3;
        r2 = r2 + 1;
        goto L3
    L7:
        r3 = false;
        goto L8
    L9:
        return r0;
    }

    public final void c0() {
        int r0 = this.c;
        U((j + r0) + r0);
        U(r());
    }

    public final byte d() {
        this.b += (long) h;
        return this.a.readByte();
    }

    public final void d0() {
        U(this.c + j);
        int r0 = r();
        int r1 = this.c;
        U(r1 + (r0 * r1));
    }

    @NotNull
    public final byte[] e(int r5) {
        long r2 = r5;
        this.b += r2;
        byte[] r6 = this.a.readByteArray(r2);
        Intrinsics.checkNotNullExpressionValue(r6, "source.readByteArray(byteCount.toLong())");
        return r6;
    }

    public final void e0() {
        U(this.c + j);
        int r0 = r();
        int r1 = N();
        U(r0 * this.d[r1]);
    }

    public final char f() {
        return I(g, kotlin.text.b.d).charAt(0);
    }

    @NotNull
    public final char[] g(int r4) {
        char[] r0 = new char[r4];
        int r1 = 0;
    L3:
        if (r1 >= r4) goto L5;
        r0[r1] = f();
        r1 = r1 + 1;
        goto L3
    L5:
        return r0;
    }

    @NotNull
    public final m.a.AbstractC2811a.C2812a h() {
        n r0 = this;
        long r2 = o();
        int r4 = r();
        long r5 = o();
        long r7 = o();
        long r9 = o();
        long r11 = o();
        o();
        o();
        int r13 = r();
        int r1 = P();
        int r15 = 0;
    L3:
        if (r15 >= r1) goto L5;
        r0.U(i);
        r0.U(r0.d[N()]);
        r15 = r15 + 1;
        goto L3
    L5:
        int r3 = P();
        ArrayList r14 = new ArrayList(r3);
        int r16 = 0;
    L6:
        long r17 = r11;
        if (r16 >= r3) goto L9;
        long r12 = o();
        int r19 = r3;
        int r6 = N();
        int r20 = r13;
        r14.add(new m.a.AbstractC2811a.C2812a.b(r12, r6, r0.R(r6)));
        r16 = r16 + 1;
        r0 = this;
        r11 = r17;
        r3 = r19;
        r13 = r20;
        goto L6
    L9:
        int r21 = r13;
        int r8 = P();
        ArrayList r18 = new ArrayList(r8);
        int r10 = 0;
    L10:
        if (r10 >= r8) goto L13;
        int r110 = r8;
        r18.add(new m.a.AbstractC2811a.C2812a.C2813a(o(), N()));
        r10 = r10 + 1;
        r8 = r110;
        goto L10
    L13:
        return new m.a.AbstractC2811a.C2812a(r2, r4, r5, r7, r9, r17, r21, r14, r18);
    }

    @NotNull
    public final e.a i() {
        return new e.a(o());
    }

    public final double j() {
        kotlin.jvm.internal.r r0 = kotlin.jvm.internal.r.a;
        return Double.longBitsToDouble(y());
    }

    @NotNull
    public final double[] k(int r5) {
        double[] r0 = new double[r5];
        int r1 = 0;
    L3:
        if (r1 >= r5) goto L5;
        r0[r1] = j();
        r1 = r1 + 1;
        goto L3
    L5:
        return r0;
    }

    @NotNull
    public final e.b l() {
        return new e.b(o());
    }

    public final float m() {
        kotlin.jvm.internal.s r0 = kotlin.jvm.internal.s.a;
        return Float.intBitsToFloat(r());
    }

    @NotNull
    public final float[] n(int r4) {
        float[] r0 = new float[r4];
        int r1 = 0;
    L3:
        if (r1 >= r4) goto L5;
        r0[r1] = m();
        r1 = r1 + 1;
        goto L3
    L5:
        return r0;
    }

    public final long o() {
        int r0 = this.c;
        if (r0 != 1) goto L5;
        int r1 = d();
    L17:
        return r1;
    L5:
        if (r0 != 2) goto L7;
        r1 = F();
        goto L17
    L7:
        if (r0 != 4) goto L9;
        r1 = r();
        goto L17
    L9:
        if (r0 != 8) goto L12;
        return y();
    L12:
        throw new IllegalArgumentException("ID Length must be 1, 2, 4, or 8");
    }

    @NotNull
    public final long[] p(int r5) {
        long[] r0 = new long[r5];
        int r1 = 0;
    L3:
        if (r1 >= r5) goto L5;
        r0[r1] = o();
        r1 = r1 + 1;
        goto L3
    L5:
        return r0;
    }

    @NotNull
    public final m.a.AbstractC2811a.b q() {
        return new m.a.AbstractC2811a.b(o(), r(), o(), e(r()));
    }

    public final int r() {
        this.b += (long) j;
        return this.a.readInt();
    }

    @NotNull
    public final int[] s(int r4) {
        int[] r0 = new int[r4];
        int r1 = 0;
    L3:
        if (r1 >= r4) goto L5;
        r0[r1] = r();
        r1 = r1 + 1;
        goto L3
    L5:
        return r0;
    }

    @NotNull
    public final e.c t() {
        return new e.c(o());
    }

    @NotNull
    public final e.d u() {
        return new e.d(o(), r(), r());
    }

    @NotNull
    public final e.C2807e v() {
        return new e.C2807e(o(), o());
    }

    @NotNull
    public final e.f w() {
        return new e.f(o(), r(), r());
    }

    @NotNull
    public final e.g x() {
        return new e.g(o(), r(), r());
    }

    public final long y() {
        this.b += (long) k;
        return this.a.readLong();
    }

    @NotNull
    public final long[] z(int r5) {
        long[] r0 = new long[r5];
        int r1 = 0;
    L3:
        if (r1 >= r5) goto L5;
        r0[r1] = y();
        r1 = r1 + 1;
        goto L3
    L5:
        return r0;
    }
}
