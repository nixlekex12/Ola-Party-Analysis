package com.yy.hiyo.channel.component.setting.theme.ui;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.bumptech.glide.load.DataSource;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.opensource.svgaplayer.z;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.config.kd;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.o;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.a1;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.base.bean.ThemeItemBean;
import com.yy.hiyo.channel.component.theme.IThemeAvatarView;
import com.yy.hiyo.channel.component.theme.ThemeAvatarViewKt;
import com.yy.hiyo.channel.component.theme.handler.VideoThemeHandler;
import com.yy.hiyo.channel.component.theme.view.ThemeCropWebPImageView;
import com.yy.hiyo.channel.databinding.v4;
import com.yy.hiyo.channel.theme.bean.BackgroundGoodsInfo;
import com.yy.hiyo.channel.theme.bean.ThemeModuleData;
import com.yy.weight.RoundFrameLayout;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.mgr.Background;
import net.ihago.channel.srv.mgr.SourceType;
import net.ihago.money.api.privilegemall.ECurrencyType;
import net.ihago.money.api.privilegemall.Price;
import net.ihago.money.api.reward.Reward;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class n extends YYConstraintLayout {

    @NotNull
    private final BackgroundGoodsInfo d;

    @NotNull
    private final com.yy.hiyo.channel.component.setting.theme.callback.a f;

    @NotNull
    private final v4 g;

    @Nullable
    private VideoThemeHandler h;
    private final int i;

    @NotNull
    private final com.yy.base.event.kvo.helper.a j;

    public static final class a extends com.yy.hiyo.video.base.player.g {
        final /* synthetic */ n a;

        a(n r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.video.base.player.g, com.yy.hiyo.video.base.player.a
        public void h(@NotNull com.yy.hiyo.video.base.player.b r2, int r3, int r4, int r5) {
            Intrinsics.checkNotNullParameter(r2, "player");
            super.h(r2, r3, r4, r5);
            YYSvgaImageView r6 = n.B3(this.a).i;
            Intrinsics.checkNotNullExpressionValue(r6, "binding.svgaView");
            com.yy.weight.extensions.k.E(r6);
            ThemeCropWebPImageView r7 = n.B3(this.a).m;
            Intrinsics.checkNotNullExpressionValue(r7, "binding.webpView");
            com.yy.weight.extensions.k.E(r7);
            ThemeCropWebPImageView r8 = n.B3(this.a).h;
            Intrinsics.checkNotNullExpressionValue(r8, "binding.previewView");
            com.yy.weight.extensions.k.E(r8);
        }
    }

    @SourceDebugExtension
    public static final class b implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ n a;

        b(n r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@NotNull Exception r4) {
            Intrinsics.checkNotNullParameter(r4, "e");
            com.yy.base.logger.m.c("ChannelThemeDialog", "load svga fail:", r4, new Object[0]);
            n.C3(this.a);
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@NotNull z r4) {
            Intrinsics.checkNotNullParameter(r4, "entity");
            boolean r5 = false;
            com.yy.base.logger.m.l("ChannelThemeDialog", "start svga!", new Object[0]);
            YYSvgaImageView r0 = n.B3(this.a).g;
            Intrinsics.checkNotNullExpressionValue(r0, "binding.loadingView");
            if (r0.getVisibility() != 0) goto L5;
            r5 = true;
        L5:
            if (r5 == false) goto L8;
            n.B3(this.a).g.A();
            return;
        }
    }

    public static final class c implements com.yy.base.imageloader.g.f {
        final /* synthetic */ n a;

        c(n r1) {
            this.a = r1;
        }

        public void a(@Nullable Drawable r1, boolean r2, @Nullable DataSource r3) {
            n.C3(this.a);
            ThemeCropWebPImageView r4 = n.B3(this.a).h;
            Intrinsics.checkNotNullExpressionValue(r4, "binding.previewView");
            com.yy.weight.extensions.k.E(r4);
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@NotNull Exception r2) {
            Intrinsics.checkNotNullParameter(r2, "e");
            n.C3(this.a);
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Drawable r1, boolean r2, DataSource r3) {
            a(r1, r2, r3);
        }
    }

    public static final class d implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ n a;

        d(n r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable z r2) {
            ThemeCropWebPImageView r3 = n.B3(this.a).h;
            Intrinsics.checkNotNullExpressionValue(r3, "binding.previewView");
            com.yy.weight.extensions.k.E(r3);
            YYSvgaImageView r4 = n.B3(this.a).i;
            Intrinsics.checkNotNullExpressionValue(r4, "binding.svgaView");
            com.yy.weight.extensions.k.Y(r4);
            n.B3(this.a).i.A();
        }
    }

    public n(@NotNull Context r5, @NotNull BackgroundGoodsInfo r6, @NotNull com.yy.hiyo.channel.component.setting.theme.callback.a r7) {
        Intrinsics.checkNotNullParameter(r5, "context");
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        Intrinsics.checkNotNullParameter(r7, "callback");
        super(r5);
        this.d = r6;
        this.f = r7;
        boolean r8 = true;
        v4 r9 = v4.c(LayoutInflater.from(r5), this, true);
        Intrinsics.checkNotNullExpressionValue(r9, "inflate(LayoutInflater.from(context), this, true)");
        this.g = r9;
        this.i = a1.f().m();
        com.yy.base.event.kvo.helper.a r0 = new com.yy.base.event.kvo.helper.a(this);
        this.j = r0;
        YYTextView r1 = r9.j;
        FontUtils.FontType r2 = FontUtils.FontType.ROBOTO_BOLD;
        FontUtils.d(r1, FontUtils.b(r2));
        FontUtils.d(r9.l, FontUtils.b(r2));
        r9.b.setOnClickListener(new j(this));
        r9.b().setOnClickListener(new k(this));
        r9.c.setOnClickListener(new l());
        r9.f.setOnClickListener(new m(this));
        ThemeCropWebPImageView r3 = r9.m;
        if (kd.b.a() == false) goto L5;
    L8:
        r3.setCropBottom(r8);
        r9.h.setCropBottom(false);
        r0.d(((com.yy.hiyo.channel.theme.a) ServiceManagerProxy.getService(com.yy.hiyo.channel.theme.a.class)).getData());
        r0.d(r6);
        setData(r6);
        return;
    L5:
        if (com.yy.base.utils.g.e() == true) goto L8;
        r8 = false;
        goto L8
    }

    public static final /* synthetic */ v4 B3(n r0) {
        return r0.g;
    }

    public static final /* synthetic */ void C3(n r0) {
        r0.hideLoading();
    }

    private final String D3(BackgroundGoodsInfo r3) {
        ThemeItemBean r0 = r3.getDetailsInfo();
        String r1 = null;
        if (r0 == null) goto L5;
        String r2 = r0.getSvgaUrl();
    L6:
        if (r2 != null) goto L8;
    L11:
        boolean r4 = true;
    L12:
        if (r4 == true) goto L14;
        ThemeItemBean r5 = r3.getDetailsInfo();
        if (r5 == null) goto L18;
        r1 = r5.getSvgaUrl();
    L18:
        if (r1 != null) goto L21;
        return "";
    L21:
        return r1;
    L14:
        return r3.getProto();
    L8:
        if (kotlin.text.h.C(r2) == true) goto L11;
        r4 = false;
        goto L12
    L5:
        r2 = null;
        goto L6
    }

    private final void H3() {
        RoundFrameLayout r1 = this.g.c;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.coverView");
        VideoThemeHandler r0 = new VideoThemeHandler(r1);
        r0.G((int) (((double) a1.f().m()) * 0.806d));
        r0.B(17);
        r0.C(new a(this));
        this.h = r0;
    }

    private final boolean J3(String r2) {
        if (o.o(r2) == false) goto L5;
    L10:
        return true;
    L5:
        if (o.q(r2) == true) goto L10;
        if (o.l(r2) == true) goto L10;
        return false;
    }

    private final boolean K3(ThemeItemBean r4) {
        if (r4 != null) goto L6;
        return false;
    L6:
        if (r4.getDynamicType() == SourceType.DynamicTypeMp4.getValue()) goto L8;
        return false;
    L8:
        if (com.yy.base.g.a() == 3) goto L10;
        return false;
    L10:
        if (TextUtils.isEmpty(r4.getVideoUrl()) == true) goto L12;
    L13:
        return true;
    L12:
        if (TextUtils.isEmpty(r4.getNewVideoUrl()) == false) goto L13;
        return false;
    }

    private final boolean L3(ThemeItemBean r4) {
        if (r4 != null) goto L6;
        return false;
    L6:
        if (r4.getDynamicType() == SourceType.DynamicTypeMp4.getValue()) goto L8;
        return false;
    L8:
        if (com.yy.base.g.a() != 3) goto L10;
        return false;
    L10:
        if (TextUtils.isEmpty(r4.getWebpAnimUrl()) == false) goto L12;
        return false;
    L12:
        if (o.r(r4.getWebpAnimUrl()) == false) goto L18;
        return true;
    L18:
        return false;
    }

    private final void M3(RecycleImageView r1, String r2, com.yy.base.imageloader.g.f r3) {
        com.yy.base.imageloader.g.s0(r1, r2).v(r3).m();
    }

    static /* synthetic */ void N3(n r0, RecycleImageView r1, String r2, com.yy.base.imageloader.g.f r3, int r4, Object r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = null;
    L5:
        r0.M3(r1, r2, r3);
    }

    private final void P3(BackgroundGoodsInfo r14) {
        if (K3(r14.getDetailsInfo()) == false) goto L13;
        if (this.h != null) goto L8;
        H3();
    L8:
        if (J3(r14.getProto()) == false) goto L32;
        YYSvgaImageView r0 = this.g.i;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.svgaView");
        com.yy.weight.extensions.k.E(r0);
        ThemeCropWebPImageView r1 = this.g.m;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.webpView");
        com.yy.weight.extensions.k.Y(r1);
        ThemeCropWebPImageView r2 = this.g.h;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.previewView");
        com.yy.weight.extensions.k.Y(r2);
        ThemeCropWebPImageView r4 = this.g.h;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.previewView");
        N3(this, r4, r14.getProto(), null, 4, null);
        showLoading();
        VideoThemeHandler r3 = this.h;
        if (r3 == null) goto L33;
        r3.F(r14.getDetailsInfo());
        return;
    L33:
        return;
    L32:
        return;
    L13:
        if (L3(r14.getDetailsInfo()) == false) goto L24;
        YYSvgaImageView r5 = this.g.i;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.svgaView");
        com.yy.weight.extensions.k.E(r5);
        ThemeCropWebPImageView r6 = this.g.m;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.webpView");
        com.yy.weight.extensions.k.Y(r6);
        if (J3(r14.getProto()) == false) goto L17;
        ThemeCropWebPImageView r7 = this.g.h;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.previewView");
        com.yy.weight.extensions.k.Y(r7);
        ThemeCropWebPImageView r8 = this.g.h;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.previewView");
        N3(this, r8, r14.getProto(), null, 4, null);
        showLoading();
    L17:
        ThemeCropWebPImageView r9 = this.g.m;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.webpView");
        ThemeItemBean r15 = r14.getDetailsInfo();
        if (r15 == null) goto L20;
        String r16 = r15.getWebpAnimUrl();
    L21:
        M3(r9, r16, new c(this));
        VideoThemeHandler r17 = this.h;
        if (r17 == null) goto L35;
        r17.I();
        return;
    L35:
        return;
    L20:
        r16 = null;
        goto L21
    L24:
        ThemeCropWebPImageView r10 = this.g.m;
        Intrinsics.checkNotNullExpressionValue(r10, "binding.webpView");
        com.yy.weight.extensions.k.E(r10);
        YYSvgaImageView r11 = this.g.i;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.svgaView");
        com.yy.weight.extensions.k.E(r11);
        VideoThemeHandler r12 = this.h;
        if (r12 == null) goto L27;
        r12.I();
    L27:
        hideLoading();
        String r13 = D3(r14);
        if (J3(r13) == false) goto L30;
        ThemeCropWebPImageView r18 = this.g.h;
        Intrinsics.checkNotNullExpressionValue(r18, "binding.previewView");
        com.yy.weight.extensions.k.E(r18);
        ThemeCropWebPImageView r19 = this.g.m;
        Intrinsics.checkNotNullExpressionValue(r19, "binding.webpView");
        com.yy.weight.extensions.k.Y(r19);
        ThemeCropWebPImageView r20 = this.g.m;
        Intrinsics.checkNotNullExpressionValue(r20, "binding.webpView");
        N3(this, r20, r13, null, 4, null);
        return;
    L30:
        ThemeCropWebPImageView r21 = this.g.m;
        Intrinsics.checkNotNullExpressionValue(r21, "binding.webpView");
        com.yy.weight.extensions.k.E(r21);
        ThemeCropWebPImageView r22 = this.g.h;
        Intrinsics.checkNotNullExpressionValue(r22, "binding.previewView");
        com.yy.weight.extensions.k.Y(r22);
        ThemeCropWebPImageView r23 = this.g.h;
        Intrinsics.checkNotNullExpressionValue(r23, "binding.previewView");
        N3(this, r23, r14.getProto(), null, 4, null);
        com.yy.framework.core.ui.svga.i.l(this.g.i, r13, new d(this));
    }

    private final void Q3(Background r5) {
        if (ThemeAvatarViewKt.h(r5) == true) goto L5;
        return;
    L5:
        RoundFrameLayout r0 = this.g.c;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.coverView");
        IThemeAvatarView r2 = (IThemeAvatarView) r0.findViewById(R.id.theme_avatar);
        if (r2 != null) goto L8;
        Context r3 = r0.getContext();
        Intrinsics.checkNotNullExpressionValue(r3, "container.context");
        r2 = ThemeAvatarViewKt.c(r3, r5);
    L8:
        r2.setId(R.id.theme_avatar);
        if (Intrinsics.c(r2.getParent(), r0) == false) goto L11;
    L22:
        r2.a(com.yy.hiyo.channel.component.theme.f.a.a, r5, 14.0f);
        return;
    L11:
        if (r2.getParent() != null) goto L13;
    L21:
        r0.addView(r2, -1, -1);
        goto L22
    L13:
        if ((r2.getParent() instanceof ViewGroup) == false) goto L21;
        ViewParent r1 = r2.getParent();     // Catch: Exception -> L16
        Intrinsics.f(r1, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L16
        ((ViewGroup) r1).removeView(r2);     // Catch: Exception -> L16
    L16:
        e = move-exception;
        com.yy.base.logger.m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L21;
        throw e;
    }

    private final void R3(BackgroundGoodsInfo r2) {
        if (((com.yy.hiyo.channel.theme.a) ServiceManagerProxy.getService(com.yy.hiyo.channel.theme.a.class)).getData().getCurThemeId() != r2.getId()) goto L5;
        this.g.l.setText(x0.k(R.string.tips_btn_using));
        this.g.b.setSelected(false);
        return;
    L5:
        this.g.b.setSelected(true);
        this.g.l.setText(x0.k(R.string.tips_btn_use));
    }

    private final void hideLoading() {
        this.g.g.I();
        YYSvgaImageView r0 = this.g.g;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.loadingView");
        com.yy.weight.extensions.k.E(r0);
    }

    @KvoMethodAnnotation(name = "kvp_theme_background_available", sourceClass = BackgroundGoodsInfo.class)
    private final void onAvailableChanged(com.yy.base.event.kvo.b r1) {
        setData(this.d);
    }

    @KvoMethodAnnotation(name = "kvp_current_theme_id", sourceClass = ThemeModuleData.class)
    private final void onCurThemeIdChanged(com.yy.base.event.kvo.b r1) {
        setData(this.d);
    }

    public static /* synthetic */ void r3(n r0, View r1) {
        v3(r0, r1);
    }

    public static /* synthetic */ void s3(n r0, View r1) {
        z3(r0, r1);
    }

    private final void showLoading() {
        YYSvgaImageView r0 = this.g.g;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.loadingView");
        com.yy.weight.extensions.k.Y(r0);
        com.yy.framework.core.ui.svga.i.l(this.g.g, "gift_loading.svga", new b(this));
    }

    public static /* synthetic */ void t3(n r0, View r1) {
        w3(r0, r1);
    }

    public static /* synthetic */ void u3(View r0) {
        y3(r0);
    }

    private static final void v3(n r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.g.b.isSelected() == false) goto L6;
        r1.f.bD(r1.d, "2");
        return;
    }

    private static final void w3(n r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.f.sh(r0.d);
    }

    private static final void y3(View r0) {
    }

    private static final void z3(n r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.f.sh(r0.d);
    }

    public final void O3() {
        this.g.i.I();
        VideoThemeHandler r0 = this.h;
        if (r0 == null) goto L5;
        r0.I();
    L5:
        hideLoading();
    }

    @NotNull
    public final com.yy.hiyo.channel.component.setting.theme.callback.a getCallback() {
        return this.f;
    }

    @NotNull
    public final BackgroundGoodsInfo getData() {
        return this.d;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.j.a();
    }

    public final void setData(@NotNull BackgroundGoodsInfo r11) {
        Intrinsics.checkNotNullParameter(r11, RemoteMessageConst.DATA);
        this.g.j.setText(r11.getName());
        RecycleImageView r0 = this.g.d;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.diamondImg");
        com.yy.weight.extensions.k.E(r0);
        if (r11.isAvailable() == false) goto L5;
        YYTextView r1 = this.g.k;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.tvPrice");
        com.yy.weight.extensions.k.E(r1);
        R3(r11);
    L32:
        P3(r11);
        ThemeItemBean r12 = r11.getDetailsInfo();
        if (r12 == null) goto L38;
        Background r13 = r12.background;
        if (r13 == null) goto L39;
        Q3(r13);
        return;
    L39:
        return;
    L38:
        return;
    L5:
        this.g.b.setSelected(true);
        this.g.l.setText(x0.k(R.string.tips_btn_purchase));
        this.g.k.setText(x0.k(R.string.tips_btn_free));
        YYTextView r2 = this.g.k;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.tvPrice");
        com.yy.weight.extensions.k.Y(r2);
        List<Price> r3 = r11.getPrice();
        if (r3 == null) goto L32;
        Price r4 = (Price) r.j0(r3);
        if (r4 == null) goto L32;
        Integer r5 = r4.real_price;
        Intrinsics.checkNotNullExpressionValue(r5, "it.real_price");
        if (r5.intValue() <= 0) goto L32;
        String r6 = "";
        List<Reward> r7 = r11.getRewards();
        if (r7 == null) goto L18;
        Reward r8 = (Reward) r.j0(r7);
        if (r8 == null) goto L18;
        Long r9 = r8.amount;
        Intrinsics.checkNotNullExpressionValue(r9, "expireTime");
        if (r9.longValue() <= 0) goto L18;
        r6 = '/' + x0.l(R.string.duration_day, new Object[]{Integer.valueOf((int) (r9.longValue() / ((long) 86400)))});
    L18:
        this.g.k.setText(r4.real_price + r6);
        Integer r10 = r4.type;
        ECurrencyType r14 = ECurrencyType.ECurrencyTypeDiamond;
        int r15 = r14.getValue();
        if (r10 != null) goto L22;
    L25:
        Integer r16 = r4.type;
        int r17 = r14.getValue();
        if (r16 != null) goto L29;
    L31:
        RecycleImageView r18 = this.g.d;
        Intrinsics.checkNotNullExpressionValue(r18, "binding.diamondImg");
        com.yy.weight.extensions.k.Y(r18);
        goto L32
    L29:
        if (r16.intValue() != r17) goto L31;
        RecycleImageView r19 = this.g.d;
        int r20 = R.drawable.icon_crystal;
    L24:
        r19.setImageResource(r20);
        goto L31
    L22:
        if (r10.intValue() != r15) goto L25;
        r19 = this.g.d;
        r20 = R.drawable.icon_diamond;
        goto L24
    }
}
