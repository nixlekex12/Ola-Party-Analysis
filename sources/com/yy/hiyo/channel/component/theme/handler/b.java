package com.yy.hiyo.channel.component.theme.handler;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.hiyo.hgimage.api.ImageData;
import com.hiyo.hgimage.webpanim.webpanim.decoder.k;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.z;
import com.yy.appbase.unifyconfig.config.kd;
import com.yy.base.env.l;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.o;
import com.yy.base.imageloader.view.WebPImageView;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.utils.a1;
import com.yy.base.utils.e0;
import com.yy.base.utils.i;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.hiyo.channel.base.bean.ThemeItemBean;
import com.yy.hiyo.channel.base.widget.FestivalCropBgView;
import com.yy.hiyo.channel.base.widget.FestivalCropWebPView;
import com.yy.hiyo.channel.base.widget.ThemeCropSvgaImageView;
import com.yy.hiyo.channel.base.widget.f;
import com.yy.hiyo.channel.component.theme.view.ThemeCropWebPImageView;
import com.yy.hiyo.dyres.api.DyResLoader;
import net.ihago.channel.srv.mgr.SourceType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public class b {

    @DrawableRes
    private static final int k = 2131239274;
    private final FrameLayout a;
    private String b;
    private ThemeItemBean c;
    private com.yy.hiyo.channel.base.bean.theme.a d;
    private boolean e;
    private boolean f;
    private final float g;

    @ColorInt
    private int h;
    private boolean i;
    private boolean j;

    class a implements com.yy.hiyo.channel.component.theme.view.a {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.theme.view.a
        public void a() {
        }

        @Override // com.yy.hiyo.channel.component.theme.view.a
        public void b() {
            b.a(this.a);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.component.theme.handler.b$b, reason: collision with other inner class name */
    class C1371b implements f {
        final /* synthetic */ b a;

        C1371b(b r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.widget.f
        public void a() {
        }

        @Override // com.yy.hiyo.channel.base.widget.f
        public void b() {
            b.a(this.a);
        }
    }

    class c implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ YYSvgaImageView a;
        final /* synthetic */ boolean b;
        final /* synthetic */ String c;
        final /* synthetic */ b d;

        c(b r1, YYSvgaImageView r2, boolean r3, String r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r3) {
            com.yy.base.featurelog.d.b("FTVoiceRoomTheme", "setTheme, loadSvgaResource error:" + this.c, new Object[0]);
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(z r5) {
            if (this.a != null) goto L6;
            com.yy.base.featurelog.d.a("FTVoiceRoomTheme", "setTheme, loadSvgaResource null", new Object[0]);
            return;
        L6:
            boolean r6 = b.b(this.d);
            if (r6 == false) goto L13;
            if (this.b == true) goto L13;
            b r7 = this.d;
            r7.D(b.c(r7));
            com.yy.base.featurelog.d.a("FTVoiceRoomTheme", "setTheme, is not FromTempTheme", new Object[0]);
            return;
        L13:
            if (l.I() == false) goto L16;
            this.a.A();
            this.a.I();
            this.a.G(0, false);
        L18:
            StringBuilder r2 = new StringBuilder();
            r2.append("setTheme, loadSvgaResource:");
            if (this.b != r6) goto L21;
            boolean r8 = true;
        L22:
            r2.append(r8);
            com.yy.base.featurelog.d.b("FTVoiceRoomTheme", r2.toString(), new Object[0]);
            return;
        L21:
            r8 = false;
            goto L22
        L16:
            if (ViewCompat.a0(this.a) == false) goto L18;
            this.a.A();
            goto L18
        }
    }

    class d implements com.yy.hiyo.dyres.api.b {
        final /* synthetic */ com.yy.hiyo.channel.base.bean.theme.a a;
        final /* synthetic */ YYSvgaImageView b;
        final /* synthetic */ b c;

        d(b r1, com.yy.hiyo.channel.base.bean.theme.a r2, YYSvgaImageView r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.dyres.api.b
        public void a(@NotNull String r7) {
            if (b.d(this.c, r7) == true) goto L5;
            b.e(this.c, this.b, r7, this.a.a(), null, true);
            return;
        L5:
            if (this.a.a() <= 0) goto L7;
            int r0 = this.a.a();
        L8:
            g.s0(this.b, r7).w(true).y(o.i(), o.h()).p(r0).h(this.a.a()).m();
            return;
        L7:
            r0 = -1;
            goto L8
        }

        @Override // com.yy.hiyo.dyres.api.b
        public void onFailed(@NotNull String r1) {
        }
    }

    static {
    }

    public b(FrameLayout r5) {
        this.h = x0.b(R.color.transparent);
        this.i = false;
        this.j = false;
        this.d = null;
        this.a = r5;
        kd.a r1 = kd.b;
        boolean r3 = true;
        if (r1.a() == false) goto L5;
    L8:
        boolean r2 = true;
    L9:
        this.e = r2;
        if (r1.b() == false) goto L12;
    L15:
        boolean r4 = true;
    L16:
        this.f = r4;
        this.j = r1.c();
        if (r5.getTag(R.id.tag_use_festival_bg_view) == Boolean.TRUE) goto L20;
        r3 = false;
    L20:
        this.i = r3;
        this.g = n(this.e, false).getRotationY();
        return;
    L12:
        if (com.yy.base.utils.g.e() == true) goto L15;
        r4 = false;
        goto L16
    L5:
        if (com.yy.base.utils.g.e() == true) goto L8;
        r2 = false;
        goto L9
    }

    private void F(ThemeItemBean r8, com.yy.hiyo.channel.base.bean.theme.b r9) {
        this.d = null;
        this.c = r8;
        ImageView r2 = n(r9.d(), r9.e());
        g(r2, false);
        float r10 = r2.getRotationY();
        float r0 = this.g;
        if (r10 == r0) goto L5;
        r2.setRotationY(r0);
    L5:
        I(r2, r9.c(), r9.d(), r9.e(), false);
        H(r9.a(), r9.b());
    }

    private void G(View r3) {
        if ((r3 instanceof ThemeCropSvgaImageView) == false) goto L7;
        SVGAImageView r4 = (ThemeCropSvgaImageView) r3;
    L5:
        r4.I();
        r4.setImageDrawable(null);
        return;
    L7:
        if ((r3 instanceof FestivalCropBgView) == false) goto L10;
        r4 = (FestivalCropBgView) r3;
        goto L5
    }

    private void H(int r2, Drawable r3) {
        if (this.h != r2) goto L5;
        return;
    L5:
        this.h = r2;
        this.a.setBackgroundColor(r2);
        if (this.j == false) goto L12;
        ColorDrawable r0 = new ColorDrawable(r2);
        p().setBackgroundDrawable(r0);
        View r4 = q();
        if (r3 != null) goto L10;
        r4.setBackgroundDrawable(r0);
        return;
    L10:
        r4.setBackgroundDrawable(r3);
        return;
    }

    private void I(ImageView r7, String r8, boolean r9, boolean r10, boolean r11) {
        if (r.k(this.b, r8) == true) goto L46;
        if (r7 != null) goto L7;
        return;
    L7:
        if (r.e(r8) == false) goto L9;
        x(r7, k);
    L44:
        this.b = r8;
        return;
    L9:
        String r2 = r(r8);
        Drawable r4 = r7.getDrawable();
        if (r4 == null) goto L31;
        if ((r4 instanceof k) == true) goto L31;
        if (u(r2) == true) goto L24;
        if (r10 == true) goto L24;
        if ((r7 instanceof YYSvgaImageView) == false) goto L44;
        YYSvgaImageView r12 = (YYSvgaImageView) r7;
        if (r11 == true) goto L22;
        int r3 = k;
    L23:
        YYSvgaImageView r1 = r12;
    L37:
        y(r1, r2, r3, r4, r11);
        goto L44
    L22:
        r3 = 0;
    L24:
        if (r9 == true) goto L26;
    L28:
        ImageData.Builder<Drawable> r13 = g.s0(r7, r2).w(true).y(o.i(), o.h());
    L29:
        ImageData.Builder<Drawable> r14 = r13.q(r4).i(r4);
    L43:
        r14.m();
        goto L44
    L26:
        if (this.f == true) goto L28;
        r13 = g.s0(r7, r2).w(false);
    L31:
        if (u(r2) == true) goto L38;
        if (r10 == true) goto L38;
        if ((r7 instanceof YYSvgaImageView) == false) goto L44;
        r1 = (YYSvgaImageView) r7;
        r3 = k;
        r4 = null;
    L38:
        if (r9 == true) goto L40;
    L42:
        r14 = g.s0(r7, r2).w(true).y(o.i(), o.h());
        goto L43
    L40:
        if (this.f == true) goto L42;
        r14 = g.s0(r7, r2).w(false);
        goto L43
    }

    static /* synthetic */ void a(b r0) {
        r0.f();
    }

    static /* synthetic */ boolean b(b r0) {
        return r0.v();
    }

    static /* synthetic */ com.yy.hiyo.channel.base.bean.theme.a c(b r0) {
        return r0.d;
    }

    static /* synthetic */ boolean d(b r0, String r1) {
        return r0.u(r1);
    }

    static /* synthetic */ void e(b r0, YYSvgaImageView r1, String r2, int r3, Drawable r4, boolean r5) {
        r0.y(r1, r2, r3, r4, r5);
    }

    private void f() {
        if (v() == true) goto L18;
        ThemeItemBean r0 = this.c;
        if (r0 == null) goto L18;
        com.yy.hiyo.channel.base.bean.theme.b r1 = o(r0, false);
        if (r1.e() == false) goto L18;
        if (TextUtils.isEmpty(r1.c()) == true) goto L18;
        if (p1.k(this.b, r1.c()) == false) goto L18;
        YYImageView r5 = (YYImageView) this.a.findViewById(R.id.channelBgWebpView);
        if (r5 == null) goto L18;
        if (r5.isAttachToWindow() == false) goto L18;
        this.b = null;
        I(r5, r1.c(), r1.d(), r1.e(), false);
    L18:
        if (this.d == null) goto L27;
        YYImageView r3 = (YYImageView) this.a.findViewById(R.id.channelBgWebpView);
        if (r3 != null) goto L22;
        return;
    L22:
        if (r3.isAttachToWindow() == true) goto L24;
        return;
    L24:
        if ((r3 instanceof WebPImageView) == false) goto L30;
        this.b = null;
        I(r3, this.d.b(), false, true, true);
        return;
    L30:
        return;
    }

    private ThemeCropSvgaImageView h(boolean r3) {
        ThemeCropSvgaImageView r0 = new ThemeCropSvgaImageView(this.a.getContext());
        r0.setId(R.id.channelBgImgView);
        r0.setCropBottom(r3);
        r0.setName("VoiceRoomSvga_BG");
        return r0;
    }

    private ThemeCropWebPImageView i(boolean r3) {
        ThemeCropWebPImageView r0 = new ThemeCropWebPImageView(this.a.getContext());
        r0.setId(R.id.channelBgWebpView);
        r0.setCropBottom(r3);
        r0.setOnWindowVisibleListener(new a(this));
        return r0;
    }

    private FestivalCropBgView j() {
        FestivalCropBgView r0 = new FestivalCropBgView(this.a.getContext());
        r0.setId(R.id.channelBgImgView);
        r0.setName("VoiceRoomSvga_BG");
        return r0;
    }

    private FestivalCropWebPView k() {
        FestivalCropWebPView r0 = new FestivalCropWebPView(this.a.getContext());
        r0.setId(R.id.channelBgWebpView);
        r0.setOnWindowVisibleListener(new C1371b(this));
        return r0;
    }

    private View l(ViewGroup r4) {
        FrameLayout.LayoutParams r1 = new FrameLayout.LayoutParams(-1, w0.f() / 4);
        View r0 = new View(this.a.getContext());
        r0.setId(R.id.channelBgFixedView);
        r4.addView(r0, r1);
        return r0;
    }

    private View m(ViewGroup r4) {
        int r0 = w0.f() / 4;
        FrameLayout.LayoutParams r1 = new FrameLayout.LayoutParams(-1, r0);
        r1.topMargin = r0;
        View r2 = new View(this.a.getContext());
        r2.setId(R.id.channelBgGradientView);
        r4.addView(r2, r1);
        return r2;
    }

    private ImageView n(boolean r3, boolean r4) {
        FrameLayout r0 = this.a;
        if (r4 == false) goto L7;
        ImageView r1 = (ImageView) r0.findViewById(R.id.channelBgWebpView);
        if ((r1 instanceof ThemeCropWebPImageView) == false) goto L10;
        ((ThemeCropWebPImageView) r1).setCropBottom(r3);
    L10:
        if (r1 != null) goto L26;
        FrameLayout.LayoutParams r2 = new FrameLayout.LayoutParams(-1, -1);
        if (r4 == false) goto L18;
        if (this.i == false) goto L16;
        ImageView r5 = k();
    L21:
        if (r3 == false) goto L23;
        int r6 = R.drawable.bg_voice_room_default;
    L24:
        x(r5, r6);
        this.a.addView(r5, r2);
        return r5;
    L23:
        r6 = k;
        goto L24
    L16:
        r5 = i(r3);
        goto L21
    L18:
        if (this.i == false) goto L20;
        r5 = j();
        goto L21
    L20:
        r5 = h(r3);
        goto L21
    L26:
        return r1;
    L7:
        r1 = (ImageView) r0.findViewById(R.id.channelBgImgView);
        if ((r1 instanceof ThemeCropSvgaImageView) == false) goto L10;
        ((ThemeCropSvgaImageView) r1).setCropBottom(r3);
        goto L10
    }

    private com.yy.hiyo.channel.base.bean.theme.b o(ThemeItemBean r12, boolean r13) {
        int r0 = x0.b(R.color.transparent);
        GradientDrawable r4 = null;
        if (r12 != null) goto L6;
        com.yy.base.featurelog.d.b("FTVoiceRoomTheme", "setTheme, change bg, but theme null", new Object[0]);
        String r6 = "";
        int r9 = r0;
        GradientDrawable r10 = null;
        boolean r7 = false;
    L5:
        boolean r8 = false;
    L29:
        return new com.yy.hiyo.channel.base.bean.theme.b(r6, r7, r8, r9, r10);
    L6:
        com.yy.base.featurelog.d.b("FTVoiceRoomTheme", "setTheme themeId:%s, url:%s", new Object[]{Integer.valueOf(r12.getThemeId()), r12.getUrl()});
        if (this.e == true) goto L9;
    L17:
        boolean r1 = false;
    L18:
        if (r13 == false) goto L22;
    L19:
        String r14 = r12.getUrl();
    L20:
        r6 = r14;
        r9 = r0;
        r7 = r1;
        r10 = r4;
        goto L5
    L22:
        if (w(r12) == false) goto L25;
        r6 = r12.getWebpAnimUrl();
        r9 = r0;
        r7 = r1;
        r10 = r4;
        r8 = true;
        goto L29
    L25:
        if (TextUtils.isEmpty(r12.getSvgaUrl()) == true) goto L19;
        r14 = r12.getSvgaUrl();
        goto L20
    L9:
        if (v() == true) goto L17;
        if (TextUtils.isEmpty(r12.getSvgaUrl()) == false) goto L17;
        if (TextUtils.isEmpty(r12.getUrl()) == true) goto L17;
        if (TextUtils.isEmpty(r12.getTitleColor()) == true) goto L17;
        r0 = i.e(r12.getTitleColor());
        r4 = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{i.e(r12.getTitleColor()), i.e(com.yy.appbase.extensions.a.c(r12.getTitleColor()))});
        r1 = true;
        goto L18
    }

    private View p() {
        View r0 = this.a.findViewById(R.id.channelBgFixedView);
        if (r0 == null) goto L5;
        return r0;
    L5:
        return l(this.a);
    }

    private View q() {
        View r0 = this.a.findViewById(R.id.channelBgGradientView);
        if (r0 == null) goto L5;
        return r0;
    L5:
        return m(this.a);
    }

    private String r(String r4) {
        if (r4.endsWith(".svga") == false) goto L6;
        return r4;
    L6:
        return r4 + x1.v(a1.f().m(), a1.f().e(), false);
    }

    private void s(YYSvgaImageView r6, com.yy.hiyo.channel.base.bean.theme.a r7) {
        long r0 = System.currentTimeMillis();
    L8:
        r6.setBackgroundColor(i.e("#026e5c"));
        StatisContent r2 = new StatisContent();
        r2.h("act", "hagoperf");
        r2.f("ifield", (int) (System.currentTimeMillis() - r0));
        r2.f("ifieldtwo", 1);
        r2.h("perftype", "oomexc");
        com.yy.yylite.commonbase.hiido.i.M(r2);
    L10:
        if (r7.c() == null) goto L16;
        DyResLoader.a.c(r7.c(), new d(this, r7, r6));
        return;
    L16:
        return;
    L4:
        if (r7.d() == false) goto L6;
        r6.setBackgroundResource(r7.a());     // Catch: OutOfMemoryError -> L8
    L13:
        goto L10
    L6:
        r6.setBackgroundToNull();     // Catch: OutOfMemoryError -> L8
        x(r6, r7.a());     // Catch: OutOfMemoryError -> L8
        goto L13
    }

    private void t(YYSvgaImageView r7, String r8) {
        if (u(r8) == false) goto L5;
        ImageData.Builder<Drawable> r9 = g.s0(r7, r(r8)).w(true).y(o.i(), o.h());
        int r10 = k;
        r9.p(r10).h(r10).m();
        return;
    L5:
        y(r7, r(r8), k, null, true);
    }

    private boolean u(String r2) {
        if (o.o(r2) == false) goto L5;
    L10:
        return true;
    L5:
        if (o.q(r2) == true) goto L10;
        if (o.l(r2) == true) goto L10;
        return false;
    }

    private boolean v() {
        if (this.d == null) goto L5;
        return true;
    L5:
        return false;
    }

    private boolean w(ThemeItemBean r3) {
        if (r3.getDynamicType() == SourceType.DynamicTypeMp4.getValue()) goto L5;
    L11:
        return false;
    L5:
        if (com.yy.base.g.a() == 3) goto L11;
        if (TextUtils.isEmpty(r3.getWebpAnimUrl()) == true) goto L11;
        if (o.r(r3.getWebpAnimUrl()) == false) goto L11;
        return true;
    }

    private void x(ImageView r3, int r4) {
        g.s0(r3, null).w(true).y(o.i(), o.h()).p(r4).m();
    }

    private void y(YYSvgaImageView r9, String r10, int r11, Drawable r12, boolean r13) {
        com.yy.framework.core.ui.svga.i.o(r9, r10, false, r11, r11, r12, r12, new c(this, r9, r13, r10));
    }

    public void A(boolean r1) {
    }

    public void B() {
    }

    public void C(ThemeItemBean r2) {
        F(r2, o(r2, true));
    }

    public void D(@Nullable com.yy.hiyo.channel.base.bean.theme.a r9) {
        if (r9 != null) goto L4;
        return;
    L4:
        com.yy.base.featurelog.d.b("FTVoiceRoomTheme", "setTempTheme", new Object[0]);
        ImageView r3 = n(false, o.r(r9.b()));
        g(r3, false);
        if (r9.e() == true) goto L7;
    L11:
        this.b = null;
        this.d = r9;
        r3.setScaleType(ImageView.ScaleType.FIT_XY);
        H(x0.b(R.color.transparent), null);
        if ((r3 instanceof YYSvgaImageView) == false) goto L18;
        YYSvgaImageView r4 = (YYSvgaImageView) r3;
        if (p1.E(r9.b()) == true) goto L16;
        t(r4, r9.b());
        return;
    L16:
        s(r4, r9);
        return;
    L18:
        if ((r3 instanceof WebPImageView) == false) goto L23;
        I(r3, r9.b(), false, true, true);
        return;
    L23:
        return;
    L7:
        if (e0.i() == false) goto L11;
        if (this.g == 180.0f) goto L11;
        r3.setRotationY(180.0f);
        goto L11
    }

    public void E(ThemeItemBean r2) {
        F(r2, o(r2, false));
    }

    public void g(Object r4, boolean r5) {
        View r0 = this.a.findViewById(R.id.channelBgImgView);
        if (r0 == null) goto L6;
        if (r4 == r0) goto L6;
        G(r0);
        this.a.removeView(r0);
    L6:
        View r1 = this.a.findViewById(R.id.channelBgWebpView);
        if (r1 == null) goto L16;
        if (r4 == r1) goto L16;
        if ((r1 instanceof ThemeCropWebPImageView) == false) goto L13;
        ((ThemeCropWebPImageView) r1).setOnWindowVisibleListener(null);
    L15:
        this.a.removeView(r1);
        goto L16
    L13:
        if ((r1 instanceof FestivalCropWebPView) == false) goto L15;
        ((FestivalCropWebPView) r1).setOnWindowVisibleListener(null);
    L16:
        View r6 = this.a.findViewById(R.id.channelBgFixedView);
        View r2 = this.a.findViewById(R.id.channelBgGradientView);
        if (r6 == null) goto L19;
        this.a.removeView(r6);
    L19:
        if (r2 == null) goto L21;
        this.a.removeView(r2);
    L21:
        if (r5 == false) goto L24;
        this.b = null;
        this.h = x0.b(R.color.transparent);
        return;
    }

    public void z() {
        G(this.a.findViewById(R.id.channelBgImgView));
    }
}
