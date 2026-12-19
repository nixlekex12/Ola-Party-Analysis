package com.yy.hiyo.module.webbussiness.ui;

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
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class n0 implements JsEvent {
    public n0() {
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NotNull IWebBusinessHandler r13, @NotNull String r14, @Nullable IJsEventCallback r15) {
        Intrinsics.checkNotNullParameter(r13, "webHandler");
        Intrinsics.checkNotNullParameter(r14, RemoteMessageConst.MessageBody.PARAM);
        com.yy.base.logger.m.l("ShowShareActPanelJsEvent", "jsCall param: " + r14, new Object[0]);
        JSONObject r16 = com.yy.base.utils.json.a.f(r14);
        String r4 = r16.optString("cid");
        String r5 = r16.optString("actId");
        String r6 = r16.optString("name");
        String r8 = r16.optString("coverUrl");
        long r9 = r16.optLong("cuid");
        r16.optString("source");
        if (TextUtils.isEmpty(r4) == false) goto L5;
    L11:
        com.yy.base.logger.m.d("ShowShareActPanelJsEvent", "param error", new Object[0]);
        if (r15 == null) goto L16;
        r15.callJs(BaseJsParam.errorParam(0, "param error"));
        return;
    L16:
        return;
    L5:
        if (TextUtils.isEmpty(r5) == true) goto L11;
        com.yy.hiyo.cactivity.base.service.h r17 = ((com.yy.hiyo.cactivity.base.service.d) ServiceManagerProxy.getService(com.yy.hiyo.cactivity.base.service.d.class)).VG();
        Intrinsics.checkNotNullExpressionValue(r4, "cid");
        Intrinsics.checkNotNullExpressionValue(r5, "actId");
        Intrinsics.checkNotNullExpressionValue(r6, "name");
        Intrinsics.checkNotNullExpressionValue(r8, "coverUrl");
        r17.l(r4, r5, r6, r8, r9);
        com.yy.hiyo.cactivity.base.report.a.a.n("5", null);
        if (r15 == null) goto L15;
        r15.callJs(BaseJsParam.successParam("success"));
        return;
    }

    @Override // com.yy.webservice.event.JsEvent
    @NotNull
    public JsMethod method() {
        JsMethod r0 = com.yy.appbase.web.j.M;
        Intrinsics.checkNotNullExpressionValue(r0, "showShareActPanel");
        return r0;
    }
}
