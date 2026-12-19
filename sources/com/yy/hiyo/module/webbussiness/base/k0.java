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
public final class k0 implements JsEvent {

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

    public k0() {
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NotNull IWebBusinessHandler r3, @NotNull String r4, @Nullable IJsEventCallback r5) {
        Intrinsics.checkNotNullParameter(r3, "webHandler");
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.PARAM);
        com.yy.base.logger.m.l("NotificationCheckJsEvent", "param:" + r4, new Object[0]);
        Context r6 = r3.getContext();
        if (r6 != null) goto L5;
        r6 = com.yy.base.g.b;
    L5:
        BaseJsParam r7 = BaseJsParam.builder().put("hagoNotification", Boolean.valueOf(!com.yy.appbase.push.l.h())).put("systemNotification", Boolean.valueOf(com.yy.base.utils.r0.a(r6))).build();
        if (r5 == null) goto L9;
        r5.callJs(r7);
        return;
    }

    @Override // com.yy.webservice.event.JsEvent
    @NotNull
    public JsMethod method() {
        JsMethod r0 = com.yy.appbase.web.c.P;
        Intrinsics.checkNotNullExpressionValue(r0, "notificationCheck");
        return r0;
    }
}
