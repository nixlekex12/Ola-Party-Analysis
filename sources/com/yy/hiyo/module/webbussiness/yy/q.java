package com.yy.hiyo.module.webbussiness.yy;

import android.text.TextUtils;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.framework.core.v;
import com.yy.webservice.IJsTitleBarAction;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.BaseJsParam;
import com.yy.webservice.webwindow.titlebar.WebTitleButton;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;

/* JADX INFO: loaded from: classes8.dex */
public final class q implements JsEvent {
    public q() {
    }

    public static /* synthetic */ void a(View r0) {
        d(r0);
    }

    private final void b(IWebBusinessHandler r5, String r6, IJsEventCallback r7) {
        com.yy.base.logger.m.l("YYShowFeedbackIconJsEvent", "handleEvent " + r6, new Object[0]);     // Catch: JSONException -> L5
        c(com.yy.base.utils.json.a.f(r6).optBoolean("isShow", true), r5.getJsChangeTitleBarAction());     // Catch: JSONException -> L5
        return;
    L5:
        e = move-exception;
        com.yy.base.logger.m.d("YYShowFeedbackIconJsEvent", "handleEvent error " + e, new Object[0]);
        if (r7 == null) goto L12;
        r7.callJs(BaseJsParam.errorParam(0, "paramJson is null"));
        return;
    }

    private final void c(boolean r2, IJsTitleBarAction r3) {
        if (r2 == false) goto L6;
        WebTitleButton r4 = new WebTitleButton();
        r4.iconType = 1;
        r4.iconResId = R.drawable.icon_customer_feedback;
        r4.setOnClickListener(new p());
        if (r3 == null) goto L9;
        r3.addRightBtn(r4);
        return;
    L9:
        return;
    L6:
        if (r3 == null) goto L11;
        r3.removeRightBtn();
        return;
    }

    private static final void d(View r3) {
        v.r().c(com.yy.hiyo.main.msg.a.z, -1, 10);
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NotNull IWebBusinessHandler r2, @NotNull String r3, @Nullable IJsEventCallback r4) {
        Intrinsics.checkNotNullParameter(r2, "webHandler");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.PARAM);
        if (TextUtils.isEmpty(r3) == false) goto L7;
        if (r4 == null) goto L9;
        r4.callJs(BaseJsParam.errorParam(0, "paramJson is null"));
        return;
    L9:
        return;
    L7:
        b(r2, r3, r4);
    }

    @Override // com.yy.webservice.event.JsEvent
    @NotNull
    public JsMethod method() {
        JsMethod r0 = com.yy.appbase.web.m.j;
        Intrinsics.checkNotNullExpressionValue(r0, "showFeedbackIcon");
        return r0;
    }
}
