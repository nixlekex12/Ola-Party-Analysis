package com.yy.hiyo.module.webbussiness.ui;

import android.os.Bundle;
import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.utils.p1;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class v implements JsEvent {
    public v() {
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NotNull IWebBusinessHandler r4, @NotNull String r5, @Nullable IJsEventCallback r6) {
        Intrinsics.checkNotNullParameter(r4, "webHandler");
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.PARAM);
        boolean r7 = false;
        int r0 = -1;
        String r1 = "";
        if (p1.G(r5) == true) goto L19;
    L10:
        Message r8 = Message.obtain();
        if (r7 == false) goto L13;
        int r9 = com.yy.hiyo.mixmodule.base.b.g;
    L14:
        r8.what = r9;
        r8.arg1 = r0;
        Bundle r10 = new Bundle();
        r10.putString("feedback_content", r1);
        r8.setData(r10);
        com.yy.framework.core.v.r().v(r8);
        return;
    L13:
        r9 = com.yy.hiyo.mixmodule.base.b.i;
        goto L14
    L19:
        JSONObject r11 = com.yy.base.utils.json.a.f(r5);     // Catch: Exception -> L7
        r0 = r11.optInt("type");     // Catch: Exception -> L7
        boolean r12 = r11.optBoolean("helpCenter");     // Catch: Exception -> L7
        String r13 = r11.optString(RemoteMessageConst.Notification.CONTENT);     // Catch: Exception -> L16
        Intrinsics.checkNotNullExpressionValue(r13, "jsonObject.optString(\"content\")");     // Catch: Exception -> L16
        r1 = r13;
    L9:
        r7 = r12;
    L8:
        com.yy.base.logger.m.d(com.yy.appbase.extensions.b.a(this), "parse json error", new Object[0]);
    L7:
        r12 = false;
        goto L8
    }

    @Override // com.yy.webservice.event.JsEvent
    @NotNull
    public JsMethod method() {
        JsMethod r0 = com.yy.appbase.web.j.t;
        Intrinsics.checkNotNullExpressionValue(r0, "openFeedbackPage");
        return r0;
    }
}
