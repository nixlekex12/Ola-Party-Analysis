package com.yy.hiyo.module.webbussiness.base;

import android.content.Context;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.BaseJsParam;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class n0 implements JsEvent {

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

    public n0() {
    }

    public static /* synthetic */ void a(Context r0, IJsEventCallback r1) {
        b(r0, r1);
    }

    private static final void b(Context r2, IJsEventCallback r3) {
        if (com.yy.appbase.push.l.h() == false) goto L10;
        if (com.yy.base.utils.r0.a(r2) == false) goto L10;
        com.yy.framework.core.v.r().a(com.yy.hiyo.main.msg.a.w);
        BaseJsParam r4 = BaseJsParam.successParam("go hago notification setting successfully");
        if (r3 == null) goto L26;
    L8:
        r3.callJs(r4);
        return;
    L26:
        return;
    L10:
        if (com.yy.appbase.push.l.h() == true) goto L17;
        if (com.yy.base.utils.r0.a(r2) == true) goto L17;
        com.yy.base.utils.r0.b(r2);
        r4 = BaseJsParam.successParam("go notification permission setting successfully");
        if (r3 != null) goto L8;
        return;
    L17:
        if (com.yy.appbase.push.l.h() == true) goto L19;
    L23:
        r4 = BaseJsParam.codeParam(0, "the global notification is open");
        if (r3 != null) goto L8;
        return;
    L19:
        if (com.yy.base.utils.r0.a(r2) == true) goto L23;
        com.yy.base.utils.r0.b(r2);
        com.yy.appbase.push.e.c.d();
        r4 = BaseJsParam.successParam("go notification permission setting successfully");
        if (r3 != null) goto L8;
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NotNull IWebBusinessHandler r3, @NotNull String r4, @Nullable final IJsEventCallback r5) {
        Intrinsics.checkNotNullParameter(r3, "webHandler");
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.PARAM);
        com.yy.base.logger.m.l("OpenNotificationJsEvent", "param:" + r4, new Object[0]);
        final Context r6 = r3.getContext();
        if (r6 != null) goto L5;
        r6 = com.yy.base.g.b;
    L5:
        com.yy.base.taskexecutor.u.W(new m0(r6, r5));
    }

    @Override // com.yy.webservice.event.JsEvent
    @NotNull
    public JsMethod method() {
        JsMethod r0 = com.yy.appbase.web.c.Q;
        Intrinsics.checkNotNullExpressionValue(r0, "openNotification");
        return r0;
    }
}
