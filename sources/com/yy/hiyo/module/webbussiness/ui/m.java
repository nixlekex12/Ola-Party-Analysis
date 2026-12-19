package com.yy.hiyo.module.webbussiness.ui;

import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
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
public final class m implements JsEvent {
    public m() {
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NotNull IWebBusinessHandler r5, @NotNull String r6, @Nullable IJsEventCallback r7) {
        Intrinsics.checkNotNullParameter(r5, "webHandler");
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.MessageBody.PARAM);
        int r1 = 0;
        com.yy.base.logger.m.l("OpenChannelCategoryJsEvent", "jsCall param: " + r6, new Object[0]);
        String r8 = com.yy.base.utils.json.a.f(r6).optString("cid");
        if (TextUtils.isEmpty(r8) == false) goto L9;
        com.yy.base.logger.m.d("OpenChannelCategoryJsEvent", "OpenChannelCategoryJsEvent cid is empty", new Object[0]);
        if (r7 == null) goto L23;
        r7.callJs(BaseJsParam.errorParam(0, "cid is empty"));
        return;
    L23:
        return;
    L9:
        if (((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(r8).t3().S1() == true) goto L14;
        com.yy.base.logger.m.d("OpenChannelCategoryJsEvent", "openChannelProfileEdit is not owner", new Object[0]);
        if (r7 == null) goto L24;
        r7.callJs(BaseJsParam.errorParam(0, "is not owner"));
        return;
    L24:
        return;
    L14:
        ChannelDetailInfo r0 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(r8).x().a1();
        if (r0 == null) goto L19;
        ChannelInfo r2 = r0.baseInfo;
        if (r2 == null) goto L19;
        r1 = r2.secondType;
    L19:
        Message r3 = Message.obtain();
        r3.what = com.yy.appbase.a.d.m0;
        Bundle r4 = new Bundle();
        r4.putString("cid", r8);
        r4.putInt("type", r1);
        r3.setData(r4);
        com.yy.framework.core.v.r().v(r3);
        if (r7 == null) goto L25;
        r7.callJs(BaseJsParam.successParam("success"));
        return;
    }

    @Override // com.yy.webservice.event.JsEvent
    @NotNull
    public JsMethod method() {
        JsMethod r0 = com.yy.appbase.web.j.G;
        Intrinsics.checkNotNullExpressionValue(r0, "openChannelCategory");
        return r0;
    }
}
