package com.yy.hiyo.module.webbussiness.ui;

import android.widget.FrameLayout;
import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.BaseJsParam;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class g implements JsEvent {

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

        @SerializedName("position")
        private int a;

        public b() {
            this.a = -1;
        }

        public final int a() {
            return this.a;
        }
    }

    static {
        a = new a(null);
    }

    public g() {
    }

    private final void a(IJsEventCallback r4, String r5) {
        com.yy.base.logger.m.d("HideBannerAdEvent", "error callback:" + r5, new Object[0]);
        BaseJsParam r6 = BaseJsParam.errorParam(-1, r5);
        if (r4 == null) goto L6;
        r4.callJs(r6);
        return;
    }

    private final void b(IJsEventCallback r4) {
        com.yy.base.logger.m.d("HideBannerAdEvent", "successCallback", new Object[0]);
        BaseJsParam.DataBuilder r0 = BaseJsParam.builder();
        r0.put("code", 1);
        r0.put(RemoteMessageConst.MessageBody.MSG, "success");
        if (r4 == null) goto L6;
        r4.callJs(r0.build());
        return;
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NotNull IWebBusinessHandler r4, @NotNull String r5, @Nullable IJsEventCallback r6) {
        Intrinsics.checkNotNullParameter(r4, "webHandler");
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.PARAM);
        b r0 = (b) com.yy.base.utils.json.a.j(r5, b.class);     // Catch: Exception -> L18
        if (r0 != null) goto L7;
        r0 = new b();     // Catch: Exception -> L18
    L7:
        if (r0.a() != (-1)) goto L10;
        a(r6, "param error:" + r5);     // Catch: Exception -> L18
        return;
    L10:
        FrameLayout r7 = r4.getBannerLayout(r0.a());     // Catch: Exception -> L18
        if (r7 == null) goto L13;
        r7.removeAllViews();     // Catch: Exception -> L18
    L13:
        if (r7 == null) goto L16;
        r7.setVisibility(8);     // Catch: Exception -> L18
    L16:
        b(r6);     // Catch: Exception -> L18
        return;
    L18:
        a(r6, "param exception:" + r5);
    }

    @Override // com.yy.webservice.event.JsEvent
    @NotNull
    public JsMethod method() {
        JsMethod r0 = com.yy.appbase.web.j.K;
        Intrinsics.checkNotNullExpressionValue(r0, "hideBannerAdJsEvent");
        return r0;
    }
}
