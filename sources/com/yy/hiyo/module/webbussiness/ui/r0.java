package com.yy.hiyo.module.webbussiness.ui;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class r0 implements JsEvent {
    public r0() {
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NotNull IWebBusinessHandler r1, @NotNull String r2, @Nullable IJsEventCallback r3) {
        Intrinsics.checkNotNullParameter(r1, "webHandler");
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.a(com.yy.framework.core.a0.a0));
    }

    @Override // com.yy.webservice.event.JsEvent
    @NotNull
    public JsMethod method() {
        JsMethod r0 = com.yy.appbase.web.j.z;
        Intrinsics.checkNotNullExpressionValue(r0, "taskPageExit");
        return r0;
    }
}
