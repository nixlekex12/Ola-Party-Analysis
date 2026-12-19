package com.yy.hiyo.channel.module.js.event;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.channel.base.service.m1;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.BaseJsParam;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class i implements JsEvent {
    public i() {
    }

    public static /* synthetic */ void a(IJsEventCallback r0, Throwable r1) {
        h(r0, r1);
    }

    public static /* synthetic */ void b(ChannelCreateAndInviteParam r0) {
        i(r0);
    }

    public static /* synthetic */ ChannelCreateAndInviteParam c(String r0) {
        return f(r0);
    }

    public static /* synthetic */ void d(Throwable r0) {
        j(r0);
    }

    public static /* synthetic */ void e(IJsEventCallback r0, ChannelCreateAndInviteParam r1) {
        g(r0, r1);
    }

    private static final ChannelCreateAndInviteParam f(String r1) {
        Intrinsics.checkNotNullExpressionValue(r1, "input");
        if (r1.length() <= 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L10;
        return (ChannelCreateAndInviteParam) com.yy.base.utils.json.a.j(r1, ChannelCreateAndInviteParam.class);
    L10:
        throw new IllegalStateException("Check failed.".toString());
    L5:
        r0 = false;
        goto L6
    }

    private static final void g(IJsEventCallback r4, ChannelCreateAndInviteParam r5) {
        if (r5 == null) goto L8;
        ((m1) ServiceManagerProxy.getService(m1.class)).p6(r5.getGid(), r5.getInviteeUid(), true);
        if (r4 == null) goto L9;
        r4.callJs(BaseJsParam.successParam(""));
        return;
    L9:
        return;
    L8:
        throw new IllegalStateException("Required value was null.".toString());
    }

    private static final void h(IJsEventCallback r1, Throwable r2) {
        if (r1 == null) goto L5;
        r1.callJs(BaseJsParam.errorParam(1, r2.getMessage()));
        return;
    }

    private static final void i(ChannelCreateAndInviteParam r2) {
        com.yy.base.logger.m.l("ChannelCreateAndInviteE", "jsCall success", new Object[0]);
    }

    private static final void j(Throwable r2) {
        com.yy.base.logger.m.l("ChannelCreateAndInviteE", "jsCall onError " + r2, new Object[0]);
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NotNull IWebBusinessHandler r2, @NotNull String r3, @Nullable final IJsEventCallback r4) {
        Intrinsics.checkNotNullParameter(r2, "webHandler");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.PARAM);
        com.yy.base.taskexecutor.job.a.e(r3).j().f(new d()).i().c(new e(r4)).b(new f(r4)).c(new g()).b(new h()).g();
    }

    @Override // com.yy.webservice.event.JsEvent
    @NotNull
    public JsMethod method() {
        JsMethod r0 = com.yy.appbase.web.e.t;
        Intrinsics.checkNotNullExpressionValue(r0, "createAndInvite");
        return r0;
    }
}
