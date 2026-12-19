package com.yy.hiyo.module.webbussiness.yy;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.BaseJsParam;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;

/* JADX INFO: loaded from: classes8.dex */
public final class h implements JsEvent {
    public h() {
    }

    private final void a(IWebBusinessHandler r5, String r6, IJsEventCallback r7) {
        com.yy.base.logger.m.l("YYJumpVideoUrlJsEvent", "handleEvent " + r6, new Object[0]);     // Catch: JSONException -> L13
        String r8 = com.yy.base.utils.json.a.f(r6).optString(RemoteMessageConst.Notification.URL, "");     // Catch: JSONException -> L13
        if (com.yy.base.utils.r.e(r8) == true) goto L20;
        Intent r2 = new Intent("android.intent.action.VIEW", Uri.parse(r8));     // Catch: JSONException -> L13
        if ((r5.getContext() instanceof Activity) == false) goto L10;
        Context r9 = r5.getContext();     // Catch: JSONException -> L13
        if (r9 == null) goto L21;
    L9:
        r9.startActivity(r2);     // Catch: JSONException -> L13
        return;
    L21:
        return;
    L10:
        r2.addFlags(268435456);     // Catch: JSONException -> L13
        r9 = r5.getContext();     // Catch: JSONException -> L13
        if (r9 != null) goto L9;
        return;
    L20:
        return;
    L13:
        e = move-exception;
        com.yy.base.logger.m.d("YYJumpVideoUrlJsEvent", "handleEvent error " + e, new Object[0]);
        if (r7 == null) goto L24;
        r7.callJs(BaseJsParam.errorParam(0, "paramJson is null"));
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
        JsMethod r0 = com.yy.appbase.web.m.k;
        Intrinsics.checkNotNullExpressionValue(r0, "openVideoUrl");
        return r0;
    }
}
