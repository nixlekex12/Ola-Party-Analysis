package com.yy.hiyo.module.webbussiness.ui;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.p1;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.BaseJsParam;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class m0 implements JsEvent {

    @NotNull
    public static final a a = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.socialplatformbase.callback.c {
        final /* synthetic */ int a;
        final /* synthetic */ m0 b;
        final /* synthetic */ IJsEventCallback c;
        final /* synthetic */ int d;
        final /* synthetic */ String e;

        b(int r1, m0 r2, IJsEventCallback r3, int r4, String r5) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
        }

        @Override // com.yy.socialplatformbase.callback.c
        public void a() {
            com.yy.base.logger.m.l("ShowRewardedVideoAdEvent", "onAdClickClose", new Object[0]);
            m0.b(this.b, this.c, -3, "onAdClickClose");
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
        public void h() {
            com.yy.base.logger.m.l("ShowRewardedVideoAdEvent", "load cache video ad onLoggingImpression,adid:%d", new Object[]{Integer.valueOf(this.a)});
        }

        @Override // com.yy.socialplatformbase.callback.c
        @NotNull
        public String i() {
            return this.e;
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
        public int l() {
            com.yy.base.logger.m.l("ShowRewardedVideoAdEvent", "getAcId:" + this.d, new Object[0]);
            return this.d;
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void m() {
            com.yy.socialplatformbase.callback.b.m(this);
        }

        @Override // com.yy.socialplatformbase.callback.e
        public void n(@Nullable com.yy.socialplatformbase.data.a r3) {
            com.yy.base.logger.m.l("ShowRewardedVideoAdEvent", "load cache video ad success,adid:%d", new Object[]{Integer.valueOf(this.a)});
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void onAdClicked() {
            com.yy.socialplatformbase.callback.b.j(this);
        }

        @Override // com.yy.socialplatformbase.callback.e
        public void onError(int r3, @Nullable String r4) {
            String r5 = p1.p("load cache video ad fail!!!,code:%d, error:%s , adid:%d", new Object[]{Integer.valueOf(r3), r4, Integer.valueOf(this.a)});
            m0 r6 = this.b;
            IJsEventCallback r0 = this.c;
            Intrinsics.checkNotNullExpressionValue(r5, "tips");
            m0.b(r6, r0, -2, r5);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void onInterstitialDismissed() {
            com.yy.socialplatformbase.callback.b.l(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public void onRewardedVideoClosed() {
            com.yy.base.logger.m.l("ShowRewardedVideoAdEvent", "onRewardedVideoClosed user watch full ad video cache next %d", new Object[]{Integer.valueOf(this.a)});
            m0.c(this.b, this.c);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void onRewardedVideoCompleted() {
            com.yy.socialplatformbase.callback.b.q(this);
        }
    }

    static {
        a = new a(null);
    }

    public m0() {
    }

    public static /* synthetic */ void a(String r0, m0 r1, IJsEventCallback r2) {
        e(r0, r1, r2);
    }

    public static final /* synthetic */ void b(m0 r0, IJsEventCallback r1, int r2, String r3) {
        r0.d(r1, r2, r3);
    }

    public static final /* synthetic */ void c(m0 r0, IJsEventCallback r1) {
        r0.g(r1);
    }

    private final void d(IJsEventCallback r4, int r5, String r6) {
        com.yy.base.logger.m.d("ShowRewardedVideoAdEvent", "error callback:" + r6, new Object[0]);
        BaseJsParam r7 = BaseJsParam.errorParam(r5, r6);
        if (r4 == null) goto L6;
        r4.callJs(r7);
        return;
    }

    private static final void e(String r4, m0 r5, IJsEventCallback r6) {
        Intrinsics.checkNotNullParameter(r4, "$param");
        Intrinsics.checkNotNullParameter(r5, "this$0");
        JSONObject r1 = new JSONObject(r4);     // Catch: Exception -> L5
        int r2 = r1.optInt("adUnitId");     // Catch: Exception -> L5
        int r3 = r1.optInt("actId");     // Catch: Exception -> L5
        String r7 = r1.optString("customerData");     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "customerData");     // Catch: Exception -> L5
        r5.f(r2, r3, r7, r6);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        r5.d(r6, -1, "parse exception:" + r4 + " e:" + e);
    }

    private final void g(IJsEventCallback r4) {
        com.yy.base.logger.m.d("ShowRewardedVideoAdEvent", "successCallback", new Object[0]);
        BaseJsParam.DataBuilder r0 = BaseJsParam.builder();
        r0.put("code", 1);
        r0.put(RemoteMessageConst.MessageBody.MSG, "success");
        if (r4 == null) goto L6;
        r4.callJs(r0.build());
        return;
    }

    public final void f(int r9, int r10, @NotNull String r11, @Nullable IJsEventCallback r12) {
        Intrinsics.checkNotNullParameter(r11, "customerData");
        com.yy.base.logger.m.l("ShowRewardedVideoAdEvent", "loadAdReal adId:" + r9 + " actId:" + r10, new Object[0]);
        ((com.yy.hiyo.wallet.base.h) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.h.class)).Mj(r9, new b(r9, this, r12, r10, r11));
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NotNull IWebBusinessHandler r2, @NotNull final String r3, @Nullable final IJsEventCallback r4) {
        Intrinsics.checkNotNullParameter(r2, "webHandler");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.PARAM);
        com.yy.base.taskexecutor.u.W(new l0(r3, this, r4));
    }

    @Override // com.yy.webservice.event.JsEvent
    @NotNull
    public JsMethod method() {
        JsMethod r0 = com.yy.appbase.web.j.L;
        Intrinsics.checkNotNullExpressionValue(r0, "showRewardedVideoAdJsEvent");
        return r0;
    }
}
