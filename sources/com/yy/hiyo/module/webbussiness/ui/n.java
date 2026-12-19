package com.yy.hiyo.module.webbussiness.ui;

import android.os.Message;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.BaseJsParam;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class n implements JsEvent {
    public n() {
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NotNull IWebBusinessHandler r4, @NotNull String r5, @Nullable IJsEventCallback r6) {
        Intrinsics.checkNotNullParameter(r4, "webHandler");
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.PARAM);
        com.yy.base.logger.m.l("OpenChannelProfileEditJsEvent", "jsCall param: " + r5, new Object[0]);
        String r7 = com.yy.base.utils.json.a.f(r5).optString("cid");
        if (TextUtils.isEmpty(r7) == false) goto L9;
        com.yy.base.logger.m.d("OpenChannelProfileEditJsEvent", "openChannelProfileEdit cid is empty", new Object[0]);
        if (r6 == null) goto L18;
        r6.callJs(BaseJsParam.errorParam(0, "cid is empty"));
        return;
    L18:
        return;
    L9:
        if (((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(r7).t3().S1() == true) goto L14;
        com.yy.base.logger.m.d("OpenChannelProfileEditJsEvent", "openChannelProfileEdit is not owner", new Object[0]);
        if (r6 == null) goto L19;
        r6.callJs(BaseJsParam.errorParam(0, "is not owner"));
        return;
    L19:
        return;
    L14:
        Message r8 = Message.obtain();
        r8.what = com.yy.appbase.a.d.a0;
        r8.obj = r7;
        com.yy.framework.core.v.r().v(r8);
        if (r6 == null) goto L20;
        r6.callJs(BaseJsParam.successParam("success"));
        return;
    }

    @Override // com.yy.webservice.event.JsEvent
    @NotNull
    public JsMethod method() {
        JsMethod r0 = com.yy.appbase.web.j.F;
        Intrinsics.checkNotNullExpressionValue(r0, "openChannelProfileEdit");
        return r0;
    }
}
