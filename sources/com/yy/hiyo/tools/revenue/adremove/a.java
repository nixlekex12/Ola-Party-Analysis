package com.yy.hiyo.tools.revenue.adremove;

import android.graphics.Color;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.web.j;
import com.yy.base.logger.m;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.BaseJsParam;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public final class a implements JsEvent {

    @NotNull
    private final com.yy.appbase.web.b a;

    public a(@NotNull com.yy.appbase.web.b r2) {
        Intrinsics.checkNotNullParameter(r2, "mCallback");
        this.a = r2;
    }

    private final void a(IWebBusinessHandler r8, String r9, IJsEventCallback r10) {
        String r0 = "";
        JSONObject r11 = com.yy.base.utils.json.a.f(r9);     // Catch: Exception -> L17
        String r3 = r11.optString(RemoteMessageConst.Notification.URL, "");     // Catch: Exception -> L17
        int r12 = (Color.parseColor(r11.optString("backgroundColor", "#ffffff")) & 16777215) | (((int) (((r11.optInt("backgroundAlpha", 100) / 100.0f) * 255) + 0.5f)) << 24);     // Catch: Exception -> L17
        com.yy.appbase.web.b r4 = this.a;     // Catch: Exception -> L17
        if ((r4 instanceof com.yy.hiyo.channel.component.act.webact.data.b) == false) goto L13;
        com.yy.hiyo.channel.component.act.webact.data.b r5 = (com.yy.hiyo.channel.component.act.webact.data.b) r4;     // Catch: Exception -> L17
        Intrinsics.checkNotNullExpressionValue(r3, RemoteMessageConst.Notification.URL);     // Catch: Exception -> L17
        if (r8 == null) goto L8;
        String r13 = r8.getWeId();     // Catch: Exception -> L17
    L9:
        if (r13 == null) goto L12;
        r0 = r13;
    L12:
        r5.lg(r3, r0);     // Catch: Exception -> L17
        goto L13
    L8:
        r13 = null;
    L13:
        m.l("OpenFullScreenWebViewJsEvent", " color: %s, url: %s", new Object[]{Integer.toHexString(r12), r3});     // Catch: Exception -> L17
        if (r10 == null) goto L24;
        r10.callJs(BaseJsParam.successParam("open full screen web view successfully"));     // Catch: Exception -> L17
        return;
    L24:
        return;
    L17:
        e = move-exception;
        m.e("ShowBackBtnJsEvent", e);
        if (r10 == null) goto L25;
        r10.callJs(BaseJsParam.errorParam(0, "paramJson is illegal"));
        return;
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NotNull IWebBusinessHandler r2, @NotNull String r3, @Nullable IJsEventCallback r4) {
        Intrinsics.checkNotNullParameter(r2, "webHandler");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.PARAM);
        if (TextUtils.isEmpty(r3) == false) goto L7;
        if (r4 == null) goto L9;
        r4.callJs(BaseJsParam.errorParam(0, "paramJson is null"));
        return;
    L9:
        return;
    L7:
        a(r2, r3, r4);
    }

    @Override // com.yy.webservice.event.JsEvent
    @NotNull
    public JsMethod method() {
        JsMethod r0 = j.j;
        Intrinsics.checkNotNullExpressionValue(r0, "openFullScreenWebView");
        return r0;
    }
}
