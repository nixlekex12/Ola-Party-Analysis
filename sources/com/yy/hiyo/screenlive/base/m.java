package com.yy.hiyo.screenlive.base;

import android.animation.ValueAnimator;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.live.party.R;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.e0;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelDynamicInfo;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class m extends com.yy.framework.core.ui.l {

    @NotNull
    private final com.yy.hiyo.channel.cbase.context.c<?> a;

    @Nullable
    private DefaultWindow b;

    @Nullable
    private a c;

    @NotNull
    private final com.yy.base.event.kvo.helper.a d;
    private YYTextView f;
    private YYTextView g;
    private YYImageView h;
    private YYLinearLayout i;
    private int j;

    public interface a {
    }

    public m(@NotNull com.yy.hiyo.channel.cbase.context.c<?> r4) {
        Intrinsics.checkNotNullParameter(r4, "mvpContext");
        super(r4.getContext());
        this.a = r4;
        this.d = new com.yy.base.event.kvo.helper.a(this);
        View r5 = LayoutInflater.from(getContext()).inflate(R.layout.layout_share_screen_panel, this, false);
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-1, -2);
        r0.addRule(12);
        setShowAnim(createBottomShowAnimation());
        setHideAnim(createBottomHideAnimation());
        setClickable(true);
        setContent(r5, r0);
        Intrinsics.checkNotNullExpressionValue(r5, "rootView");
        Y(r5);
    }

    public static /* synthetic */ void U(m r0, View r1) {
        b0(r0, r1);
    }

    public static /* synthetic */ void V(m r0, ValueAnimator r1) {
        X(r0, r1);
    }

    public static /* synthetic */ void W(m r0, View r1) {
        Z(r0, r1);
    }

    private static final void X(m r1, ValueAnimator r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "animation");
        Object r3 = r2.getAnimatedValue();
        Intrinsics.f(r3, "null cannot be cast to non-null type kotlin.Float");
        r1.setBackgroundColor(Color.argb((int) (((Float) r3).floatValue() * 255), 0, 0, 0));
    }

    private final void Y(View r3) {
        ((YYImageView) r3.findViewById(R.id.iv_close)).setOnClickListener(new j(this));
        View r0 = r3.findViewById(R.id.tv_btn);
        Intrinsics.checkNotNullExpressionValue(r0, "rootView.findViewById(R.id.tv_btn)");
        YYTextView r1 = (YYTextView) r0;
        this.f = r1;
        if (r1 != null) goto L5;
        Intrinsics.x("tvBtn");
        r1 = null;
    L5:
        r1.setOnClickListener(new k(this));
        View r2 = r3.findViewById(R.id.iv_share_sample);
        Intrinsics.checkNotNullExpressionValue(r2, "rootView.findViewById(R.id.iv_share_sample)");
        this.h = (YYImageView) r2;
        View r4 = r3.findViewById(R.id.ll_sharing);
        Intrinsics.checkNotNullExpressionValue(r4, "rootView.findViewById(R.id.ll_sharing)");
        this.i = (YYLinearLayout) r4;
        View r5 = r3.findViewById(R.id.tv_desc);
        Intrinsics.checkNotNullExpressionValue(r5, "rootView.findViewById(R.id.tv_desc)");
        this.g = (YYTextView) r5;
    }

    private static final void Z(m r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.t(r0.b);
    }

    private static final void b0(m r5, View r6) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        int r0 = r5.j;
        if (r0 != 0) goto L5;
    L12:
        ((ScreenLiveDataPresenter) r5.a.getPresenter(ScreenLiveDataPresenter.class)).Mf("", null);
        r5.t(r5.b);
        i r7 = i.a;
        String r8 = r5.a.getChannel().e();
        Intrinsics.checkNotNullExpressionValue(r8, "mvpContext.channel.channelId");
        r7.f(r8);
        return;
    L5:
        if (r0 != 1) goto L7;
    L11:
        ((ScreenLiveDataPresenter) r5.a.getPresenter(ScreenLiveDataPresenter.class)).Nf(null);
        String r1 = ((ScreenLiveDataPresenter) r5.a.getPresenter(ScreenLiveDataPresenter.class)).wf();
        i.a.h(r5.a.getChannel().e(), r1, Long.valueOf(((ScreenLiveDataPresenter) r5.a.getPresenter(ScreenLiveDataPresenter.class)).uf()));
        r5.t(r5.b);
        return;
    L7:
        if (r0 == 2) goto L11;
        if (r0 == 3) goto L12;
    }

    private final void c0() {
        ScreenLivePluginData r0 = ((ScreenLiveDataPresenter) this.a.getPresenter(ScreenLiveDataPresenter.class)).vf();
        this.d.d(r0);
        d0(r0);
    }

    private final void d0(ScreenLivePluginData r3) {
        int r4 = r3.getLiveStatus();
        if (r4 != 0) goto L5;
    L7:
        i r5 = i.a;
        String r0 = this.a.getChannel().e();
        Intrinsics.checkNotNullExpressionValue(r0, "mvpContext.channel.channelId");
        r5.g(r0);
        return;
    L5:
        if (r4 == 3) goto L7;
        i.a.i(this.a.getChannel().e());
    }

    private final void dimBg(boolean r2) {
        if (r2 == false) goto L5;
        ValueAnimator r3 = com.yy.base.ani.h.ofFloat(new float[]{0.0f, 0.5f});
        String r0 = "{\n            YYValueAni…Float(0f, 0.5f)\n        }";
    L6:
        Intrinsics.checkNotNullExpressionValue(r3, r0);
        r3.addUpdateListener(new l(this));
        com.yy.base.ani.a.c(r3, this, "DimBgPanel");
        r3.start();
        return;
    L5:
        r3 = com.yy.base.ani.h.ofFloat(new float[]{0.5f, 0.0f});
        r0 = "{\n            YYValueAni…Float(0.5f, 0f)\n        }";
        goto L6
    }

    public final void f0(@NotNull DefaultWindow r2) {
        Intrinsics.checkNotNullParameter(r2, "window");
        this.b = r2;
        e0 r3 = r2.getPanelLayer();
        if (r3 == null) goto L5;
        r3.xc(this, true);
    L5:
        c0();
    }

    @Nullable
    public final a getClickListener() {
        return this.c;
    }

    @NotNull
    public final com.yy.hiyo.channel.cbase.context.c<?> getMvpContext() {
        return this.a;
    }

    @Override // com.yy.framework.core.ui.l, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.framework.core.ui.l
    protected void onHide() {
        super.onHide();
        dimBg(false);
    }

    @KvoMethodAnnotation(name = "Kvo_live_status", sourceClass = ScreenLivePluginData.class)
    public final void onLiveStatusChange(@NotNull com.yy.base.event.kvo.b r9) {
        Intrinsics.checkNotNullParameter(r9, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
        Object r10 = r9.n(0);
        Intrinsics.checkNotNullExpressionValue(r10, "intent.caseNewValue(Scre…vePluginData.STATUS_NONE)");
        int r11 = ((Number) r10).intValue();
        this.j = r11;
        YYTextView r5 = null;
        if (r11 != 0) goto L5;
    L31:
        YYTextView r12 = this.f;
        if (r12 != null) goto L34;
        Intrinsics.x("tvBtn");
        r12 = null;
    L34:
        r12.setText(x0.k(R.string.share_screen_panel_start));
        YYImageView r13 = this.h;
        if (r13 != null) goto L37;
        Intrinsics.x("ivSample");
        r13 = null;
    L37:
        com.yy.weight.extensions.k.Y(r13);
        YYLinearLayout r14 = this.i;
        if (r14 != null) goto L40;
        Intrinsics.x("ivSharing");
        r14 = null;
    L40:
        com.yy.weight.extensions.k.E(r14);
        YYTextView r15 = this.g;
        if (r15 != null) goto L43;
        Intrinsics.x("tvDesc");
    L44:
        String r16 = x0.k(R.string.title_screen_live_description);
    L45:
        r5.setText(r16);
        return;
    L43:
        r5 = r15;
        goto L44
    L5:
        if (r11 != 1) goto L7;
    L11:
        YYTextView r17 = this.f;
        if (r17 != null) goto L14;
        Intrinsics.x("tvBtn");
        r17 = null;
    L14:
        r17.setText(x0.k(R.string.share_screen_panel_stop));
        YYImageView r18 = this.h;
        if (r18 != null) goto L17;
        Intrinsics.x("ivSample");
        r18 = null;
    L17:
        com.yy.weight.extensions.k.E(r18);
        YYLinearLayout r19 = this.i;
        if (r19 != null) goto L20;
        Intrinsics.x("ivSharing");
        r19 = null;
    L20:
        com.yy.weight.extensions.k.Y(r19);
        ChannelDetailInfo r20 = this.a.getChannel().x().a1();
        if (r20 == null) goto L25;
        ChannelDynamicInfo r21 = r20.dynamicInfo;
        if (r21 == null) goto L25;
        long r2 = r21.onlines;
    L26:
        YYTextView r22 = this.g;
        if (r22 != null) goto L29;
        Intrinsics.x("tvDesc");
    L30:
        r16 = x0.l(R.string.tip_people_watching_live, new Object[]{Long.valueOf(r2)});
        goto L45
    L29:
        r5 = r22;
    L25:
        r2 = 0;
        goto L26
    L7:
        if (r11 == 2) goto L11;
        if (r11 == 3) goto L31;
    }

    @Override // com.yy.framework.core.ui.l
    protected void onShow() {
        super.onShow();
        dimBg(true);
    }

    public final void setClickListener(@Nullable a r1) {
        this.c = r1;
    }

    public final void t(@Nullable DefaultWindow r2) {
        if (r2 == null) goto L6;
        e0 r3 = r2.getPanelLayer();
        if (r3 == null) goto L6;
        r3.jc(this, true);
    L6:
        this.d.a();
    }
}
