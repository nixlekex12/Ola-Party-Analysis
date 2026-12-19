package com.yy.framework.core.ui.svga;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import com.hiyo.grace.d0;
import com.hiyo.grace.s1;
import com.hiyo.hgimage.HgImageLoader;
import com.hiyo.hgimage.api.ImageData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.opensource.svgaplayer.NoAudioSVGAParser;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.SVGAParser;
import com.opensource.svgaplayer.z;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.base.utils.w1;
import java.io.File;
import java.lang.ref.WeakReference;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.n;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class SvgaLoaderInner {

    @NotNull
    public static final SvgaLoaderInner a = null;

    @NotNull
    private static SvgaLoaderConfig b;

    @NotNull
    private static final kotlin.j c = null;

    @Nullable
    private static e d;

    @Nullable
    private static k e;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ f a;
        final /* synthetic */ String b;
        final /* synthetic */ SvgaLoaderInner c;

        public a(f r1, String r2, SvgaLoaderInner r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        /* JADX WARN: Type inference failed for: r4v12, types: [T, java.lang.String] */
        @Override // java.lang.Runnable
        public final void run() {
            if (this.a.n == false) goto L5;
            SVGAParser r0 = new NoAudioSVGAParser(com.yy.base.g.b);
        L6:
            SvgaDownloader r1 = new SvgaDownloader();
            SvgaLoaderInner r2 = SvgaLoaderInner.a;
            r1.d(r2.n());
            r0.K(r1);
            f r3 = this.a;
            if (r3.i == false) goto L13;
            int r4 = r3.j;
            if (r4 <= 0) goto L13;
            int r5 = r3.k;
            if (r5 <= 0) goto L13;
            r0.L(r4, r5);
        L13:
            Intrinsics.checkNotNullExpressionValue(this.b, RemoteMessageConst.Notification.URL);
            r0.N(this.b);
            Intrinsics.checkNotNullExpressionValue(this.b, RemoteMessageConst.Notification.URL);
            int r10 = SvgaLoaderInner.e(r2, this.b);
            Ref$ObjectRef r6 = new Ref$ObjectRef();
            r6.element = "";
            boolean r7 = true;
            if (this.a.l == true) goto L28;
            z r8 = null;
            if (com.opensource.svgaplayer.d.n() == false) goto L21;
            com.opensource.svgaplayer.load.b r9 = com.opensource.svgaplayer.d.i();
            if (r9 == null) goto L23;
            String r11 = this.b;
            f r12 = this.a;
            r8 = r9.h(r11, r12.j, r12.k, true);
        L23:
            if (r8 == null) goto L28;
            SvgaLoaderInner.i(r2, r8, this.a);
            e r13 = r2.n();
            if (r13 == null) goto L44;
            Intrinsics.checkNotNullExpressionValue(this.b, RemoteMessageConst.Notification.URL);
            r13.b(this.b, true, 0, 3, r10, false);
            return;
        L44:
            return;
        L21:
            if (SvgaLoaderInner.f().b() == false) goto L23;
            Intrinsics.checkNotNullExpressionValue(this.b, RemoteMessageConst.Notification.URL);
            ?? r14 = SvgaLoaderInner.b(r2, r0, this.b, this.a.n);
            r6.element = r14;
            r8 = SvgaLoaderInner.c(r2, r14);
        L28:
            if (this.a.p == false) goto L38;
            boolean r15 = SvgaLoaderInner.f().c();
            if (r10 != 1) goto L36;
            if (r15 == true) goto L33;
        L35:
            r15 = false;
            goto L36
        L33:
            if (SvgaLoaderInner.f().a() == false) goto L35;
            r15 = true;
        L36:
            if (r15 == false) goto L38;
        L39:
            if (r7 == false) goto L41;
            com.yy.framework.core.ui.svga.request.b r16 = com.yy.framework.core.ui.svga.request.b.a;
            Intrinsics.checkNotNullExpressionValue(this.b, RemoteMessageConst.Notification.URL);
            com.yy.framework.core.ui.svga.request.d r17 = r16.c(this.b, r0, new SvgaLoaderInner$load$4$task$1(this.a, r6));
        L42:
            r17.m(new b(this.a));
            r17.q(SvgaLoaderInner.f());
            return;
        L41:
            Intrinsics.checkNotNullExpressionValue(this.b, RemoteMessageConst.Notification.URL);
            com.yy.framework.core.ui.svga.request.d r18 = new com.yy.framework.core.ui.svga.request.d(this.b, r0);
            r18.C(this.a.m);
            r18.B(this.c.p());
            r18.z(new c(r6));
            r17 = r18;
        L38:
            r7 = false;
            goto L39
        L5:
            r0 = new SVGAParser(com.yy.base.g.b);
            goto L6
        }
    }

    public static final class b implements com.yy.framework.core.ui.svga.request.d.b {
        final /* synthetic */ f a;

        b(f r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.request.d.b
        public void a(@NotNull z r12, @NotNull String r13, int r14, int r15, long r16, boolean r18) {
            Intrinsics.checkNotNullParameter(r12, "videoEntity");
            Intrinsics.checkNotNullParameter(r13, RemoteMessageConst.Notification.URL);
            SvgaLoaderInner r1 = SvgaLoaderInner.a;
            SvgaLoaderInner.i(r1, r12, this.a);
            e r2 = r1.n();
            if (r2 == null) goto L6;
            r2.b(r13, true, r16, r14, r15, r18);
            return;
        }

        @Override // com.yy.framework.core.ui.svga.request.d.b
        public void b(@NotNull String r11, int r12, int r13, long r14, boolean r16) {
            Intrinsics.checkNotNullParameter(r11, RemoteMessageConst.Notification.URL);
            SvgaLoaderInner r0 = SvgaLoaderInner.a;
            SvgaLoaderInner.h(r0, this.a);
            e r1 = r0.n();
            if (r1 == null) goto L6;
            r1.b(r11, false, r14, r12, r13, r16);
            return;
        }
    }

    public static final class c implements com.yy.framework.core.ui.svga.request.d.b {
        final /* synthetic */ Ref$ObjectRef<String> a;

        c(Ref$ObjectRef<String> r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.request.d.b
        public void a(@NotNull z r1, @NotNull String r2, int r3, int r4, long r5, boolean r7) {
            Intrinsics.checkNotNullParameter(r1, "videoEntity");
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
            if (SvgaLoaderInner.f().b() == true) goto L5;
            return;
        L5:
            if (com.opensource.svgaplayer.d.n() == true) goto L9;
            SvgaLoaderInner.d(SvgaLoaderInner.a).b(this.a.element, r1);
            return;
        }

        @Override // com.yy.framework.core.ui.svga.request.d.b
        public void b(@NotNull String r1, int r2, int r3, long r4, boolean r6) {
            com.yy.framework.core.ui.svga.request.d.b.a.a(this, r1, r2, r3, r4, r6);
        }
    }

    static {
        a = new SvgaLoaderInner();
        SVGAParser.f.c().K(new SvgaDownloader());
        b = new SvgaLoaderConfig(false, false, false, false, false, 0, 0, 0, 255, null);
        c = kotlin.k.b(SvgaLoaderInner$mSvgaLruCache$2.INSTANCE);
    }

    private SvgaLoaderInner() {
    }

    public static /* synthetic */ void a(f r0) {
        v(r0);
    }

    public static final /* synthetic */ String b(SvgaLoaderInner r0, SVGAParser r1, String r2, boolean r3) {
        return r0.j(r1, r2, r3);
    }

    public static final /* synthetic */ z c(SvgaLoaderInner r0, String r1) {
        return r0.m(r1);
    }

    public static final /* synthetic */ com.yy.framework.core.ui.svga.b d(SvgaLoaderInner r0) {
        return r0.o();
    }

    public static final /* synthetic */ int e(SvgaLoaderInner r0, String r1) {
        return r0.q(r1);
    }

    public static final /* synthetic */ SvgaLoaderConfig f() {
        return b;
    }

    public static final /* synthetic */ boolean g(SvgaLoaderInner r0, String r1, SVGAImageView r2) {
        return r0.t(r1, r2);
    }

    public static final /* synthetic */ void h(SvgaLoaderInner r0, f r1) {
        r0.w(r1);
    }

    public static final /* synthetic */ void i(SvgaLoaderInner r0, z r1, f r2) {
        r0.x(r1, r2);
    }

    private final String j(SVGAParser r2, String r3, boolean r4) {
        if (b.e() == false) goto L10;
        if (r2.C() <= 0) goto L10;
        if (r2.B() <= 0) goto L10;
        return r3 + "_w" + r2.C() + 'h' + r2.B() + "_a" + r4;
    L10:
        return r3 + '_' + r4;
    }

    private final z m(String r3) {
        if (b.b() == true) goto L5;
        return null;
    L5:
        z r4 = o().get(r3);
        if (r4 != null) goto L8;
    L11:
        return null;
    L8:
        if (r4.D() == true) goto L11;
        return r4;
    }

    private final com.yy.framework.core.ui.svga.b o() {
        return (com.yy.framework.core.ui.svga.b) c.getValue();
    }

    private final int q(String r5) {
        if (w1.l0(r5) == false) goto L6;
        return 1;
    L6:
        if (kotlin.text.h.P(r5, "http", false, 2, null) == true) goto L8;
    L10:
        return 3;
    L8:
        if (kotlin.text.h.y(r5, ".svga", false, 2, null) == false) goto L10;
        return 2;
    }

    private final boolean s(String r5) {
        if (kotlin.text.h.P(r5, "http", false, 2, null) == true) goto L5;
        return false;
    L5:
        if (kotlin.text.h.y(r5, ".svga", false, 2, null) == true) goto L9;
        return true;
    L9:
        return false;
    }

    private final boolean t(String r2, SVGAImageView r3) {
        Object r4 = r3.getTag(R.id.hg_fix_async_img_url);
        if (r2 != null) goto L6;
        if (r4 != null) goto L6;
    L9:
        return true;
    L6:
        if ((r4 instanceof String) == true) goto L8;
    L10:
        return false;
    L8:
        if (p1.k(r2, (String) r4) == false) goto L10;
        goto L9
    }

    private static final void v(f r1) {
        Intrinsics.checkNotNullParameter(r1, "$params");
        a.u(r1);
    }

    private final void w(final f r2) {
        com.yy.weight.extensions.k.w(this, new SvgaLoaderInner$onLoadError$1(r2));
    }

    private final void x(final z r2, final f r3) {
        com.yy.weight.extensions.k.w(this, new SvgaLoaderInner$onLoadSuccess$1(r3, r2));
    }

    public final void k() {
        o().a();
    }

    @Nullable
    public final File l(@NotNull String r15) {
        Intrinsics.checkNotNullParameter(r15, RemoteMessageConst.Notification.URL);
        long r0 = System.currentTimeMillis();
        d r2 = d.a;
        File r3 = r2.b(r15);
        if (r3 == null) goto L33;
        e r4 = d;
        if (r4 == null) goto L7;
        r4.b(r15, true, System.currentTimeMillis() - r0, 4, 1, false);
    L7:
        return r3;
    L33:
        Result.a r5 = Result.Companion;     // Catch: Throwable -> L25
        s1 r6 = com.yy.base.okhttp.g.o(r15).c();     // Catch: Throwable -> L25
        if (r6 == null) goto L13;
        com.hiyo.grace.common.d r7 = r6.a();     // Catch: Throwable -> L25
        if (r7 == null) goto L13;
        r2.c(r15, d0.a(r7), false);     // Catch: Throwable -> L25
    L13:
        r3 = r2.b(r15);     // Catch: Throwable -> L25
        e r8 = d;     // Catch: Throwable -> L25
        if (r8 != null) goto L16;
        Unit r1 = null;
    L23:
        Object r9 = Result.m826constructorimpl(r1);     // Catch: Throwable -> L25
    L27:
        Throwable r10 = Result.m829exceptionOrNullimpl(r9);
        if (r10 == null) goto L32;
        e r11 = d;
        if (r11 == null) goto L32;
        r11.a(r15, e.a.a(r10));
    L32:
        return r3;
    L16:
        if (r3 != null) goto L18;
    L20:
        boolean r12 = false;
    L21:
        r8.b(r15, r12, System.currentTimeMillis() - r0, 5, 1, false);     // Catch: Throwable -> L25
        r1 = Unit.a;     // Catch: Throwable -> L25
        goto L23
    L18:
        if (r3.exists() != true) goto L20;
        r12 = true;
    L25:
        th = move-exception;
        Result.a r13 = Result.Companion;
        r9 = Result.m826constructorimpl(n.a(th));
        goto L27
    }

    @Nullable
    public final e n() {
        return d;
    }

    @Nullable
    public final k p() {
        return e;
    }

    public final void r(@NotNull SvgaLoaderConfig r2) {
        Intrinsics.checkNotNullParameter(r2, "config");
        b = r2;
        if (r2.b() == true) goto L6;
        o().a();
        return;
    }

    /* JADX WARN: Type inference failed for: r1v17, types: [T, java.lang.String] */
    public final void u(@NotNull final f r11) {
        Intrinsics.checkNotNullParameter(r11, "params");
        if (u.O() == true) goto L6;
        u.W(new j(r11));
        return;
    L6:
        WeakReference<SVGAImageView> r0 = r11.f;
        if (r0 == null) goto L17;
        SVGAImageView r1 = r0.get();
        if (r1 == null) goto L17;
        r1.setTag(R.id.hg_fix_async_img_url, r11.a);
        int r2 = r11.g;
        if (r2 == (-1)) goto L14;
        if (r2 == 0) goto L14;
        r1.setImageResource(r2);
    L14:
        Drawable r3 = r11.c;
        if (r3 == null) goto L17;
        r1.setImageDrawable(r3);
    L17:
        String r4 = r11.a;
        if (TextUtils.isEmpty(r4) == false) goto L27;
        SVGAParser.b r5 = r11.e;
        if (r5 == null) goto L22;
        r5.onError();
    L22:
        SVGAParser.b r6 = r11.e;
        if (r6 == null) goto L25;
        r6.a(new Exception("url is null"), "");
    L25:
        w(r11);
        return;
    L27:
        Intrinsics.checkNotNullExpressionValue(r4, RemoteMessageConst.Notification.URL);
        if (s(r4) == false) goto L39;
        WeakReference<SVGAImageView> r7 = r11.f;
        if (r7 == null) goto L83;
        SVGAImageView r8 = r7.get();
        if (r8 == null) goto L84;
        ImageData.Builder<Drawable> r9 = HgImageLoader.t(r8).l(r4).y(r11.j, r11.k);
        r9.h(r11.h);
        r9.i(r11.d);
        Function1<ImageData.Builder<Drawable>, Unit> r12 = r11.q;
        if (r12 == null) goto L36;
        Intrinsics.checkNotNullExpressionValue(r12, "params.mImageLoaderParams");
        r12.invoke(r9);
    L36:
        r9.m();
        return;
    L84:
        return;
    L83:
        return;
    L39:
        if (u.O() == false) goto L42;
        u.S(new a(r11, r4, this));
        return;
    L42:
        if (r11.n == false) goto L44;
        SVGAParser r10 = new NoAudioSVGAParser(com.yy.base.g.b);
    L45:
        SvgaDownloader r13 = new SvgaDownloader();
        SvgaLoaderInner r14 = a;
        r13.d(r14.n());
        r10.K(r13);
        if (r11.i == false) goto L52;
        int r15 = r11.j;
        if (r15 <= 0) goto L52;
        int r16 = r11.k;
        if (r16 <= 0) goto L52;
        r10.L(r15, r16);
    L52:
        r10.N(r4);
        int r17 = e(r14, r4);
        Ref$ObjectRef r18 = new Ref$ObjectRef();
        r18.element = "";
        boolean r19 = true;
        if (r11.l == true) goto L67;
        z r20 = null;
        if (com.opensource.svgaplayer.d.n() == false) goto L60;
        com.opensource.svgaplayer.load.b r21 = com.opensource.svgaplayer.d.i();
        if (r21 == null) goto L62;
        r20 = r21.h(r4, r11.j, r11.k, true);
    L62:
        if (r20 == null) goto L67;
        i(r14, r20, r11);
        e r22 = r14.n();
        if (r22 == null) goto L86;
        r22.b(r4, true, 0, 3, r17, false);
        return;
    L86:
        return;
    L60:
        if (f().b() == false) goto L62;
        ?? r23 = b(r14, r10, r4, r11.n);
        r18.element = r23;
        r20 = c(r14, r23);
    L67:
        if (r11.p == false) goto L77;
        boolean r24 = f().c();
        if (r17 != 1) goto L75;
        if (r24 == true) goto L72;
    L74:
        r24 = false;
        goto L75
    L72:
        if (f().a() == false) goto L74;
        r24 = true;
    L75:
        if (r24 == false) goto L77;
    L78:
        if (r19 == false) goto L80;
        com.yy.framework.core.ui.svga.request.d r25 = com.yy.framework.core.ui.svga.request.b.a.c(r4, r10, new SvgaLoaderInner$load$4$task$1(r11, r18));
    L81:
        r25.m(new b(r11));
        r25.q(f());
        return;
    L80:
        com.yy.framework.core.ui.svga.request.d r26 = new com.yy.framework.core.ui.svga.request.d(r4, r10);
        r26.C(r11.m);
        r26.B(p());
        r26.z(new c(r18));
        r25 = r26;
    L77:
        r19 = false;
        goto L78
    L44:
        r10 = new SVGAParser(com.yy.base.g.b);
        goto L45
    }

    public final void y(@Nullable e r1) {
        d = r1;
    }

    public final void z(@Nullable k r1) {
        e = r1;
    }
}
