package com.yy.hiyo.module.webbussiness.ui;

import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.utils.p1;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.BaseJsParam;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class q implements JsEvent, com.yy.framework.core.t {

    @Nullable
    private IJsEventCallback a;

    public q() {
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NotNull IWebBusinessHandler r4, @NotNull String r5, @Nullable IJsEventCallback r6) {
        Intrinsics.checkNotNullParameter(r4, "webHandler");
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.PARAM);
        com.yy.base.logger.m.l("OpenCreateChannelJsEvent", "jsCall param: " + r5, new Object[0]);
        Message r7 = Message.obtain();     // Catch: Exception -> L8
        boolean r8 = com.yy.base.utils.json.a.f(r5).optBoolean("isfamily");     // Catch: Exception -> L8
        com.yy.hiyo.channel.base.bean.create.a r0 = com.yy.hiyo.channel.base.bean.create.a.b("", com.yy.hiyo.channel.base.bean.create.a.b.h);     // Catch: Exception -> L8
        if (r8 == false) goto L6;
        r0.v = "hago.family";     // Catch: Exception -> L8
    L6:
        r7.what = com.yy.appbase.a.d.G;     // Catch: Exception -> L8
        r7.obj = r0;     // Catch: Exception -> L8
        com.yy.framework.core.v.r().v(r7);     // Catch: Exception -> L8
        com.yy.framework.core.z.i().p(com.yy.appbase.notify.a.x0, this);     // Catch: Exception -> L8
        this.a = r6;     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        com.yy.base.logger.m.e("OpenCreateChannelJsEvent", e);
    }

    @Override // com.yy.webservice.event.JsEvent
    @NotNull
    public JsMethod method() {
        JsMethod r0 = com.yy.appbase.web.j.u;
        Intrinsics.checkNotNullExpressionValue(r0, "openCreateChannel");
        return r0;
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable com.yy.framework.core.y r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.a == com.yy.appbase.notify.a.x0) goto L6;
        return;
    L6:
        if (this.a == null) goto L26;
        Object r4 = r3.b;
        String r0 = null;
        if (r4 != null) goto L10;
    L12:
        com.yy.appbase.notify.notifyobj.a r5 = null;
    L13:
        if (r5 == null) goto L16;
        r0 = r5.a();
    L16:
        if (p1.E(r0) == false) goto L20;
        IJsEventCallback r6 = this.a;
        if (r6 == null) goto L27;
        r6.callJs(BaseJsParam.errorParam(-1, "can not get channelId."));
        return;
    L27:
        return;
    L20:
        BaseJsParam r7 = BaseJsParam.builder().put(RemoteMessageConst.Notification.CHANNEL_ID, r0).build();
        IJsEventCallback r1 = this.a;
        if (r1 == null) goto L29;
        r1.callJs(r7);
        return;
    L29:
        return;
    L10:
        if ((r4 instanceof com.yy.appbase.notify.notifyobj.a) == false) goto L12;
        Intrinsics.f(r4, "null cannot be cast to non-null type com.yy.appbase.notify.notifyobj.ChannelCreateSuccessObj");
        r5 = (com.yy.appbase.notify.notifyobj.a) r4;
        goto L13
    }
}
