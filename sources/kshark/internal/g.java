package kshark.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.s;
import kshark.PrimitiveType;
import kshark.c0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class g {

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

    @NotNull
    private final kshark.m.a.AbstractC2811a.b a;
    private final int b;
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

    public g(@NotNull kshark.m.a.AbstractC2811a.b r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "record");
        this.a = r2;
        this.b = r3;
    }

    private final boolean a() {
        byte[] r0 = this.a.a();
        int r1 = this.c;
        byte r2 = r0[r1];
        this.c = r1 + 1;
        if (r2 != 0) goto L7;
        return false;
    L7:
        return true;
    }

    private final byte b() {
        byte[] r0 = this.a.a();
        int r1 = this.c;
        byte r2 = r0[r1];
        this.c = r1 + 1;
        return r2;
    }

    private final char c() {
        String r0 = new String(this.a.a(), this.c, 2, kotlin.text.b.d);
        this.c += 2;
        return r0.charAt(0);
    }

    private final double d() {
        r r0 = r.a;
        return Double.longBitsToDouble(h());
    }

    private final float e() {
        s r0 = s.a;
        return Float.intBitsToFloat(g());
    }

    private final long f() {
        int r0 = this.b;
        if (r0 != 1) goto L5;
        int r1 = b();
    L17:
        return r1;
    L5:
        if (r0 != 2) goto L7;
        r1 = i();
        goto L17
    L7:
        if (r0 != 4) goto L9;
        r1 = g();
        goto L17
    L9:
        if (r0 != 8) goto L12;
        return h();
    L12:
        throw new IllegalArgumentException("ID Length must be 1, 2, 4, or 8");
    }

    private final int g() {
        int r0 = c.a(this.a.a(), this.c);
        this.c += 4;
        return r0;
    }

    private final long h() {
        long r0 = c.b(this.a.a(), this.c);
        this.c += 8;
        return r0;
    }

    private final short i() {
        short r0 = c.c(this.a.a(), this.c);
        this.c += 2;
        return r0;
    }

    @NotNull
    public final c0 j(@NotNull kshark.m.a.AbstractC2811a.C2812a.C2813a r4) {
        Intrinsics.checkNotNullParameter(r4, "field");
        int r0 = r4.b();
        if (r0 != 2) goto L6;
        return new c0.i(f());
    L6:
        if (r0 != e) goto L9;
        return new c0.a(a());
    L9:
        if (r0 != f) goto L12;
        return new c0.c(c());
    L12:
        if (r0 != g) goto L15;
        return new c0.f(e());
    L15:
        if (r0 != h) goto L18;
        return new c0.e(d());
    L18:
        if (r0 != i) goto L21;
        return new c0.b(b());
    L21:
        if (r0 != j) goto L24;
        return new c0.j(i());
    L24:
        if (r0 != k) goto L27;
        return new c0.g(g());
    L27:
        if (r0 != l) goto L31;
        return new c0.h(h());
    L31:
        throw new IllegalStateException("Unknown type " + r4.b());
    }
}
