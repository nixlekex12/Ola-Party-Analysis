package com.yy.hiyo.channel.module.js.event;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.channel.base.bean.ChannelUser;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.BaseJsParam;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class l implements JsEvent {

    @NotNull
    public static final a a = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        a = new a(null);
    }

    public l() {
    }

    public static /* synthetic */ void a(l r0, com.yy.hiyo.channel.base.service.j r1, IJsEventCallback r2) {
        c(r0, r1, r2);
    }

    private final void b(com.yy.hiyo.channel.base.service.j r4, IJsEventCallback r5) {
        List<ChannelUser> r6 = r4.t3().L2(10);
        ArrayList r0 = new ArrayList();
        if (r6 == null) goto L8;
        Iterator<T> r7 = r6.iterator();
    L6:
        if (r7.hasNext() == false) goto L8;
        r0.add(Long.valueOf(((ChannelUser) r7.next()).uid));
    L8:
        BaseJsParam r8 = BaseJsParam.dataParam(com.yy.base.utils.json.a.o(r0));
        com.yy.base.logger.m.l("ChannelManagerJsEvent", "result: %s", new Object[]{r8});
        if (r5 == null) goto L13;
        r5.callJs(r8);
        return;
    }

    private static final void c(l r1, com.yy.hiyo.channel.base.service.j r2, IJsEventCallback r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.b(r2, r3);
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NotNull IWebBusinessHandler r3, @NotNull String r4, @Nullable final IJsEventCallback r5) {
        Intrinsics.checkNotNullParameter(r3, "webHandler");
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.PARAM);
        com.yy.appbase.service.c0 r6 = ServiceManagerProxy.d();
        if (r6 == null) goto L7;
        com.yy.hiyo.channel.base.l r7 = (com.yy.hiyo.channel.base.l) r6.U(com.yy.hiyo.channel.base.l.class);
        if (r7 == null) goto L7;
        final com.yy.hiyo.channel.base.service.j r8 = r7.T0();
    L9:
        if (r8 != null) goto L21;
        com.yy.base.logger.m.d("ChannelManagerJsEvent", "不在频道中", new Object[0]);
        BaseJsParam r9 = BaseJsParam.errorParam(0, "not in channel now");
        if (r5 == null) goto L23;
        r5.callJs(r9);
        return;
    L23:
        return;
    L21:
        com.yy.base.taskexecutor.u.q(new k(this, r8, r5));     // Catch: Exception -> L16
        return;
    L16:
        e = move-exception;
        com.yy.base.logger.m.e("ChannelManagerJsEvent", e);
        BaseJsParam r10 = BaseJsParam.errorParam(-1, e.getMessage());
        if (r5 == null) goto L24;
        r5.callJs(r10);
        return;
    L24:
        return;
    L7:
        r8 = null;
        goto L9
    }

    @Override // com.yy.webservice.event.JsEvent
    @NotNull
    public JsMethod method() {
        JsMethod r0 = com.yy.appbase.web.e.s;
        Intrinsics.checkNotNullExpressionValue(r0, "getCurChannelMaster");
        return r0;
    }
}
