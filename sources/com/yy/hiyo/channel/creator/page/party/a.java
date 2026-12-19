package com.yy.hiyo.channel.creator.page.party;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.hiyo.hgimage.api.ImageData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.kd;
import com.yy.appbase.unifyconfig.config.na;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.o;
import com.yy.base.imageloader.view.WebPImageView;
import com.yy.base.logger.m;
import com.yy.base.utils.a1;
import com.yy.base.utils.d1;
import com.yy.base.utils.e0;
import com.yy.base.utils.i;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.hiyo.channel.base.bean.ThemeItemBean;
import com.yy.hiyo.channel.base.bean.r0;
import com.yy.hiyo.channel.base.widget.ThemeCropSvgaImageView;
import com.yy.hiyo.dyres.api.DyResLoader;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    private final View a;

    @NotNull
    private final View b;

    @NotNull
    private final ImageView c;

    @Nullable
    private final r0 d;

    @NotNull
    private final String e;
    private final int f;
    private float g;
    private boolean h;
    private boolean i;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.creator.page.party.a$a, reason: collision with other inner class name */
    public static final class C1382a implements com.yy.hiyo.dyres.api.b {
        final /* synthetic */ a a;
        final /* synthetic */ com.yy.hiyo.channel.base.bean.theme.a b;
        final /* synthetic */ YYSvgaImageView c;

        C1382a(a r1, com.yy.hiyo.channel.base.bean.theme.a r2, YYSvgaImageView r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.hiyo.dyres.api.b
        public void a(@NotNull String r5) {
            Intrinsics.checkNotNullParameter(r5, "filePath");
            if (a.c(this.a, r5) == true) goto L5;
            m.l(a.b(this.a), "非图片格式，使用默认图", new Object[0]);
            a r6 = this.a;
            a.d(r6, this.c, a.a(r6));
            return;
        L5:
            if (this.b.a() <= 0) goto L7;
            int r0 = this.b.a();
        L8:
            g.s0(this.c, r5).w(true).y(o.i(), o.h()).t(true).p(r0).h(this.b.a()).m();
            return;
        L7:
            r0 = -1;
            goto L8
        }

        @Override // com.yy.hiyo.dyres.api.b
        public void onFailed(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
        }
    }

    public a(@NotNull View r2, @NotNull View r3, @NotNull ImageView r4, @Nullable r0 r5) {
        Intrinsics.checkNotNullParameter(r2, "fixedView");
        Intrinsics.checkNotNullParameter(r3, "gradientView");
        Intrinsics.checkNotNullParameter(r4, "bgImageView");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = "PartyCreateBackgroundHandler";
        this.f = R.drawable.voice_room_bg;
    }

    public static final /* synthetic */ int a(a r0) {
        return r0.f;
    }

    public static final /* synthetic */ String b(a r0) {
        return r0.e;
    }

    public static final /* synthetic */ boolean c(a r0, String r1) {
        return r0.l(r1);
    }

    public static final /* synthetic */ void d(a r0, ImageView r1, int r2) {
        r0.m(r1, r2);
    }

    private final ImageView e(boolean r2, boolean r3) {
        ImageView r4 = this.c;
        if ((r4 instanceof ThemeCropSvgaImageView) == false) goto L5;
        ((ThemeCropSvgaImageView) r4).setCropBottom(r2);
    L5:
        if (r2 == false) goto L7;
        ImageView r5 = this.c;
        int r6 = R.drawable.bg_voice_room_default;
    L8:
        m(r5, r6);
        return this.c;
    L7:
        r5 = this.c;
        r6 = this.f;
        goto L8
    }

    private final String f(String r4) {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.ROOM_THEME_CONFIG);
        if (r0 != null) goto L5;
        return null;
    L5:
        if ((r0 instanceof na) == true) goto L7;
        return null;
    L7:
        return ((na) r0).a(r4);
    }

    private final com.yy.hiyo.channel.base.bean.theme.b g(ThemeItemBean r11) {
        int r0 = x0.b(R.color.transparent);
        boolean r2 = false;
        GradientDrawable r3 = null;
        if (r11 != null) goto L5;
        com.yy.base.featurelog.d.b("FTVoiceRoomTheme", "setTheme, change bg, but theme null", new Object[0]);
        String r5 = "";
        int r8 = r0;
        GradientDrawable r9 = null;
        boolean r6 = false;
    L16:
        return new com.yy.hiyo.channel.base.bean.theme.b(r5, r6, false, r8, r9);
    L5:
        com.yy.base.featurelog.d.b("FTVoiceRoomTheme", "setTheme themeId:%s, url:%s", new Object[]{Integer.valueOf(r11.getThemeId()), r11.getUrl()});
        if (this.h == true) goto L8;
    L14:
        String r12 = r11.getUrl();
        Intrinsics.checkNotNullExpressionValue(r12, "theme.url");
        r5 = r12;
        r8 = r0;
        r6 = r2;
        r9 = r3;
        goto L16
    L8:
        if (TextUtils.isEmpty(r11.getSvgaUrl()) == false) goto L14;
        if (TextUtils.isEmpty(r11.getUrl()) == true) goto L14;
        if (TextUtils.isEmpty(r11.getTitleColor()) == true) goto L14;
        String r1 = r11.getTitleColor();
        Intrinsics.checkNotNullExpressionValue(r1, "theme.titleColor");
        GradientDrawable r4 = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{i.e(r11.getTitleColor()), i.e(n(r1))});
        r0 = i.e(r11.getTitleColor());
        r3 = r4;
        r2 = true;
        goto L14
    }

    private final String h(String r4) {
        return r4 + x1.v(a1.f().m(), a1.f().e(), false);
    }

    private final void j(YYSvgaImageView r6, com.yy.hiyo.channel.base.bean.theme.a r7) {
        long r0 = System.currentTimeMillis();
        m(r6, r7.a());     // Catch: OutOfMemoryError -> L5
    L7:
        if (r7.c() == null) goto L12;
        DyResLoader r1 = DyResLoader.a;
        com.yy.hiyo.dyres.inner.d r2 = r7.c();
        Intrinsics.checkNotNullExpressionValue(r2, "theme.remoteBgDrawableRes");
        r1.c(r2, new C1382a(this, r7, r6));
        return;
    L12:
        return;
    L5:
        r6.setBackgroundColor(i.e("#026e5c"));
        StatisContent r3 = new StatisContent();
        r3.h("act", "hagoperf");
        r3.f("ifield", (int) (System.currentTimeMillis() - r0));
        r3.f("ifieldtwo", 1);
        r3.h("perftype", "oomexc");
        com.yy.yylite.commonbase.hiido.i.M(r3);
        goto L7
    }

    private final void k(YYSvgaImageView r3, String r4) {
        if (l(r4) == false) goto L5;
        g.s0(r3, h(r4)).w(true).y(o.i(), o.h()).p(this.f).h(this.f).t(true).m();
        return;
    L5:
        m.l(this.e, "非图片格式，使用默认图", new Object[0]);
        m(r3, this.f);
    }

    private final boolean l(String r2) {
        if (o.o(r2) == false) goto L5;
    L10:
        return true;
    L5:
        if (o.q(r2) == true) goto L10;
        if (o.l(r2) == true) goto L10;
        return false;
    }

    private final void m(ImageView r4, int r5) {
        g.s0(r4, null).w(true).y(o.i(), o.h()).p(r5).t(true).m();
    }

    private final String n(String r7) {
        if (r7.length() >= 4) goto L5;
        return r7;
    L5:
        int r0 = r7.length();
        if (r0 != 4) goto L8;
        StringBuilder r1 = new StringBuilder();
        String r3 = r7.substring(0, 1);
        Intrinsics.checkNotNullExpressionValue(r3, "this as java.lang.String…ing(startIndex, endIndex)");
        r1.append(r3);
        r1.append('0');
        String r8 = r7.substring(1, 4);
    L15:
        Intrinsics.checkNotNullExpressionValue(r8, "this as java.lang.String…ing(startIndex, endIndex)");
        r1.append(r8);
        return r1.toString();
    L8:
        if (r0 != 5) goto L10;
        r1 = new StringBuilder();
        String r4 = r7.substring(0, 1);
        Intrinsics.checkNotNullExpressionValue(r4, "this as java.lang.String…ing(startIndex, endIndex)");
        r1.append(r4);
        r1.append('0');
        r8 = r7.substring(2, 5);
        goto L15
    L10:
        if (r0 != 7) goto L12;
        r1 = new StringBuilder();
        String r5 = r7.substring(0, 1);
        Intrinsics.checkNotNullExpressionValue(r5, "this as java.lang.String…ing(startIndex, endIndex)");
        r1.append(r5);
        r1.append("00");
        r8 = r7.substring(1, 7);
        goto L15
    L12:
        if (r0 == 9) goto L14;
        return r7;
    L14:
        r1 = new StringBuilder();
        String r6 = r7.substring(0, 1);
        Intrinsics.checkNotNullExpressionValue(r6, "this as java.lang.String…ing(startIndex, endIndex)");
        r1.append(r6);
        r1.append("00");
        r8 = r7.substring(3, 9);
        goto L15
    }

    private final void q(Drawable r2, Drawable r3) {
        this.a.setBackgroundDrawable(r2);
        if (r3 != null) goto L5;
        this.b.setBackgroundDrawable(r2);
        return;
    L5:
        this.b.setBackgroundDrawable(r3);
    }

    static /* synthetic */ void r(a r0, Drawable r1, Drawable r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        r0.q(r1, r2);
    }

    private final void s(ImageView r1, String r2, boolean r3, boolean r4, boolean r5) {
        if (r.e(r2) == false) goto L5;
    L4:
        m(r1, this.f);
        return;
    L5:
        Intrinsics.e(r2);
        String r6 = h(r2);
        if (l(r6) == true) goto L8;
        m.l(this.e, "非图片格式，使用默认图", new Object[0]);
        goto L4
    L8:
        if (r3 == true) goto L10;
    L12:
        ImageData.Builder<Drawable> r7 = g.s0(r1, r6).w(true).y(o.i(), o.h());
    L13:
        r7.t(true).m();
        return;
    L10:
        if (this.i == true) goto L12;
        r7 = g.s0(r1, r6).w(false);
        goto L13
    }

    public final void i() {
        kd.a r0 = kd.b;
        boolean r2 = true;
        if (r0.a() == false) goto L5;
    L8:
        boolean r1 = true;
    L9:
        this.h = r1;
        if (r0.b() == false) goto L12;
    L15:
        this.i = r2;
        this.g = e(this.h, false).getRotationY();
        if (this.d != null) goto L18;
        o(new com.yy.hiyo.channel.base.bean.theme.a(this.f));
    L18:
        r0 r3 = this.d;
        if (r3 == null) goto L54;
        int r4 = r3.b();
        if (r4 != 21) goto L23;
        m.l(this.e, "2d房间Cp 写死bg = R.drawable.bg_cp_plugin", new Object[0]);
        com.yy.hiyo.channel.base.bean.theme.a r5 = new com.yy.hiyo.channel.base.bean.theme.a(R.drawable.bg_cp_plugin);
    L34:
        o(r5);
        return;
    L23:
        if (r4 != 22) goto L25;
        m.l(this.e, "庆祝房 写死bg = R.drawable.bg_festival_plugin", new Object[0]);
        r5 = new com.yy.hiyo.channel.base.bean.theme.a(R.drawable.bg_festival_plugin);
        goto L34
    L25:
        if (r4 != 102) goto L27;
        String r6 = f(r3.a());
        m.l(this.e, "菠菜游戏 bg = " + f(r3.a()), new Object[0]);
        if (p1.E(r6) == false) goto L51;
        r5 = new com.yy.hiyo.channel.base.bean.theme.a(this.f);
        goto L34
    L51:
        r5 = new com.yy.hiyo.channel.base.bean.theme.a(r6);
        goto L34
    L27:
        if (r4 != 300) goto L29;
        String r7 = f(r3.a());
        m.l(this.e, "2d房间300助力游戏 bg = " + r7, new Object[0]);
        if (p1.E(r7) == false) goto L47;
        r5 = new com.yy.hiyo.channel.base.bean.theme.a(this.f);
        goto L34
    L47:
        com.yy.hiyo.channel.base.bean.theme.a r8 = new com.yy.hiyo.channel.base.bean.theme.a(r7);
    L39:
        r5 = r8;
        goto L34
    L29:
        if (r4 == 400) goto L40;
        switch(r4) {
            case 11: goto L35;
            case 12: goto L33;
            case 13: goto L32;
            default: goto L31;
        };
    L31:
        ThemeItemBean r9 = (ThemeItemBean) com.yy.base.utils.json.a.j(d1.o(com.yy.hiyo.channel.creator.m.a.a(r3.a(), Integer.valueOf(r3.b()))), ThemeItemBean.class);
        p(r9);
        m.l(this.e, "其他2d房间bg统统可以设置，取设置的值 = " + r9, new Object[0]);
        return;
    L32:
        m.l(this.e, "2d房间13约会 写死bg = R.drawable.bg_pick_me", new Object[0]);
        r5 = new com.yy.hiyo.channel.base.bean.theme.a(R.drawable.bg_pick_me);
        goto L34
    L33:
        m.l(this.e, "2d房间12唱歌 写死bg = R.drawable.bg_mic_up", new Object[0]);
        r5 = new com.yy.hiyo.channel.base.bean.theme.a(R.drawable.bg_mic_up);
        goto L34
    L35:
        String r10 = f(r3.a());
        m.l(this.e, "2d房间11ktv bg = " + r10, new Object[0]);
        if (p1.E(r10) == false) goto L38;
        r5 = new com.yy.hiyo.channel.base.bean.theme.a(R.drawable.bg_ktv_plugin);
        goto L34
    L38:
        r8 = new com.yy.hiyo.channel.base.bean.theme.a(r10);
        goto L39
    L40:
        String r11 = f(r3.a());
        m.l(this.e, "2d房间400开黑游戏 bg = " + f(r3.a()), new Object[0]);
        if (p1.E(r11) == false) goto L43;
        r5 = new com.yy.hiyo.channel.base.bean.theme.a(this.f);
        goto L34
    L43:
        r5 = new com.yy.hiyo.channel.base.bean.theme.a(r11);
        goto L34
    L54:
        return;
    L12:
        if (com.yy.base.utils.g.e() == true) goto L15;
        r2 = false;
        goto L15
    L5:
        if (com.yy.base.utils.g.e() == true) goto L8;
        r1 = false;
        goto L9
    }

    public final void o(@Nullable com.yy.hiyo.channel.base.bean.theme.a r9) {
        if (r9 != null) goto L4;
        return;
    L4:
        boolean r0 = false;
        com.yy.base.featurelog.d.b("FTVoiceRoomTheme", "setTempTheme", new Object[0]);
        ImageView r3 = e(false, o.r(r9.b()));
        if (r9.e() == true) goto L7;
    L13:
        r3.setScaleType(ImageView.ScaleType.FIT_XY);
        r(this, new ColorDrawable(x0.b(R.color.transparent)), null, 2, null);
        if ((r3 instanceof YYSvgaImageView) == false) goto L20;
        YYSvgaImageView r4 = (YYSvgaImageView) r3;
        if (p1.E(r9.b()) == true) goto L18;
        String r10 = r9.b();
        Intrinsics.checkNotNullExpressionValue(r10, "theme.getBgUrl()");
        k(r4, r10);
        return;
    L18:
        j(r4, r9);
        return;
    L20:
        if ((r3 instanceof WebPImageView) == false) goto L25;
        s(r3, r9.b(), false, true, true);
        return;
    L25:
        return;
    L7:
        if (e0.i() == false) goto L13;
        if (this.g != 180.0f) goto L11;
        r0 = true;
    L11:
        if (r0 == true) goto L13;
        r3.setRotationY(180.0f);
        goto L13
    }

    public final void p(@Nullable ThemeItemBean r9) {
        com.yy.hiyo.channel.base.bean.theme.b r10 = g(r9);
        ImageView r3 = e(r10.d(), r10.e());
        float r0 = r3.getRotationY();
        float r1 = this.g;
        if (r0 != r1) goto L5;
        boolean r2 = true;
    L6:
        if (r2 == true) goto L8;
        r3.setRotationY(r1);
    L8:
        s(r3, r10.c(), r10.d(), r10.e(), false);
        q(new ColorDrawable(r10.a()), r10.b());
        return;
    L5:
        r2 = false;
        goto L6
    }
}
