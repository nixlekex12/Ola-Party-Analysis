package com.yy.hiyo.module.webbussiness.ui;

import android.widget.FrameLayout;
import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.BaseJsParam;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class k0 implements JsEvent {

    @NotNull
    public static final a a = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b {

        @SerializedName("adUnitId")
        private int a;

        @SerializedName("position")
        private int b;

        public b() {
            this.a = -1;
            this.b = -1;
        }

        public final int a() {
            return this.a;
        }

        public final int b() {
            return this.b;
        }
    }

    public static final class c implements com.yy.socialplatformbase.callback.c {
        final /* synthetic */ k0 a;
        final /* synthetic */ IJsEventCallback b;
        final /* synthetic */ b c;

        c(k0 r1, IJsEventCallback r2, b r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void a() {
            com.yy.socialplatformbase.callback.b.i(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void b(com.yy.socialplatformbase.data.a r1) {
            com.yy.socialplatformbase.callback.b.k(this, r1);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void c(long r1, long r3) {
            com.yy.socialplatformbase.callback.b.d(this, r1, r3);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void d() {
            com.yy.socialplatformbase.callback.b.e(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void e(long r1, long r3) {
            com.yy.socialplatformbase.callback.b.f(this, r1, r3);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void f(long r1, long r3) {
            com.yy.socialplatformbase.callback.b.h(this, r1, r3);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ Map g() {
            return com.yy.socialplatformbase.callback.b.c(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void h() {
            com.yy.socialplatformbase.callback.b.n(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ String i() {
            return com.yy.socialplatformbase.callback.b.b(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void j() {
            com.yy.socialplatformbase.callback.b.o(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void k(com.yy.socialplatformbase.data.a r1) {
            com.yy.socialplatformbase.callback.b.g(this, r1);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ int l() {
            return com.yy.socialplatformbase.callback.b.a(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void m() {
            com.yy.socialplatformbase.callback.b.m(this);
        }

        @Override // com.yy.socialplatformbase.callback.e
        public void n(@Nullable com.yy.socialplatformbase.data.a r3) {
            com.yy.base.logger.m.l("ShowBannerAdEvent", "loadAd onAdLoadSuccess", new Object[0]);
            this.a.b(this.b, this.c.b());
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void onAdClicked() {
            com.yy.socialplatformbase.callback.b.j(this);
        }

        @Override // com.yy.socialplatformbase.callback.e
        public void onError(int r5, @Nullable String r6) {
            this.a.a(this.b, "loadAd onError code:" + r5 + " error:" + r6);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void onInterstitialDismissed() {
            com.yy.socialplatformbase.callback.b.l(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void onRewardedVideoClosed() {
            com.yy.socialplatformbase.callback.b.p(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void onRewardedVideoCompleted() {
            com.yy.socialplatformbase.callback.b.q(this);
        }
    }

    static {
        a = new a(null);
    }

    public k0() {
    }

    public final void a(@Nullable IJsEventCallback r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.MSG);
        com.yy.base.logger.m.d("ShowBannerAdEvent", "error callback:" + r5, new Object[0]);
        BaseJsParam r6 = BaseJsParam.errorParam(-1, r5);
        if (r4 == null) goto L6;
        r4.callJs(r6);
        return;
    }

    public final void b(@Nullable IJsEventCallback r4, int r5) {
        com.yy.base.logger.m.d("ShowBannerAdEvent", "successCallback", new Object[0]);
        BaseJsParam.DataBuilder r0 = BaseJsParam.builder();
        r0.put("code", 1);
        r0.put(RemoteMessageConst.MessageBody.MSG, "success");
        r0.put("position", Integer.valueOf(r5));
        if (r4 == null) goto L6;
        r4.callJs(r0.build());
        return;
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NotNull IWebBusinessHandler r5, @NotNull String r6, @Nullable IJsEventCallback r7) {
        Intrinsics.checkNotNullParameter(r5, "webHandler");
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.MessageBody.PARAM);
        b r1 = (b) com.yy.base.utils.json.a.j(r6, b.class);     // Catch: Exception -> L24
        if (r1 != null) goto L7;
        r1 = new b();     // Catch: Exception -> L24
    L7:
        if (r1.a() != (-1)) goto L9;
    L22:
        a(r7, "param error:" + r6);     // Catch: Exception -> L24
        return;
    L9:
        if (r1.b() == (-1)) goto L22;
        FrameLayout r8 = r5.getBannerLayout(r1.b());     // Catch: Exception -> L24
        if (r8 == null) goto L15;
        r8.setVisibility(0);     // Catch: Exception -> L24
    L15:
        if (r8 == null) goto L17;
        r8.removeAllViews();     // Catch: Exception -> L24
    L17:
        if (r8 != null) goto L20;
        a(r7, "banner is null");     // Catch: Exception -> L24
        return;
    L20:
        ((com.yy.hiyo.wallet.base.h) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.h.class)).oq(r1.a());     // Catch: Exception -> L24
        ((com.yy.hiyo.wallet.base.h) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.h.class)).s5(r1.a(), r8, new c(this, r7, r1));     // Catch: Exception -> L24
        return;
    L24:
        a(r7, "parse exception:" + r6);
    }

    @Override // com.yy.webservice.event.JsEvent
    @NotNull
    public JsMethod method() {
        JsMethod r0 = com.yy.appbase.web.j.f887J;
        Intrinsics.checkNotNullExpressionValue(r0, "showBannerAdJsEvent");
        return r0;
    }
}
