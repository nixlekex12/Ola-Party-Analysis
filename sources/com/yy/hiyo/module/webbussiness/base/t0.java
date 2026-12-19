package com.yy.hiyo.module.webbussiness.base;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class t0 implements JsEvent {

    @NotNull
    private final String a;

    public t0() {
        this.a = "RequestAppUsagePermission";
    }

    public static /* synthetic */ void a() {
        b();
    }

    private static final void b() {
        com.yy.base.utils.usagestat.a.a.c();
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NotNull IWebBusinessHandler r1, @NotNull String r2, @Nullable IJsEventCallback r3) {
        Intrinsics.checkNotNullParameter(r1, "webHandler");
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
        com.yy.base.taskexecutor.u.q(new s0());
    }

    @Override // com.yy.webservice.event.JsEvent
    @NotNull
    public JsMethod method() {
        JsMethod r0 = com.yy.appbase.web.c.V;
        Intrinsics.checkNotNullExpressionValue(r0, "requestAppUsagePermission");
        return r0;
    }
}
