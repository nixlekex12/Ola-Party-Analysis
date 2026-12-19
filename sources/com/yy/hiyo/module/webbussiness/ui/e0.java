package com.yy.hiyo.module.webbussiness.ui;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.BaseJsParam;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class e0 implements JsEvent {
    public e0() {
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NotNull IWebBusinessHandler r2, @NotNull String r3, @Nullable IJsEventCallback r4) {
        Intrinsics.checkNotNullParameter(r2, "webHandler");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.PARAM);
        com.yy.base.logger.m.l("PvpVoucherChangeEvent", "jsCall", new Object[0]);
        BaseJsParam r5 = BaseJsParam.successParam("success");
        if (r4 == null) goto L5;
        r4.callJs(r5);
    L5:
        com.yy.framework.core.v.r().a(com.yy.appbase.a.d.d);
        com.yy.framework.core.v.r().a(com.yy.appbase.a.q.b);
    }

    @Override // com.yy.webservice.event.JsEvent
    @NotNull
    public JsMethod method() {
        JsMethod r0 = com.yy.appbase.web.j.P;
        Intrinsics.checkNotNullExpressionValue(r0, "onPvpVoucherChange");
        return r0;
    }
}
