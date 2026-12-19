package com.yy.hiyo.module.webbussiness.ui;

import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.BaseJsParam;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements JsEvent {
    public a() {
    }

    private final void a() {
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.b;
        com.yy.framework.core.v.r().v(r0);
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NotNull IWebBusinessHandler r2, @NotNull String r3, @Nullable IJsEventCallback r4) {
        Intrinsics.checkNotNullParameter(r2, "webHandler");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.PARAM);
        a();
        if (r4 == null) goto L6;
        r4.callJs(BaseJsParam.successParam("close recharge dialog successfully"));
        return;
    }

    @Override // com.yy.webservice.event.JsEvent
    @NotNull
    public JsMethod method() {
        JsMethod r0 = com.yy.appbase.web.j.p;
        Intrinsics.checkNotNullExpressionValue(r0, "closeRechargeDialog");
        return r0;
    }
}
