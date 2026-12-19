package kshark.internal;

import com.inmobi.commons.core.configs.AdConfig;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.j0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.s;
import kshark.PrimitiveType;
import kshark.c0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class d {

    @NotNull
    public static final a d = null;
    private static final int e = 0;
    private static final int f = 0;
    private static final int g = 0;
    private static final int h = 0;
    private static final int i = 0;
    private static final int j = 0;
    private static final int k = 0;
    private static final int l = 0;
    private final int a;

    @NotNull
    private final byte[] b;
    private int c;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        d = new a(null);
        e = PrimitiveType.BOOLEAN.getHprofType();
        f = PrimitiveType.CHAR.getHprofType();
        g = PrimitiveType.FLOAT.getHprofType();
        h = PrimitiveType.DOUBLE.getHprofType();
        i = PrimitiveType.BYTE.getHprofType();
        j = PrimitiveType.SHORT.getHprofType();
        k = PrimitiveType.INT.getHprofType();
        l = PrimitiveType.LONG.getHprofType();
    }

    public d(int r2, @NotNull byte[] r3) {
        Intrinsics.checkNotNullParameter(r3, "classFieldBytes");
        this.a = r2;
        this.b = r3;
    }

    private final boolean d() {
        if (e() == 0) goto L5;
        return true;
    L5:
        return false;
    }

    private final byte e() {
        byte[] r0 = this.b;
        int r1 = this.c;
        this.c = r1 + 1;
        return r0[r1];
    }

    private final char f() {
        return (char) l();
    }

    private final double g() {
        r r0 = r.a;
        return Double.longBitsToDouble(k());
    }

    private final float h() {
        s r0 = s.a;
        return Float.intBitsToFloat(j());
    }

    private final long i() {
        int r0 = this.a;
        if (r0 != 1) goto L5;
        int r1 = e();
    L17:
        return r1;
    L5:
        if (r0 != 2) goto L7;
        r1 = l();
        goto L17
    L7:
        if (r0 != 4) goto L9;
        r1 = j();
        goto L17
    L9:
        if (r0 != 8) goto L12;
        return k();
    L12:
        throw new IllegalArgumentException("ID Length must be 1, 2, 4, or 8");
    }

    private final int j() {
        byte[] r0 = this.b;
        int r1 = this.c;
        int r2 = r1 + 1;
        int r3 = r2 + 1;
        int r4 = ((r0[r1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | ((r0[r2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16);
        int r5 = r3 + 1;
        int r6 = r4 | ((r0[r3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8);
        this.c = r5 + 1;
        return (r0[r5] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | r6;
    }

    private final long k() {
        byte[] r0 = this.b;
        int r1 = this.c;
        int r2 = r1 + 1;
        long r3 = (((long) r0[r1]) & 255) << 56;
        int r4 = r2 + 1;
        int r5 = r4 + 1;
        long r6 = (r3 | ((((long) r0[r2]) & 255) << 48)) | ((((long) r0[r4]) & 255) << 40);
        int r7 = r5 + 1;
        long r8 = r6 | ((((long) r0[r5]) & 255) << 32);
        int r9 = r7 + 1;
        long r10 = r8 | ((((long) r0[r7]) & 255) << 24);
        int r11 = r9 + 1;
        long r12 = r10 | ((((long) r0[r9]) & 255) << 16);
        int r13 = r11 + 1;
        long r14 = r12 | ((((long) r0[r11]) & 255) << 8);
        this.c = r13 + 1;
        return r14 | (((long) r0[r13]) & 255);
    }

    private final short l() {
        byte[] r0 = this.b;
        int r1 = this.c;
        int r2 = r1 + 1;
        int r3 = (r0[r1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8;
        this.c = r2 + 1;
        return (short) ((r0[r2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | r3);
    }

    private final int m() {
        return e() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    }

    private final int n() {
        return l() & 65535;
    }

    private final c0 o(int r4) {
        if (r4 != 2) goto L6;
        return new c0.i(i());
    L6:
        if (r4 != e) goto L9;
        return new c0.a(d());
    L9:
        if (r4 != f) goto L12;
        return new c0.c(f());
    L12:
        if (r4 != g) goto L15;
        return new c0.f(h());
    L15:
        if (r4 != h) goto L18;
        return new c0.e(g());
    L18:
        if (r4 != i) goto L21;
        return new c0.b(e());
    L21:
        if (r4 != j) goto L24;
        return new c0.j(l());
    L24:
        if (r4 != k) goto L27;
        return new c0.g(j());
    L27:
        if (r4 != l) goto L31;
        return new c0.h(k());
    L31:
        throw new IllegalStateException("Unknown type " + r4);
    }

    private final void p() {
        int r0 = n();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L9;
        this.c += this.a;
        int r2 = m();
        int r3 = this.c;
        if (r2 != 2) goto L7;
        int r4 = this.a;
    L8:
        this.c = r3 + r4;
        r1 = r1 + 1;
        goto L3
    L7:
        r4 = ((Number) j0.i(PrimitiveType.Companion.a(), Integer.valueOf(r2))).intValue();
        goto L8
    }

    @NotNull
    public final List<kshark.m.a.AbstractC2811a.C2812a.C2813a> a(@NotNull h.a r7) {
        Intrinsics.checkNotNullParameter(r7, "indexedClass");
        this.c = r7.c();
        p();
        int r8 = n();
        ArrayList r0 = new ArrayList(r8);
        int r1 = 0;
    L3:
        if (r1 >= r8) goto L5;
        r0.add(new kshark.m.a.AbstractC2811a.C2812a.C2813a(i(), m()));
        r1 = r1 + 1;
        goto L3
    L5:
        return r0;
    }

    public final boolean b(@NotNull h.a r5) {
        Intrinsics.checkNotNullParameter(r5, "indexedClass");
        this.c = r5.c();
        p();
        int r6 = n();
        int r1 = 0;
    L3:
        if (r1 >= r6) goto L9;
        this.c += this.a;
        if (m() == 2) goto L6;
        r1 = r1 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }

    @NotNull
    public final List<kshark.m.a.AbstractC2811a.C2812a.b> c(@NotNull h.a r8) {
        Intrinsics.checkNotNullParameter(r8, "indexedClass");
        this.c = r8.c();
        int r9 = n();
        ArrayList r0 = new ArrayList(r9);
        int r1 = 0;
    L3:
        if (r1 >= r9) goto L5;
        long r2 = i();
        int r4 = m();
        r0.add(new kshark.m.a.AbstractC2811a.C2812a.b(r2, r4, o(r4)));
        r1 = r1 + 1;
        goto L3
    L5:
        return r0;
    }
}
