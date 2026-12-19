package com.yy.hiyo.bbs.service.js;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.web.d;
import com.yy.base.logger.m;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements JsEvent {

    @Nullable
    private OpenPublishTask a;

    public b() {
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NotNull IWebBusinessHandler r1, @NotNull String r2, @Nullable IJsEventCallback r3) {
        Intrinsics.checkNotNullParameter(r1, "webHandler");
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
        OpenPublishTask r4 = new OpenPublishTask(r2, r1);     // Catch: Exception -> L5
        r4.d();     // Catch: Exception -> L5
        this.a = r4;     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        m.e("PostPublishJsEvent", e);
    }

    @Override // com.yy.webservice.event.JsEvent
    @NotNull
    public JsMethod method() {
        JsMethod r0 = d.b;
        Intrinsics.checkNotNullExpressionValue(r0, "openBbsPostPublish");
        return r0;
    }
}
