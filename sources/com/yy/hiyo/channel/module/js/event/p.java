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
public final class p implements JsEvent {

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

    public p() {
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NotNull IWebBusinessHandler r3, @NotNull String r4, @Nullable IJsEventCallback r5) {
        Intrinsics.checkNotNullParameter(r3, "webHandler");
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.PARAM);
        com.yy.appbase.service.c0 r6 = ServiceManagerProxy.d();
        if (r6 == null) goto L7;
        com.yy.hiyo.channel.base.l r7 = (com.yy.hiyo.channel.base.l) r6.U(com.yy.hiyo.channel.base.l.class);
        if (r7 == null) goto L7;
        com.yy.hiyo.channel.base.service.j r8 = r7.T0();
    L9:
        if (r8 != null) goto L15;
        com.yy.base.logger.m.d("ChannelInfoJsEvent", "not in channel", new Object[0]);
        BaseJsParam r9 = BaseJsParam.errorParam(4, "not in channel");
        if (r5 == null) goto L22;
        r5.callJs(r9);
        return;
    L22:
        return;
    L15:
        if (r8.R2().yf().isVideoMode() == false) goto L18;
        Message r10 = new Message();
        r10.what = com.yy.hiyo.channel.cbase.d.i;
        r10.obj = r5;
        com.yy.framework.core.v.r().v(r10);
        return;
    L18:
        com.yy.base.logger.m.d("ChannelInfoJsEvent", "not in video", new Object[0]);
        BaseJsParam r11 = BaseJsParam.errorParam(4, "not in video");
        if (r5 == null) goto L23;
        r5.callJs(r11);
        return;
    L23:
        return;
    L7:
        r8 = null;
        goto L9
    }

    @Override // com.yy.webservice.event.JsEvent
    @NotNull
    public JsMethod method() {
        JsMethod r0 = com.yy.appbase.web.e.c;
        Intrinsics.checkNotNullExpressionValue(r0, "openPkInviteList");
        return r0;
    }
}
