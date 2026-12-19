package com.yy.hiyo.module.webbussiness.base;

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
public final class k implements JsEvent {

    @NotNull
    private final String a;

    public k() {
        this.a = "CheckAppUsagePermission";
    }

    public static /* synthetic */ void a(k r0, IJsEventCallback r1) {
        c(r0, r1);
    }

    private final void b(IJsEventCallback r4) {
        BaseJsParam.DataBuilder r0 = BaseJsParam.builder();
        r0.put("result", Boolean.valueOf(com.yy.base.utils.usagestat.a.a.a()));
        if (r4 == null) goto L6;
        r4.callJs(r0.build());
        return;
    }

    private static final void c(k r1, IJsEventCallback r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.b(r2);
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NotNull IWebBusinessHandler r2, @NotNull String r3, @Nullable final IJsEventCallback r4) {
        Intrinsics.checkNotNullParameter(r2, "webHandler");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.PARAM);
        com.yy.base.taskexecutor.u.q(new j(this, r4));
    }

    @Override // com.yy.webservice.event.JsEvent
    @NotNull
    public JsMethod method() {
        JsMethod r0 = com.yy.appbase.web.c.U;
        Intrinsics.checkNotNullExpressionValue(r0, "checkAppUsagePermission");
        return r0;
    }
}
