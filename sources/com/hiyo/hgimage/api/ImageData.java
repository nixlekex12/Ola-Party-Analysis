package com.hiyo.hgimage.api;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.util.m;
import com.hiyo.hgimage.HgImageLoader;
import com.hiyo.hgimage.glide.RuntimeContextKt;
import com.hiyo.hgimage.glide.j;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Deprecated;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.n;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public abstract class ImageData<T> {

    @NotNull
    public static final b M = null;

    @NotNull
    private static final AtomicInteger N = null;
    private boolean A;
    private boolean B;
    private int C;
    private boolean D;
    private int E;
    private boolean F;

    @Nullable
    private BitmapFactory.Options G;
    private boolean H;
    private boolean I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private int f845J;

    @Nullable
    private ImgTransformFormat K;

    @NotNull
    private ArrayList<com.hiyo.hgimage.oss.a> L;

    @NotNull
    private final Context a;

    @Nullable
    private g<T> b;

    @Nullable
    private Object c;

    @Nullable
    private String d;

    @Nullable
    private Drawable e;

    @Nullable
    private Drawable f;
    private int g;
    private int h;
    private boolean i;
    private boolean j;
    private int k;
    private int l;
    private boolean m;
    private boolean n;

    @NotNull
    private ImageLoadPriority o;
    private boolean p;

    @NotNull
    private List<com.bumptech.glide.load.resource.bitmap.e> q;

    @Nullable
    private com.bumptech.glide.load.resource.bitmap.e[] r;

    @NotNull
    private DecodeFormat s;

    @Nullable
    private Object t;

    @Nullable
    private Object u;
    private int v;
    private int w;

    @NotNull
    private ZoomMode x;

    @Nullable
    private ImageView y;
    private float z;

    public static abstract class Builder<T> {

        @NotNull
        private final ImageData<T> a;

        @JvmOverloads
        public Builder(@NotNull ImageData<T> r2, @Nullable Object r3) {
            Intrinsics.checkNotNullParameter(r2, "imageData");
            this.a = r2;
            r2.Y(r3);
        }

        @NotNull
        public final Builder<T> A(@NotNull com.bumptech.glide.load.resource.bitmap.e... r2) {
            Intrinsics.checkNotNullParameter(r2, "bitmapTransformations");
            this.a.i0(r2);
            return this;
        }

        @NotNull
        public final Builder<T> B(int r2, int r3) {
            if (com.hiyo.hgimage.e.a.d(r2, r3) == false) goto L5;
            this.a.l0(r2);
            this.a.k0(r3);
        L15:
            return this;
        L5:
            com.hiyo.hgimage.a r4 = com.hiyo.hgimage.b.a();
            boolean r5 = true;
            if (r4 != null) goto L8;
        L10:
            r5 = false;
        L11:
            if (r5 == false) goto L15;
            j r6 = RuntimeContextKt.e();
            if (r6 == null) goto L15;
            r6.info("ImageData", "setThumbnailSize: w and h must be > 0");
            goto L15
        L8:
            if (r4.a() != true) goto L10;
            goto L10
        }

        @NotNull
        public final Builder<T> C(@NotNull com.bumptech.glide.load.resource.bitmap.e... r2) {
            Intrinsics.checkNotNullParameter(r2, "bitmapTransformations");
            r.B(this.a.p(), r2);
            this.a.i0(r2);
            return this;
        }

        @NotNull
        public final Builder<T> D(int r2, int r3) {
            this.a.o0(r2);
            this.a.V(r3);
            return this;
        }

        @NotNull
        public final Builder<T> E(boolean r2) {
            this.a.f0(r2);
            return this;
        }

        @NotNull
        public final Builder<T> F(boolean r2) {
            this.a.g0(r2);
            return this;
        }

        @Nullable
        public final Object G(@NotNull kotlin.coroutines.c<? super Result<? extends T>> r5) {
            if ((r5 instanceof ImageData$Builder$suspendLoadImage$1) == false) goto L7;
            ImageData$Builder$suspendLoadImage$1 r0 = (ImageData$Builder$suspendLoadImage$1) r5;
            int r1 = r0.label;
            if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
            r0.label = r1 - Integer.MIN_VALUE;
        L8:
            Object r6 = r0.result;
            Object r2 = kotlin.coroutines.intrinsics.a.d();
            int r3 = r0.label;
            if (r3 == 0) goto L14;
            if (r3 != 1) goto L13;
            n.b(r6);
            return ((Result) r6).m835unboximpl();
        L13:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L14:
            n.b(r6);
            ImageData<T> r7 = f();
            r0.label = 1;
            Object r8 = r7.q0(r0);
            if (r8 != r2) goto L18;
            return r2;
        L18:
            return r8;
        L7:
            r0 = new ImageData$Builder$suspendLoadImage$1(this, r5);
            goto L8
        }

        @NotNull
        public final Builder<T> H(@Nullable Object r2) {
            this.a.j0(r2);
            this.a.a0(r2);
            return this;
        }

        @NotNull
        public final Builder<T> I(boolean r2) {
            this.a.m0(r2);
            return this;
        }

        @NotNull
        public final Builder<T> J(boolean r2) {
            this.a.n0(r2);
            return this;
        }

        @NotNull
        public final a a() {
            return new a(this.a);
        }

        @NotNull
        public final c b() {
            return new c(this.a);
        }

        @NotNull
        public final d c() {
            return new d(this.a);
        }

        @NotNull
        public final Builder<T> d(boolean r2) {
            this.a.N(r2);
            return this;
        }

        @NotNull
        public final c e() {
            this.a.Z(true);
            return b();
        }

        @NotNull
        public final ImageData<T> f() {
            return this.a;
        }

        @NotNull
        public final Builder<T> g(boolean r2) {
            this.a.R(r2);
            return this;
        }

        @NotNull
        public final Builder<T> h(int r2) {
            this.a.T(r2);
            return this;
        }

        @NotNull
        public final Builder<T> i(@Nullable Drawable r2) {
            this.a.S(r2);
            return this;
        }

        @NotNull
        public final Builder<T> j(@NotNull ImgTransformFormat r2) {
            Intrinsics.checkNotNullParameter(r2, "format");
            this.a.U(r2);
            return this;
        }

        @NotNull
        public final ImageData<T> k() {
            return this.a;
        }

        @NotNull
        public final Builder<T> l(@Nullable String r2) {
            this.a.Y(r2);
            return this;
        }

        public final void m() {
            f().K();
        }

        public final void n(@Nullable ImageView r2) {
            f().L(r2);
        }

        @Nullable
        public final T o() {
            return f().p0();
        }

        @NotNull
        public final Builder<T> p(int r2) {
            this.a.d0(r2);
            return this;
        }

        @NotNull
        public final Builder<T> q(@Nullable Drawable r2) {
            this.a.c0(r2);
            return this;
        }

        @NotNull
        public final com.hiyo.hgimage.preload.b<T> r() {
            return f().M();
        }

        @NotNull
        public final Builder<T> s(boolean r2) {
            if (r2 == false) goto L4;
            this.a.p().add(new com.hiyo.hgimage.glide.transform.b());
        L4:
            return this;
        }

        @Deprecated
        @NotNull
        public final Builder<T> t(boolean r2) {
            this.a.P(r2);
            return this;
        }

        @NotNull
        public final Builder<T> u(@NotNull DecodeFormat r2) {
            Intrinsics.checkNotNullParameter(r2, "decodeFormat");
            this.a.Q(r2);
            return this;
        }

        @NotNull
        public Builder<T> v(@Nullable g<T> r2) {
            this.a.X(r2);
            return this;
        }

        @NotNull
        public final Builder<T> w(boolean r2) {
            this.a.b0(r2);
            return this;
        }

        @NotNull
        public final Builder<T> x(int r3) {
            this.a.p().add(new com.hiyo.hgimage.glide.transform.c(r3));
            return this;
        }

        @NotNull
        public final Builder<T> y(int r2, int r3) {
            if (com.hiyo.hgimage.e.a.d(r2, r3) == false) goto L5;
            this.a.o0(r2);
            this.a.V(r3);
        L15:
            return this;
        L5:
            com.hiyo.hgimage.a r4 = com.hiyo.hgimage.b.a();
            boolean r5 = true;
            if (r4 != null) goto L8;
        L10:
            r5 = false;
        L11:
            if (r5 == false) goto L15;
            j r6 = RuntimeContextKt.e();
            if (r6 == null) goto L15;
            r6.info("ImageData", "setSize w and h must be > 0");
            goto L15
        L8:
            if (r4.a() != true) goto L10;
            goto L10
        }

        @NotNull
        public final Builder<T> z(@Nullable ImageView r2) {
            this.a.h0(r2);
            return this;
        }
    }

    public static final class a extends Builder<Bitmap> {
        public a(@NotNull ImageData<?> r2) {
            Intrinsics.checkNotNullParameter(r2, "imageData");
            super(new com.hiyo.hgimage.api.a(r2), r2.s());
            k().b0(false);
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }

        public final int a() {
            return ImageData.a().getAndIncrement();
        }
    }

    public static final class c extends Builder<Drawable> {
        public c(@NotNull Context r2, @Nullable Object r3) {
            Intrinsics.checkNotNullParameter(r2, "context");
            super(new com.hiyo.hgimage.api.b(r2), r3);
        }

        public c(@NotNull ImageData<?> r2) {
            Intrinsics.checkNotNullParameter(r2, "imageData");
            super(new com.hiyo.hgimage.api.b(r2), r2.s());
        }
    }

    public static final class d extends Builder<File> {
        public d(@NotNull ImageData<?> r2) {
            Intrinsics.checkNotNullParameter(r2, "imageData");
            super(new com.hiyo.hgimage.api.c(r2), r2.s());
            k().b0(false);
        }
    }

    public static final class e implements g<File> {
        final /* synthetic */ ImageData<T> a;
        final /* synthetic */ g<Drawable> b;

        e(ImageData<T> r1, g<Drawable> r2) {
            this.a = r1;
            this.b = r2;
        }

        public static /* synthetic */ void a(File r0, ImageData r1, g r2, boolean r3, DataSource r4) {
            d(r0, r1, r2, r3, r4);
        }

        public static /* synthetic */ void b(ImageData r0, Drawable r1, g r2, boolean r3, DataSource r4) {
            e(r0, r1, r2, r3, r4);
        }

        private static final void d(File r9, final ImageData r10, final g r11, final boolean r12, final DataSource r13) {
            Intrinsics.checkNotNullParameter(r10, "this$0");
            if (r9 != null) goto L5;
            return;
        L5:
            if (r10.e() == null) goto L7;
            Drawable r14 = m.i(r10.f(), r9, r10.e());
        L8:
            final Drawable r2 = r14;
            com.hiyo.hgimage.glide.m.a.a(RuntimeContextKt.d(), 0, new f(r10, r2, r11, r12, r13), 1, null);
            return;
        L7:
            r14 = m.h(r10.f(), r9);
            goto L8
        }

        private static final void e(ImageData r1, Drawable r2, g r3, boolean r4, DataSource r5) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            ImageView r6 = r1.B();
            if (r6 == null) goto L14;
            r6.setImageDrawable(r2);
        L14:
            Result.a r7 = Result.Companion;     // Catch: Throwable -> L11
            if (r3 == null) goto L8;
            r3.onResourceReady(r2, r4, r5);     // Catch: Throwable -> L11
            Unit r8 = Unit.a;     // Catch: Throwable -> L11
        L9:
            Result.m826constructorimpl(r8);     // Catch: Throwable -> L11
            return;
        L8:
            r8 = null;
        L11:
            th = move-exception;
            Result.a r9 = Result.Companion;
            Result.m826constructorimpl(n.a(th));
        }

        public void c(@Nullable final File r9, final boolean r10, @Nullable final DataSource r11) {
            com.hiyo.hgimage.glide.m r0 = RuntimeContextKt.d();
            final ImageData<T> r3 = this.a;
            final g<Drawable> r4 = this.b;
            com.hiyo.hgimage.glide.m.a.b(r0, 0, new com.hiyo.hgimage.api.e(r9, r3, r4, r10, r11), 1, null);
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@NotNull Exception r2) {
            Intrinsics.checkNotNullParameter(r2, "e");
            g<Drawable> r0 = this.b;
            if (r0 == null) goto L6;
            r0.onLoadFailed(r2);
            return;
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(File r1, boolean r2, DataSource r3) {
            c(r1, r2, r3);
        }
    }

    static {
        M = new b(null);
        N = new AtomicInteger(1);
    }

    public ImageData(@NotNull Context r4) {
        Intrinsics.checkNotNullParameter(r4, "context");
        this.g = -1;
        this.h = -1;
        this.i = true;
        this.k = -1;
        this.l = -1;
        this.o = ImageLoadPriority.NORMAL;
        this.q = new ArrayList();
        this.s = DecodeFormat.PREFER_RGB_565;
        this.v = -1;
        this.w = -1;
        this.x = ZoomMode.NONE;
        this.z = -1.0f;
        this.B = true;
        this.E = 300;
        this.H = true;
        this.L = new ArrayList();
        this.a = r4;
        this.f845J = M.a();
    }

    public ImageData(@NotNull ImageData<?> r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        this.g = -1;
        this.h = -1;
        this.i = true;
        this.k = -1;
        this.l = -1;
        this.o = ImageLoadPriority.NORMAL;
        this.q = new ArrayList();
        this.s = DecodeFormat.PREFER_RGB_565;
        this.v = -1;
        this.w = -1;
        this.x = ZoomMode.NONE;
        this.z = -1.0f;
        this.B = true;
        this.E = 300;
        this.H = true;
        this.L = new ArrayList();
        this.a = r4.a;
        this.d = r4.d;
        this.e = r4.e;
        this.f = r4.f;
        this.g = r4.g;
        this.h = r4.h;
        this.i = r4.i;
        this.j = r4.j;
        this.k = r4.k;
        this.l = r4.l;
        this.m = r4.m;
        this.n = r4.n;
        this.q = r4.q;
        this.r = r4.r;
        this.s = r4.s;
        this.t = r4.t;
        this.u = r4.u;
        this.v = r4.v;
        this.w = r4.w;
        this.x = r4.x;
        this.y = r4.y;
        this.z = r4.z;
        this.A = r4.A;
        this.D = r4.D;
        this.B = r4.B;
        this.C = r4.C;
        this.f845J = r4.f845J;
        this.c = r4.c;
        this.K = r4.K;
        this.I = r4.I;
        this.F = r4.F;
        this.H = r4.H;
        this.G = r4.G;
        this.o = r4.o;
        this.L = r4.L;
        this.p = r4.p;
    }

    public static final /* synthetic */ AtomicInteger a() {
        return N;
    }

    private final void b() {
        this.H = false;
        this.K = ImgTransformFormat.ORIGIN;
        g<T> r0 = this.b;
        if (r0 == null) goto L5;
        Intrinsics.f(r0, "null cannot be cast to non-null type com.hiyo.hgimage.api.ImageLoadListener<android.graphics.drawable.Drawable>");
    L6:
        e r1 = new e(this, r0);
        if ((this instanceof com.hiyo.hgimage.api.c) == false) goto L9;
        com.hiyo.hgimage.api.c r2 = (com.hiyo.hgimage.api.c) this;
    L10:
        r2.X(r1);
        HgImageLoader.k(r2);
        return;
    L9:
        r2 = new com.hiyo.hgimage.api.c(this);
        goto L10
    L5:
        r0 = null;
        goto L6
    }

    public final boolean A() {
        return this.m;
    }

    @Nullable
    public final ImageView B() {
        return this.y;
    }

    @Nullable
    public final com.bumptech.glide.load.resource.bitmap.e[] C() {
        return this.r;
    }

    @Nullable
    public final Object D() {
        return this.u;
    }

    public final boolean E() {
        return this.I;
    }

    public final boolean F() {
        return this.j;
    }

    public final int G() {
        return this.k;
    }

    @NotNull
    public final ZoomMode H() {
        return this.x;
    }

    public final boolean I() {
        return this.F;
    }

    public final boolean J() {
        return this.i;
    }

    public final void K() {
        if (this.F == false) goto L5;
        b();
        return;
    L5:
        HgImageLoader.k(this);
    }

    public final void L(@Nullable ImageView r1) {
        this.y = r1;
        K();
    }

    @NotNull
    public final com.hiyo.hgimage.preload.b<T> M() {
        return HgImageLoader.n(this);
    }

    public final void N(boolean r1) {
        this.A = r1;
    }

    public final void O(@Nullable String r1) {
        this.d = r1;
    }

    public final void P(boolean r1) {
        this.D = r1;
    }

    public final void Q(@NotNull DecodeFormat r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.s = r2;
    }

    public final void R(boolean r1) {
        this.B = r1;
    }

    public final void S(@Nullable Drawable r1) {
        this.f = r1;
    }

    public final void T(int r1) {
        this.h = r1;
    }

    public final void U(@Nullable ImgTransformFormat r1) {
        this.K = r1;
    }

    public final void V(int r1) {
        this.l = r1;
    }

    public final void W(@NotNull List<com.bumptech.glide.load.resource.bitmap.e> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.q = r2;
    }

    public final void X(@Nullable g<T> r1) {
        this.b = r1;
    }

    public final void Y(@Nullable Object r1) {
        this.c = r1;
    }

    public final void Z(boolean r1) {
        this.F = r1;
    }

    public final void a0(@Nullable Object r1) {
        this.t = r1;
    }

    public final void b0(boolean r1) {
        this.i = r1;
    }

    public final boolean c() {
        return this.A;
    }

    public final void c0(@Nullable Drawable r1) {
        this.e = r1;
    }

    @Nullable
    public final String d() {
        return this.d;
    }

    public final void d0(int r1) {
        this.g = r1;
    }

    @Nullable
    public final BitmapFactory.Options e() {
        return this.G;
    }

    public final void e0(int r1) {
        this.C = r1;
    }

    @NotNull
    public final Context f() {
        return this.a;
    }

    public final void f0(boolean r1) {
        this.n = r1;
    }

    public final boolean g() {
        return this.D;
    }

    public final void g0(boolean r1) {
        this.m = r1;
    }

    public final int h() {
        return this.E;
    }

    public final void h0(@Nullable ImageView r1) {
        this.y = r1;
    }

    @NotNull
    public final DecodeFormat i() {
        return this.s;
    }

    public final void i0(@Nullable com.bumptech.glide.load.resource.bitmap.e[] r1) {
        this.r = r1;
    }

    public final boolean j() {
        return this.p;
    }

    public final void j0(@Nullable Object r1) {
        this.u = r1;
    }

    public final boolean k() {
        return this.H;
    }

    public final void k0(int r1) {
        this.w = r1;
    }

    @Nullable
    public final Drawable l() {
        return this.f;
    }

    public final void l0(int r1) {
        this.v = r1;
    }

    public final int m() {
        return this.h;
    }

    public final void m0(boolean r1) {
        this.I = r1;
    }

    @Nullable
    public final ImgTransformFormat n() {
        return this.K;
    }

    public final void n0(boolean r1) {
        this.j = r1;
    }

    public final int o() {
        return this.l;
    }

    public final void o0(int r1) {
        this.k = r1;
    }

    @NotNull
    public final List<com.bumptech.glide.load.resource.bitmap.e> p() {
        return this.q;
    }

    @Nullable
    public final T p0() {
        if (this.F == false) goto L18;
        if ((this instanceof com.hiyo.hgimage.api.c) == false) goto L7;
        com.hiyo.hgimage.api.c r0 = (com.hiyo.hgimage.api.c) this;
    L8:
        File r1 = (File) HgImageLoader.l(r0);
        if (r1 == null) goto L19;
        BitmapFactory.Options r2 = this.G;
        if (r2 == null) goto L13;
        Drawable r3 = m.i(this.a, r1, r2);
    L14:
        if (r3 != null) goto L20;
        return null;
    L20:
        return (T) r3;
    L13:
        r3 = m.h(this.a, r1);
        goto L14
    L19:
        return null;
    L7:
        r0 = new com.hiyo.hgimage.api.c(this);
        goto L8
    L18:
        return (T) HgImageLoader.l(this);
    }

    public final int q() {
        return this.f845J;
    }

    @Nullable
    public final Object q0(@NotNull kotlin.coroutines.c<? super Result<? extends T>> r5) {
        if ((r5 instanceof ImageData$suspendLoadImage$1) == false) goto L7;
        ImageData$suspendLoadImage$1 r0 = (ImageData$suspendLoadImage$1) r5;
        int r1 = r0.label;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.label = r1 - Integer.MIN_VALUE;
    L8:
        Object r6 = r0.result;
        Object r2 = kotlin.coroutines.intrinsics.a.d();
        int r3 = r0.label;
        if (r3 == 0) goto L14;
        if (r3 != 1) goto L13;
        n.b(r6);
        return ((Result) r6).m835unboximpl();
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        n.b(r6);
        HgImageLoader r7 = HgImageLoader.a;
        r0.label = 1;
        Object r8 = r7.p(this, r0);
        if (r8 != r2) goto L18;
        return r2;
    L18:
        return r8;
    L7:
        r0 = new ImageData$suspendLoadImage$1(this, r5);
        goto L8
    }

    @Nullable
    public final g<T> r() {
        return this.b;
    }

    @Nullable
    public final Object s() {
        return this.c;
    }

    @NotNull
    public final ImageLoadPriority t() {
        return this.o;
    }

    @Nullable
    public final Drawable u() {
        return this.e;
    }

    public final int v() {
        return this.g;
    }

    @NotNull
    public final ArrayList<com.hiyo.hgimage.oss.a> w() {
        return this.L;
    }

    public final int x() {
        return this.C;
    }

    public final float y() {
        return this.z;
    }

    public final boolean z() {
        return this.n;
    }
}
