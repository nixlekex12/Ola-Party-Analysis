package com.yy.hiyo.wallet.module.recharge.panel;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.OvershootInterpolator;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.callback.f;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.h0;
import com.yy.appbase.service.i0;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.r;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.wallet.databinding.r0;
import com.yy.webservice.WebEnvSettings;
import com.yy.webservice.WebViewStyle;
import com.yy.webservice.webpanel.IWebPanelCallback;
import com.yy.webservice.webpanel.IWebPanelManager;
import com.yy.weight.RoundFrameLayout;
import com.yy.weight.extensions.k;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class RechargeWebPage extends YYConstraintLayout {

    @NotNull
    private final com.yy.hiyo.wallet.module.recharge.panel.a d;

    @NotNull
    private r0 f;

    @Nullable
    private com.yy.hiyo.channel.base.js.a g;

    @Nullable
    private WebEnvSettings h;

    @NotNull
    private IWebPanelManager i;

    @NotNull
    private final j j;

    public static final class a implements com.yy.hiyo.dyres.api.b {
        final /* synthetic */ RechargeWebPage a;

        a(RechargeWebPage r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.dyres.api.b
        public void a(@NotNull String r6) {
            Intrinsics.checkNotNullParameter(r6, "filePath");
            if (r.e(r6) == true) goto L5;
            g.s0(RechargeWebPage.u3(this.a).b, r6).w(true).y(RechargeWebPage.w3(this.a), (int) (((double) RechargeWebPage.w3(this.a)) * 1.1775d)).m();
        L5:
            RoundFrameLayout r7 = RechargeWebPage.u3(this.a).f;
            Intrinsics.checkNotNullExpressionValue(r7, "binding.webContainer");
            k.Y(r7);
            RecycleImageView r8 = RechargeWebPage.u3(this.a).b;
            Intrinsics.checkNotNullExpressionValue(r8, "binding.bgAtmImg");
            k.Y(r8);
            YYImageView r9 = RechargeWebPage.u3(this.a).c;
            Intrinsics.checkNotNullExpressionValue(r9, "binding.closeBtn");
            k.Y(r9);
            RechargeWebPage r10 = this.a;
            RecycleImageView r1 = RechargeWebPage.u3(r10).b;
            Intrinsics.checkNotNullExpressionValue(r1, "binding.bgAtmImg");
            RechargeWebPage.v3(r10, r1).start();
        }

        @Override // com.yy.hiyo.dyres.api.b
        public void onFailed(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
        }
    }

    public static final class b implements IWebPanelCallback {
        final /* synthetic */ RechargeWebPage a;

        b(RechargeWebPage r1) {
            this.a = r1;
        }

        @Override // com.yy.webservice.webpanel.IWebPanelCallback
        public void onExitWebView(@NotNull IWebPanelManager r2) {
            Intrinsics.checkNotNullParameter(r2, "webPanelManager");
            this.a.getRechargeWebCallback().y1();
        }
    }

    public static final class c extends f {
        c() {
        }

        @Override // com.yy.appbase.callback.f, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            super.onAnimationEnd(r2);
        }
    }

    public static final class d implements com.yy.hiyo.channel.base.js.a {
        final /* synthetic */ RechargeWebPage a;

        d(RechargeWebPage r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.js.a
        public void a(@Nullable WebEnvSettings r2) {
            if (r2 != null) goto L4;
            RechargeWebPage r3 = this.a;
            RechargeWebPage.t3(r3, r3.getRechargeWebCallback().getUri());
            return;
        L4:
            RechargeWebPage.z3(this.a, r2);
            WebEnvSettings r4 = RechargeWebPage.y3(this.a);
            Intrinsics.e(r4);
            r4.webViewStyle = WebViewStyle.WEB_PANEL;
            IWebPanelManager r5 = this.a.getWebPanelManager();
            WebEnvSettings r0 = RechargeWebPage.y3(this.a);
            Intrinsics.e(r0);
            r5.loadUrl(r0);
        }
    }

    public RechargeWebPage(@NotNull final Context r2, @NotNull com.yy.hiyo.wallet.module.recharge.panel.a r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "rechargeWebCallback");
        super(r2);
        this.d = r3;
        r0 r4 = r0.c(LayoutInflater.from(r2), this, true);
        Intrinsics.checkNotNullExpressionValue(r4, "inflate(LayoutInflater.from(context), this, true)");
        this.f = r4;
        this.j = kotlin.k.b(new RechargeWebPage$screenWidth$2(r2));
        RoundFrameLayout r5 = this.f.f;
        Intrinsics.f(r5, "null cannot be cast to non-null type android.view.ViewGroup");
        this.i = C3(r5);
        this.f.c.setOnClickListener(new com.yy.hiyo.wallet.module.recharge.panel.b(this));
        RoundFrameLayout r6 = this.f.f;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.webContainer");
        k.J(r6);
        RecycleImageView r7 = this.f.b;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.bgAtmImg");
        k.J(r7);
        YYImageView r8 = this.f.c;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.closeBtn");
        k.J(r8);
        this.f.b().setBackgroundColor(1291845632);
        DyResLoader r9 = DyResLoader.a;
        com.yy.hiyo.dyres.inner.d r10 = com.yy.hiyo.wallet.base.a.a;
        Intrinsics.checkNotNullExpressionValue(r10, "bg_atm_recharge");
        r9.c(r10, new a(this));
        this.i.onShown();
        H3();
    }

    private final void B3(String r2) {
        WebEnvSettings r0 = WebEnvSettings.obtain();
        this.h = r0;
        Intrinsics.e(r0);
        r0.url = r2;
        WebEnvSettings r3 = this.h;
        Intrinsics.e(r3);
        r3.webViewStyle = WebViewStyle.WEB_PANEL;
        IWebPanelManager r4 = this.i;
        WebEnvSettings r1 = this.h;
        Intrinsics.e(r1);
        r4.loadUrl(r1);
    }

    private final IWebPanelManager C3(ViewGroup r3) {
        IWebPanelManager r4 = ((h0) ServiceManagerProxy.getService(h0.class)).ny(r3, new b(this));
        Intrinsics.checkNotNullExpressionValue(r4, "private fun createWebPan…   }\n            })\n    }");
        return r4;
    }

    private final AnimatorSet D3(View r6) {
        AnimatorSet r0 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r0, r6, "RechargeWebPage");
        ObjectAnimator r1 = com.yy.base.ani.g.d(this, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(ViewGroup.SCALE_X, new float[]{0.2f, 1.0f}), PropertyValuesHolder.ofFloat(ViewGroup.SCALE_Y, new float[]{0.2f, 1.0f})});
        Intrinsics.checkNotNullExpressionValue(r1, "ofPropertyValuesHolder(\n…LE_Y, 0.2f, 1f)\n        )");
        ObjectAnimator r7 = com.yy.base.ani.g.d(this, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(ViewGroup.ALPHA, new float[]{0.0f, 1.0f})});
        Intrinsics.checkNotNullExpressionValue(r7, "ofPropertyValuesHolder(\n…(ALPHA, 0f, 1f)\n        )");
        r7.setDuration(200);
        r1.setDuration(333);
        r1.setInterpolator(new OvershootInterpolator());
        r0.play(r1).with(r7);
        r0.addListener(new c());
        Intrinsics.checkNotNullExpressionValue(r0, "animatorSet");
        return r0;
    }

    private final int getScreenWidth() {
        return ((Number) this.j.getValue()).intValue();
    }

    public static /* synthetic */ void r3(RechargeWebPage r0, View r1) {
        s3(r0, r1);
    }

    private static final void s3(RechargeWebPage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.d.y1();
    }

    public static final /* synthetic */ void t3(RechargeWebPage r0, String r1) {
        r0.B3(r1);
    }

    public static final /* synthetic */ r0 u3(RechargeWebPage r0) {
        return r0.f;
    }

    public static final /* synthetic */ AnimatorSet v3(RechargeWebPage r0, View r1) {
        return r0.D3(r1);
    }

    public static final /* synthetic */ int w3(RechargeWebPage r0) {
        return r0.getScreenWidth();
    }

    public static final /* synthetic */ WebEnvSettings y3(RechargeWebPage r0) {
        return r0.h;
    }

    public static final /* synthetic */ void z3(RechargeWebPage r0, WebEnvSettings r1) {
        r0.h = r1;
    }

    public final void H3() {
        String r0 = this.d.getUri();
        if (TextUtils.isEmpty(r0) == false) goto L5;
    L7:
        this.g = new d(this);
        ((i0) ServiceManagerProxy.getService(i0.class)).oe(r0, this.g);
        return;
    L5:
        if (h.P(r0, "http", false, 2, null) == false) goto L7;
        B3(r0);
    }

    @NotNull
    public final com.yy.hiyo.wallet.module.recharge.panel.a getRechargeWebCallback() {
        return this.d;
    }

    @NotNull
    public final IWebPanelManager getWebPanelManager() {
        return this.i;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        this.i.destroy();
        super.onDetachedFromWindow();
    }

    public final void setWebPanelManager(@NotNull IWebPanelManager r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.i = r2;
    }
}
