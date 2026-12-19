package com.yy.hiyo.module.webbussiness.ui;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.webservice.WebEnvSettings;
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
public final class d0 implements JsEvent {

    @NotNull
    private static final a b = null;

    @NotNull
    private final com.yy.appbase.web.b a;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        b = new a(null);
    }

    public d0(@NotNull com.yy.appbase.web.b r2) {
        Intrinsics.checkNotNullParameter(r2, "mCallback");
        this.a = r2;
    }

    public static /* synthetic */ void a(WebEnvSettings r0, com.yy.hiyo.wallet.base.floatplay.c r1) {
        c(r0, r1);
    }

    private final void b(IWebBusinessHandler r4, String r5, IJsEventCallback r6) {
        String r7 = com.yy.base.utils.json.a.f(r5).optString(RemoteMessageConst.Notification.URL, "");     // Catch: Exception -> L7
        final WebEnvSettings r0 = new WebEnvSettings();     // Catch: Exception -> L7
        r0.url = r7;     // Catch: Exception -> L7
        r0.disablePullRefresh = true;     // Catch: Exception -> L7
        r0.webViewBackgroundColor = 0;     // Catch: Exception -> L7
        this.a.getService().d(com.yy.hiyo.wallet.base.floatplay.c.class, new c0(r0));     // Catch: Exception -> L7
        if (r6 == null) goto L14;
        r6.callJs(BaseJsParam.successParam("open top layer web view successfully"));     // Catch: Exception -> L7
        return;
    L14:
        return;
    L7:
        e = move-exception;
        com.yy.base.logger.m.e("ShowBackBtnJsEvent", e);
        if (r6 == null) goto L15;
        r6.callJs(BaseJsParam.errorParam(0, "paramJson is illegal"));
        return;
    }

    private static final void c(WebEnvSettings r1, com.yy.hiyo.wallet.base.floatplay.c r2) {
        Intrinsics.checkNotNullParameter(r1, "$settings");
        r2.vr(r1);
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NotNull IWebBusinessHandler r3, @NotNull String r4, @Nullable IJsEventCallback r5) {
        Intrinsics.checkNotNullParameter(r3, "webHandler");
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.PARAM);
        if (r4.length() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L10;
        if (r5 == null) goto L12;
        r5.callJs(BaseJsParam.errorParam(0, "paramJson is null"));
        return;
    L12:
        return;
    L10:
        b(r3, r4, r5);
        return;
    L5:
        r0 = false;
        goto L6
    }

    @Override // com.yy.webservice.event.JsEvent
    @NotNull
    public JsMethod method() {
        JsMethod r0 = com.yy.appbase.web.j.k;
        Intrinsics.checkNotNullExpressionValue(r0, "openTopLayerWebView");
        return r0;
    }
}
