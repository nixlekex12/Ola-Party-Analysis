package com.yy.hiyo.module.webbussiness.ui;

import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.BaseJsParam;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class u implements JsEvent {
    public u() {
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NotNull IWebBusinessHandler r4, @NotNull String r5, @Nullable IJsEventCallback r6) {
        Intrinsics.checkNotNullParameter(r4, "webHandler");
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.PARAM);
        com.yy.base.logger.m.l("OpenFamilyRestrictionJsEvent", "jsCall param: " + r5, new Object[0]);
        JSONObject r7 = com.yy.base.utils.json.a.f(r5);
        String r8 = r7.optString("cid");
        if (TextUtils.isEmpty(r8) == false) goto L8;
        com.yy.base.logger.m.d("OpenFamilyRestrictionJsEvent", "openFamilyRestriction cid is empty", new Object[0]);
        if (r6 == null) goto L12;
        r6.callJs(BaseJsParam.errorParam(0, "cid is empty"));
        return;
    L12:
        return;
    L8:
        com.yy.framework.core.v.r().d(com.yy.appbase.a.d.r, r7.optInt("role", 1), -1, r8);
        if (r6 == null) goto L13;
        r6.callJs(BaseJsParam.successParam("success"));
        return;
    }

    @Override // com.yy.webservice.event.JsEvent
    @NotNull
    public JsMethod method() {
        JsMethod r0 = com.yy.appbase.web.j.Q;
        Intrinsics.checkNotNullExpressionValue(r0, "openFamilyRestriction");
        return r0;
    }
}
