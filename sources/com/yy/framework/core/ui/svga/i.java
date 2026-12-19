package com.yy.framework.core.ui.svga;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.SVGAParser;
import com.opensource.svgaplayer.z;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import java.io.File;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public class i {
    private static e a;

    class a implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ String a;
        final /* synthetic */ SVGAImageView b;
        final /* synthetic */ com.yy.framework.core.ui.svga.a c;

        a(String r1, SVGAImageView r2, com.yy.framework.core.ui.svga.a r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r3) {
            if (i.c(this.a, this.b) == false) goto L8;
            com.yy.framework.core.ui.svga.a r0 = this.c;
            if (r0 == null) goto L9;
            r0.onFailed(r3);
            return;
        L9:
            return;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(z r3) {
            if (i.c(this.a, this.b) == false) goto L8;
            com.yy.framework.core.ui.svga.a r0 = this.c;
            if (r0 == null) goto L9;
            r0.onFinished(r3);
            return;
        L9:
            return;
        }
    }

    class b implements SVGAParser.b {
        final /* synthetic */ com.yy.framework.core.ui.svga.a a;

        b(com.yy.framework.core.ui.svga.a r1) {
            this.a = r1;
        }

        @Override // com.opensource.svgaplayer.SVGAParser.b
        public void a(@Nullable Throwable r1, @NotNull String r2) {
        }

        @Override // com.opensource.svgaplayer.SVGAParser.b
        public void b(@NotNull z r2) {
            i.e(this.a, r2);
        }

        @Override // com.opensource.svgaplayer.SVGAParser.b
        public void onError() {
            i.d(this.a, new Exception("parse svga failed"));
        }
    }

    class c implements SVGAParser.b {
        final /* synthetic */ com.yy.framework.core.ui.svga.a a;

        c(com.yy.framework.core.ui.svga.a r1) {
            this.a = r1;
        }

        @Override // com.opensource.svgaplayer.SVGAParser.b
        public void a(@Nullable Throwable r1, @NotNull String r2) {
        }

        @Override // com.opensource.svgaplayer.SVGAParser.b
        public void b(@NotNull z r2) {
            i.e(this.a, r2);
        }

        @Override // com.opensource.svgaplayer.SVGAParser.b
        public void onError() {
            i.d(this.a, new Exception("parse svga failed"));
        }
    }

    class d implements SVGAParser.b {
        final /* synthetic */ com.yy.framework.core.ui.svga.a a;

        d(com.yy.framework.core.ui.svga.a r1) {
            this.a = r1;
        }

        @Override // com.opensource.svgaplayer.SVGAParser.b
        public void a(@Nullable Throwable r1, @NotNull String r2) {
        }

        @Override // com.opensource.svgaplayer.SVGAParser.b
        public void b(@NotNull z r2) {
            i.e(this.a, r2);
        }

        @Override // com.opensource.svgaplayer.SVGAParser.b
        public void onError() {
            i.d(this.a, new Exception("parse svga failed"));
        }
    }

    public interface e {
    }

    public static /* synthetic */ void a(com.yy.framework.core.ui.svga.a r0, z r1) {
        j(r0, r1);
    }

    public static /* synthetic */ void b(com.yy.framework.core.ui.svga.a r0, Exception r1) {
        i(r0, r1);
    }

    static /* bridge */ /* synthetic */ boolean c(String r0, SVGAImageView r1) {
        return h(r0, r1);
    }

    static /* bridge */ /* synthetic */ void d(com.yy.framework.core.ui.svga.a r0, Exception r1) {
        r(r0, r1);
    }

    static /* bridge */ /* synthetic */ void e(com.yy.framework.core.ui.svga.a r0, z r1) {
        s(r0, r1);
    }

    @Nullable
    public static File f(String r1) {
        return SvgaLoaderInner.a.l(r1);
    }

    public static void g(SVGAImageView r10, String r11, com.yy.framework.core.ui.svga.a r12) {
        r10.setTag(R.id.hg_fix_async_img_url, r11);
        r10.setTag(R.id.hg_fix_async_img_url_enable, Boolean.TRUE);
        o(r10, r11, false, 0, 0, null, null, new a(r11, r10, r12));
    }

    private static boolean h(String r5, SVGAImageView r6) {
        if (Boolean.TRUE.equals(r6.getTag(R.id.hg_fix_async_img_url_enable)) == false) goto L15;
        Object r7 = r6.getTag(R.id.hg_fix_async_img_url);
        if (r5 != null) goto L8;
        if (r7 != null) goto L8;
    L11:
        boolean r2 = true;
    L13:
        m.l("SvgaLoader", "setSvgaDrawable isValid %s, url %s, tagUrl %s", new Object[]{Boolean.valueOf(r2), r5, r7});
        return r2;
    L8:
        if ((r7 instanceof String) == true) goto L10;
    L12:
        r2 = false;
        goto L13
    L10:
        if (p1.k(r5, (String) r7) == false) goto L12;
    L15:
        return true;
    }

    private static /* synthetic */ void i(com.yy.framework.core.ui.svga.a r0, Exception r1) {
        r0.onFailed(r1);
    }

    private static /* synthetic */ void j(com.yy.framework.core.ui.svga.a r0, z r1) {
        r0.onFinished(r1);
    }

    public static void k(SVGAImageView r8, String r9) {
        o(r8, r9, false, 0, 0, null, null, null);
    }

    public static void l(SVGAImageView r8, String r9, com.yy.framework.core.ui.svga.a r10) {
        o(r8, r9, false, 0, 0, null, null, r10);
    }

    public static void m(SVGAImageView r8, String r9, boolean r10) {
        o(r8, r9, r10, 0, 0, null, null, null);
    }

    public static void n(SVGAImageView r8, String r9, boolean r10, int r11, int r12) {
        o(r8, r9, r10, r11, r12, null, null, null);
    }

    public static void o(SVGAImageView r3, String r4, boolean r5, int r6, int r7, Drawable r8, Drawable r9, com.yy.framework.core.ui.svga.a r10) {
        m.l("SvgaLoader", "loadSvga url=%s", new Object[]{r4});
        x(r4, r3.getContext()).a(r7).b(r9).f(r6).g(r8).h(r5).e(f.b.a(r3)).i(new b(r10)).c(r3);
    }

    public static void p(SVGAImageView r1, String r2, com.yy.framework.core.ui.svga.a r3) {
        x(r2, r1.getContext()).k(true).e(f.b.a(r1)).i(new c(r3)).c(r1);
    }

    public static void q(Context r0, String r1, com.yy.framework.core.ui.svga.a r2) {
        m.o();
        f.a(r1, r0).j(true).i(new d(r2)).d();
    }

    private static void r(final com.yy.framework.core.ui.svga.a r1, final Exception r2) {
        if (r1 != null) goto L5;
        return;
    L5:
        if (u.O() == false) goto L7;
        r1.onFailed(r2);
        return;
    L7:
        u.W(new g(r1, r2));
    }

    private static void s(final com.yy.framework.core.ui.svga.a r1, final z r2) {
        if (r1 != null) goto L5;
        return;
    L5:
        if (u.O() == false) goto L7;
        r1.onFinished(r2);
        return;
    L7:
        u.W(new h(r1, r2));
    }

    public static void t(com.yy.framework.core.ui.svga.e r1) {
        SvgaLoaderInner.a.y(r1);
    }

    public static void u(k r1) {
        SvgaLoaderInner.a.z(r1);
    }

    public static void v(SvgaLoaderConfig r1) {
        SvgaLoaderInner.a.r(r1);
    }

    public static void w(e r0) {
        a = r0;
    }

    public static f.a x(String r0, Context r1) {
        return f.a(r0, r1);
    }
}
