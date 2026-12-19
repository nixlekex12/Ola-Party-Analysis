package com.yy.hiyo.channel.module.js.event;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.channel.base.bean.w1;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.BaseJsParam;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class x implements JsEvent {

    @NotNull
    private final String a;

    @NotNull
    private final String b;

    public x() {
        this.a = "ChannelSitDownJsEvent";
        this.b = "voice_channel";
    }

    public static /* synthetic */ void a(x r0, IJsEventCallback r1, w1 r2) {
        b(r0, r1, r2);
    }

    private static final void b(x r3, IJsEventCallback r4, w1 r5) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (r5 != null) goto L5;
    L10:
        com.yy.base.logger.m.d(r3.a, "sit down failed.", new Object[0]);
        if (r4 == null) goto L16;
        BaseJsParam r6 = BaseJsParam.errorParam(6, "sit down failed.");
    L13:
        r4.callJs(r6);
        return;
    L16:
        return;
    L5:
        if (r5.b() < 0) goto L10;
        com.yy.base.logger.m.l(r3.a, "seat index: " + r5, new Object[0]);
        if (r4 == null) goto L15;
        r6 = BaseJsParam.successParam("sit down success");
        goto L13
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NotNull IWebBusinessHandler r3, @NotNull String r4, @Nullable final IJsEventCallback r5) {
        Intrinsics.checkNotNullParameter(r3, "webHandler");
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.PARAM);
        if (kotlin.text.h.C(r4) == false) goto L9;
        com.yy.base.logger.m.d(this.a, "invalid param.", new Object[0]);
        if (r5 == null) goto L34;
        r5.callJs(BaseJsParam.errorParam(0, "invalid param."));
        return;
    L34:
        return;
    L9:
        if (Intrinsics.c(com.yy.base.utils.json.a.f(r4).optString("source", ""), this.b) == true) goto L14;
        com.yy.base.logger.m.d(this.a, "not in voice channel.", new Object[0]);
        if (r5 == null) goto L35;
        r5.callJs(BaseJsParam.errorParam(2, "not in voice channel."));
        return;
    L35:
        return;
    L14:
        com.yy.hiyo.channel.base.service.j r6 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).T0();
        if (r6 != null) goto L21;
        com.yy.base.logger.m.d(this.a, "channel service invalid.", new Object[0]);
        if (r5 == null) goto L36;
        r5.callJs(BaseJsParam.errorParam(3, "channel service invalid."));
        return;
    L36:
        return;
    L21:
        if (r6.T2().W8() == false) goto L27;
        com.yy.base.logger.m.d(this.a, "already in seat.", new Object[0]);
        if (r5 == null) goto L37;
        r5.callJs(BaseJsParam.errorParam(4, "already in seat."));
        return;
    L37:
        return;
    L27:
        if (r6.T2().I2() == false) goto L32;
        com.yy.base.logger.m.d(this.a, "seat is full.", new Object[0]);
        if (r5 == null) goto L38;
        r5.callJs(BaseJsParam.errorParam(5, "seat is full."));
        return;
    L38:
        return;
    L32:
        r6.T2().zc(-1, new w(this, r5));
    }

    @Override // com.yy.webservice.event.JsEvent
    @NotNull
    public JsMethod method() {
        JsMethod r0 = com.yy.appbase.web.e.e;
        Intrinsics.checkNotNullExpressionValue(r0, "sitDown");
        return r0;
    }
}
