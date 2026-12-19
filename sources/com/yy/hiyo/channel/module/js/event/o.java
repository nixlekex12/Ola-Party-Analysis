package com.yy.hiyo.channel.module.js.event;

import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.BaseJsParam;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class o implements JsEvent {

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

    public o() {
    }

    public static /* synthetic */ void a(String r0, IJsEventCallback r1) {
        b(r0, r1);
    }

    private static final void b(String r2, IJsEventCallback r3) {
        Intrinsics.checkNotNullParameter(r2, "$param");
        com.yy.hiyo.channel.base.bean.m r4 = (com.yy.hiyo.channel.base.bean.m) com.yy.base.utils.json.a.j(r2, com.yy.hiyo.channel.base.bean.m.class);
        Message r0 = new Message();
        r0.what = com.yy.hiyo.channel.b.E;
        r0.obj = r4;
        com.yy.framework.core.v.r().v(r0);
        if (r3 == null) goto L6;
        r3.callJs(BaseJsParam.successParam("success"));
        return;
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NotNull IWebBusinessHandler r3, @NotNull final String r4, @Nullable final IJsEventCallback r5) {
        Intrinsics.checkNotNullParameter(r3, "webHandler");
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.PARAM);
        com.yy.appbase.service.c0 r6 = ServiceManagerProxy.d();
        if (r6 == null) goto L7;
        com.yy.hiyo.channel.base.l r7 = (com.yy.hiyo.channel.base.l) r6.U(com.yy.hiyo.channel.base.l.class);
        if (r7 == null) goto L7;
        com.yy.hiyo.channel.base.service.j r8 = r7.T0();
    L9:
        if (r8 != null) goto L21;
        com.yy.base.logger.m.d("ChannelOpenEmjioPanelJsEvent", "不在频道中", new Object[0]);
        BaseJsParam r9 = BaseJsParam.errorParam(0, "not in channel now");
        if (r5 == null) goto L23;
        r5.callJs(r9);
        return;
    L23:
        return;
    L21:
        com.yy.base.taskexecutor.u.q(new n(r4, r5));     // Catch: Exception -> L16
        return;
    L16:
        e = move-exception;
        com.yy.base.logger.m.e("ChannelOpenEmjioPanelJsEvent", e);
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
        JsMethod r0 = com.yy.appbase.web.e.k;
        Intrinsics.checkNotNullExpressionValue(r0, "openEmjioPanel");
        return r0;
    }
}
