package com.yy.hiyo.module.webbussiness.ui;

import android.os.Bundle;
import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class o implements JsEvent {

    @Nullable
    private IJsEventCallback a;

    public o() {
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NotNull IWebBusinessHandler r4, @NotNull String r5, @Nullable IJsEventCallback r6) {
        Intrinsics.checkNotNullParameter(r4, "webHandler");
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.PARAM);
        com.yy.base.logger.m.l("OpenCreateChannelJsEvent", "jsCall param: " + r5, new Object[0]);
        JSONObject r7 = com.yy.base.utils.json.a.f(r5);
        String r8 = r7.optString("cid");
        int r9 = r7.optInt("channelMode");
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.d.m;
        Bundle r1 = new Bundle();
        r1.putString("currentGroupId", r8);
        r1.putInt("channelCurMode", r9);
        r0.setData(r1);
        com.yy.framework.core.v.r().v(r0);
        this.a = r6;
    }

    @Override // com.yy.webservice.event.JsEvent
    @NotNull
    public JsMethod method() {
        JsMethod r0 = com.yy.appbase.web.j.w;
        Intrinsics.checkNotNullExpressionValue(r0, "openChannelProfile");
        return r0;
    }
}
