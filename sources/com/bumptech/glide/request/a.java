package com.bumptech.glide.request;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.CheckResult;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;
import com.bumptech.glide.load.resource.bitmap.n;
import com.bumptech.glide.load.resource.bitmap.p;
import com.bumptech.glide.request.a;
import com.bumptech.glide.util.l;
import com.bumptech.glide.util.m;
import java.util.Map;
import okio.Segment;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes.dex */
public abstract class a<T extends a<T>> implements Cloneable {
    private boolean A;
    private int a;
    private float b;

    @NonNull
    private com.bumptech.glide.load.engine.h c;

    @NonNull
    private Priority d;

    @Nullable
    private Drawable f;
    private int g;

    @Nullable
    private Drawable h;
    private int i;
    private boolean j;
    private int k;
    private int l;

    @NonNull
    private com.bumptech.glide.load.c m;
    private boolean n;
    private boolean o;

    @Nullable
    private Drawable p;
    private int q;

    @NonNull
    private com.bumptech.glide.load.f r;

    @NonNull
    private Map<Class<?>, com.bumptech.glide.load.i<?>> s;

    @NonNull
    private Class<?> t;
    private boolean u;

    @Nullable
    private Resources.Theme v;
    private boolean w;
    private boolean x;
    private boolean y;
    private boolean z;

    public a() {
        this.b = 1.0f;
        this.c = com.bumptech.glide.load.engine.h.e;
        this.d = Priority.NORMAL;
        this.j = true;
        this.k = -1;
        this.l = -1;
        this.m = com.bumptech.glide.signature.c.c();
        this.o = true;
        this.r = new com.bumptech.glide.load.f();
        this.s = new com.bumptech.glide.util.b();
        this.t = Object.class;
        this.z = true;
    }

    private boolean L(int r2) {
        return M(this.a, r2);
    }

    private static boolean M(int r0, int r1) {
        if ((r0 & r1) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    @NonNull
    private T W(@NonNull DownsampleStrategy r2, @NonNull com.bumptech.glide.load.i<Bitmap> r3) {
        return (T) e0(r2, r3, false);
    }

    @NonNull
    private T d0(@NonNull DownsampleStrategy r2, @NonNull com.bumptech.glide.load.i<Bitmap> r3) {
        return (T) e0(r2, r3, true);
    }

    @NonNull
    private T e0(@NonNull DownsampleStrategy r1, @NonNull com.bumptech.glide.load.i<Bitmap> r2, boolean r3) {
        if (r3 == false) goto L4;
        T r4 = (T) n0(r1, r2);
    L5:
        r4.z = true;
        return r4;
    L4:
        r4 = (T) X(r1, r2);
        goto L5
    }

    private T f0() {
        return this;
    }

    @NonNull
    public final com.bumptech.glide.load.c A() {
        return this.m;
    }

    public final float B() {
        return this.b;
    }

    @Nullable
    public final Resources.Theme C() {
        return this.v;
    }

    @NonNull
    public final Map<Class<?>, com.bumptech.glide.load.i<?>> D() {
        return this.s;
    }

    public final boolean E() {
        return this.A;
    }

    public final boolean F() {
        return this.x;
    }

    protected final boolean G() {
        return this.w;
    }

    public final boolean H() {
        return L(4);
    }

    public final boolean I() {
        return this.j;
    }

    public final boolean J() {
        return L(8);
    }

    boolean K() {
        return this.z;
    }

    public final boolean N() {
        return L(256);
    }

    public final boolean O() {
        return this.o;
    }

    public final boolean P() {
        return this.n;
    }

    public final boolean Q() {
        return L(2048);
    }

    public final boolean R() {
        return m.y(this.l, this.k);
    }

    @NonNull
    public T S() {
        this.u = true;
        return (T) f0();
    }

    @NonNull
    @CheckResult
    public T T() {
        return (T) X(DownsampleStrategy.e, new com.bumptech.glide.load.resource.bitmap.h());
    }

    @NonNull
    @CheckResult
    public T U() {
        return (T) W(DownsampleStrategy.d, new com.bumptech.glide.load.resource.bitmap.i());
    }

    @NonNull
    @CheckResult
    public T V() {
        return (T) W(DownsampleStrategy.c, new p());
    }

    @NonNull
    final T X(@NonNull DownsampleStrategy r2, @NonNull com.bumptech.glide.load.i<Bitmap> r3) {
        if (this.w == true) goto L5;
        i(r2);
        return (T) m0(r3, false);
    L5:
        return (T) f().X(r2, r3);
    }

    @NonNull
    @CheckResult
    public T Y(int r1) {
        return (T) Z(r1, r1);
    }

    @NonNull
    @CheckResult
    public T Z(int r2, int r3) {
        if (this.w == true) goto L5;
        this.l = r2;
        this.k = r3;
        this.a |= 512;
        return (T) g0();
    L5:
        return (T) f().Z(r2, r3);
    }

    @NonNull
    @CheckResult
    public T a0(@DrawableRes int r2) {
        if (this.w == true) goto L5;
        this.i = r2;
        int r3 = this.a | TJ.FLAG_FORCESSE3;
        this.h = null;
        this.a = r3 & (-65);
        return (T) g0();
    L5:
        return (T) f().a0(r2);
    }

    @NonNull
    @CheckResult
    public T b(@NonNull a<?> r5) {
        if (this.w == false) goto L7;
        return (T) f().b(r5);
    L7:
        if (M(r5.a, 2) == false) goto L10;
        this.b = r5.b;
    L10:
        if (M(r5.a, 262144) == false) goto L13;
        this.x = r5.x;
    L13:
        if (M(r5.a, 1048576) == false) goto L16;
        this.A = r5.A;
    L16:
        if (M(r5.a, 4) == false) goto L19;
        this.c = r5.c;
    L19:
        if (M(r5.a, 8) == false) goto L22;
        this.d = r5.d;
    L22:
        if (M(r5.a, 16) == false) goto L25;
        this.f = r5.f;
        this.g = 0;
        this.a &= -33;
    L25:
        if (M(r5.a, 32) == false) goto L28;
        this.g = r5.g;
        this.f = null;
        this.a &= -17;
    L28:
        if (M(r5.a, 64) == false) goto L31;
        this.h = r5.h;
        this.i = 0;
        this.a &= -129;
    L31:
        if (M(r5.a, TJ.FLAG_FORCESSE3) == false) goto L34;
        this.i = r5.i;
        this.h = null;
        this.a &= -65;
    L34:
        if (M(r5.a, 256) == false) goto L37;
        this.j = r5.j;
    L37:
        if (M(r5.a, 512) == false) goto L40;
        this.l = r5.l;
        this.k = r5.k;
    L40:
        if (M(r5.a, Segment.SHARE_MINIMUM) == false) goto L43;
        this.m = r5.m;
    L43:
        if (M(r5.a, 4096) == false) goto L46;
        this.t = r5.t;
    L46:
        if (M(r5.a, Segment.SIZE) == false) goto L49;
        this.p = r5.p;
        this.q = 0;
        this.a &= -16385;
    L49:
        if (M(r5.a, 16384) == false) goto L52;
        this.q = r5.q;
        this.p = null;
        this.a &= -8193;
    L52:
        if (M(r5.a, 32768) == false) goto L55;
        this.v = r5.v;
    L55:
        if (M(r5.a, 65536) == false) goto L58;
        this.o = r5.o;
    L58:
        if (M(r5.a, 131072) == false) goto L61;
        this.n = r5.n;
    L61:
        if (M(r5.a, 2048) == false) goto L64;
        this.s.putAll(r5.s);
        this.z = r5.z;
    L64:
        if (M(r5.a, 524288) == false) goto L67;
        this.y = r5.y;
    L67:
        if (this.o == true) goto L69;
        this.s.clear();
        int r0 = this.a & (-2049);
        this.n = false;
        this.a = r0 & (-131073);
        this.z = true;
    L69:
        this.a |= r5.a;
        this.r.d(r5.r);
        return (T) g0();
    }

    @NonNull
    @CheckResult
    public T b0(@Nullable Drawable r2) {
        if (this.w == true) goto L5;
        this.h = r2;
        int r3 = this.a | 64;
        this.i = 0;
        this.a = r3 & (-129);
        return (T) g0();
    L5:
        return (T) f().b0(r2);
    }

    @NonNull
    public T c() {
        if (this.u == true) goto L5;
    L9:
        this.w = true;
        return (T) S();
    L5:
        if (this.w == true) goto L9;
        throw new IllegalStateException("You cannot auto lock an already locked options object, try clone() first");
    }

    @NonNull
    @CheckResult
    public T c0(@NonNull Priority r2) {
        if (this.w == true) goto L5;
        this.d = (Priority) l.d(r2);
        this.a |= 8;
        return (T) g0();
    L5:
        return (T) f().c0(r2);
    }

    @CheckResult
    public /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        return f();
    }

    @NonNull
    @CheckResult
    public T e() {
        return (T) n0(DownsampleStrategy.e, new com.bumptech.glide.load.resource.bitmap.h());
    }

    public boolean equals(Object r4) {
        if ((r4 instanceof a) == false) goto L48;
        a r5 = (a) r4;
        if (Float.compare(r5.b, this.b) == 0) goto L7;
        return false;
    L7:
        if (this.g == r5.g) goto L9;
        return false;
    L9:
        if (m.e(this.f, r5.f) == true) goto L11;
        return false;
    L11:
        if (this.i == r5.i) goto L13;
        return false;
    L13:
        if (m.e(this.h, r5.h) == true) goto L15;
        return false;
    L15:
        if (this.q == r5.q) goto L17;
        return false;
    L17:
        if (m.e(this.p, r5.p) == true) goto L19;
        return false;
    L19:
        if (this.j == r5.j) goto L21;
        return false;
    L21:
        if (this.k == r5.k) goto L23;
        return false;
    L23:
        if (this.l == r5.l) goto L25;
        return false;
    L25:
        if (this.n == r5.n) goto L27;
        return false;
    L27:
        if (this.o == r5.o) goto L29;
        return false;
    L29:
        if (this.x == r5.x) goto L31;
        return false;
    L31:
        if (this.y == r5.y) goto L33;
        return false;
    L33:
        if (this.c.equals(r5.c) == true) goto L35;
        return false;
    L35:
        if (this.d == r5.d) goto L37;
        return false;
    L37:
        if (this.r.equals(r5.r) == true) goto L39;
        return false;
    L39:
        if (this.s.equals(r5.s) == true) goto L41;
        return false;
    L41:
        if (this.t.equals(r5.t) == true) goto L43;
        return false;
    L43:
        if (m.e(this.m, r5.m) == true) goto L45;
        return false;
    L45:
        if (m.e(this.v, r5.v) == false) goto L69;
        return true;
    L69:
        return false;
    L48:
        return false;
    }

    @CheckResult
    public T f() {
        T r0 = (T) super.clone();     // Catch: CloneNotSupportedException -> L4
        com.bumptech.glide.load.f r1 = new com.bumptech.glide.load.f();     // Catch: CloneNotSupportedException -> L4
        r0.r = r1;     // Catch: CloneNotSupportedException -> L4
        r1.d(this.r);     // Catch: CloneNotSupportedException -> L4
        com.bumptech.glide.util.b r2 = new com.bumptech.glide.util.b();     // Catch: CloneNotSupportedException -> L4
        r0.s = r2;     // Catch: CloneNotSupportedException -> L4
        r2.putAll(this.s);     // Catch: CloneNotSupportedException -> L4
        r0.u = false;     // Catch: CloneNotSupportedException -> L4
        r0.w = false;     // Catch: CloneNotSupportedException -> L4
        return r0;
    L4:
        e = move-exception;
        throw new RuntimeException(e);
    }

    @NonNull
    @CheckResult
    public T g(@NonNull Class<?> r2) {
        if (this.w == true) goto L5;
        this.t = (Class) l.d(r2);
        this.a |= 4096;
        return (T) g0();
    L5:
        return (T) f().g(r2);
    }

    @NonNull
    protected final T g0() {
        if (this.u == true) goto L7;
        return (T) f0();
    L7:
        throw new IllegalStateException("You cannot modify locked T, consider clone()");
    }

    @NonNull
    @CheckResult
    public T h(@NonNull com.bumptech.glide.load.engine.h r2) {
        if (this.w == true) goto L5;
        this.c = (com.bumptech.glide.load.engine.h) l.d(r2);
        this.a |= 4;
        return (T) g0();
    L5:
        return (T) f().h(r2);
    }

    @NonNull
    @CheckResult
    public <Y> T h0(@NonNull com.bumptech.glide.load.e<Y> r2, @NonNull Y r3) {
        if (this.w == true) goto L5;
        l.d(r2);
        l.d(r3);
        this.r.e(r2, r3);
        return (T) g0();
    L5:
        return (T) f().h0(r2, r3);
    }

    public int hashCode() {
        int r0 = m.o(this.b);
        int r1 = m.r(this.g, r0);
        int r2 = m.s(this.f, r1);
        int r3 = m.r(this.i, r2);
        int r4 = m.s(this.h, r3);
        int r5 = m.r(this.q, r4);
        int r6 = m.s(this.p, r5);
        int r7 = m.t(this.j, r6);
        int r8 = m.r(this.k, r7);
        int r9 = m.r(this.l, r8);
        int r10 = m.t(this.n, r9);
        int r11 = m.t(this.o, r10);
        int r12 = m.t(this.x, r11);
        int r13 = m.t(this.y, r12);
        int r14 = m.s(this.c, r13);
        int r15 = m.s(this.d, r14);
        int r16 = m.s(this.r, r15);
        int r17 = m.s(this.s, r16);
        int r18 = m.s(this.t, r17);
        int r19 = m.s(this.m, r18);
        return m.s(this.v, r19);
    }

    @NonNull
    @CheckResult
    public T i(@NonNull DownsampleStrategy r2) {
        return (T) h0(DownsampleStrategy.h, (DownsampleStrategy) l.d(r2));
    }

    @NonNull
    @CheckResult
    public T i0(@NonNull com.bumptech.glide.load.c r2) {
        if (this.w == true) goto L5;
        this.m = (com.bumptech.glide.load.c) l.d(r2);
        this.a |= Segment.SHARE_MINIMUM;
        return (T) g0();
    L5:
        return (T) f().i0(r2);
    }

    @NonNull
    @CheckResult
    public T j(@DrawableRes int r2) {
        if (this.w == true) goto L5;
        this.g = r2;
        int r3 = this.a | 32;
        this.f = null;
        this.a = r3 & (-17);
        return (T) g0();
    L5:
        return (T) f().j(r2);
    }

    @NonNull
    @CheckResult
    public T j0(@FloatRange float r2) {
        if (this.w == false) goto L7;
        return (T) f().j0(r2);
    L7:
        if (r2 < 0.0f) goto L13;
        if (r2 > 1.0f) goto L13;
        this.b = r2;
        this.a |= 2;
        return (T) g0();
    L13:
        throw new IllegalArgumentException("sizeMultiplier must be between 0 and 1");
    }

    @NonNull
    @CheckResult
    public T k(@Nullable Drawable r2) {
        if (this.w == true) goto L5;
        this.f = r2;
        int r3 = this.a | 16;
        this.g = 0;
        this.a = r3 & (-33);
        return (T) g0();
    L5:
        return (T) f().k(r2);
    }

    @NonNull
    @CheckResult
    public T k0(boolean r3) {
        if (this.w == true) goto L5;
        this.j = !r3;
        this.a |= 256;
        return (T) g0();
    L5:
        return (T) f().k0(true);
    }

    @NonNull
    @CheckResult
    public T l() {
        return (T) d0(DownsampleStrategy.c, new p());
    }

    @NonNull
    @CheckResult
    public T l0(@NonNull com.bumptech.glide.load.i<Bitmap> r2) {
        return (T) m0(r2, true);
    }

    @NonNull
    @CheckResult
    public T m(@NonNull DecodeFormat r3) {
        l.d(r3);
        return (T) h0(com.bumptech.glide.load.resource.bitmap.l.f, r3).h0(com.bumptech.glide.load.resource.gif.i.a, r3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NonNull
    T m0(@NonNull com.bumptech.glide.load.i<Bitmap> r3, boolean r4) {
        if (this.w == true) goto L5;
        n r0 = new n(r3, r4);
        o0(Bitmap.class, r3, r4);
        o0(Drawable.class, r0, r4);
        o0(BitmapDrawable.class, r0.c(), r4);
        o0(com.bumptech.glide.load.resource.gif.c.class, new com.bumptech.glide.load.resource.gif.f(r3), r4);
        return (T) g0();
    L5:
        return (T) f().m0(r3, r4);
    }

    @NonNull
    public final com.bumptech.glide.load.engine.h n() {
        return this.c;
    }

    @NonNull
    @CheckResult
    final T n0(@NonNull DownsampleStrategy r2, @NonNull com.bumptech.glide.load.i<Bitmap> r3) {
        if (this.w == true) goto L5;
        i(r2);
        return (T) l0(r3);
    L5:
        return (T) f().n0(r2, r3);
    }

    public final int o() {
        return this.g;
    }

    @NonNull
    <Y> T o0(@NonNull Class<Y> r2, @NonNull com.bumptech.glide.load.i<Y> r3, boolean r4) {
        if (this.w == true) goto L5;
        l.d(r2);
        l.d(r3);
        this.s.put(r2, r3);
        int r5 = this.a | 2048;
        this.o = true;
        int r6 = r5 | 65536;
        this.a = r6;
        this.z = false;
        if (r4 == false) goto L10;
        this.a = r6 | 131072;
        this.n = true;
    L10:
        return (T) g0();
    L5:
        return (T) f().o0(r2, r3, r4);
    }

    @Nullable
    public final Drawable p() {
        return this.f;
    }

    @NonNull
    @CheckResult
    public T p0(@NonNull com.bumptech.glide.load.i<Bitmap>... r3) {
        if (r3.length <= 1) goto L7;
        return (T) m0(new com.bumptech.glide.load.d(r3), true);
    L7:
        if (r3.length != 1) goto L11;
        return (T) l0(r3[0]);
    L11:
        return (T) g0();
    }

    @Nullable
    public final Drawable q() {
        return this.p;
    }

    @NonNull
    @CheckResult
    public T q0(boolean r2) {
        if (this.w == true) goto L5;
        this.A = r2;
        this.a |= 1048576;
        return (T) g0();
    L5:
        return (T) f().q0(r2);
    }

    public final int r() {
        return this.q;
    }

    public final boolean s() {
        return this.y;
    }

    @NonNull
    public final com.bumptech.glide.load.f t() {
        return this.r;
    }

    public final int u() {
        return this.k;
    }

    public final int v() {
        return this.l;
    }

    @Nullable
    public final Drawable w() {
        return this.h;
    }

    public final int x() {
        return this.i;
    }

    @NonNull
    public final Priority y() {
        return this.d;
    }

    @NonNull
    public final Class<?> z() {
        return this.t;
    }
}
