package com.yy.hiyo.module.webbussiness.base;

import android.os.Bundle;
import android.os.Message;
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
public final class f1 implements JsEvent {

    public static final class a implements com.yy.hiyo.wallet.base.feedback.a {
        final /* synthetic */ IJsEventCallback a;

        a(IJsEventCallback r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.wallet.base.feedback.a
        public void onError(int r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
            if (this.a == null) goto L6;
            BaseJsParam r4 = BaseJsParam.errorParam(r2, r3);
            this.a.callJs(r4);
            return;
        }

        @Override // com.yy.hiyo.wallet.base.feedback.a
        public void onSuccess() {
            if (this.a == null) goto L6;
            BaseJsParam r0 = BaseJsParam.successParam("submit success");
            this.a.callJs(r0);
            return;
        }
    }

    public f1() {
    }

    public static /* synthetic */ void a(f1 r0, IJsEventCallback r1, String r2) {
        b(r0, r1, r2);
    }

    private static final void b(f1 r1, IJsEventCallback r2, String r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$param");
        r1.c(r2, r3);
    }

    private final void c(IJsEventCallback r6, String r7) {
        String r0 = "";
        boolean r2 = true;
        JSONObject r8 = com.yy.base.utils.json.a.f(r7);     // Catch: Exception -> L14
        String r3 = r8.optString("feedbackContent");     // Catch: Exception -> L14
        Intrinsics.checkNotNullExpressionValue(r3, "jsonObject.optString(\"feedbackContent\")");     // Catch: Exception -> L14
        r2 = r8.optBoolean("isSilent");     // Catch: Exception -> L6
        int r9 = r8.optInt("type");     // Catch: Exception -> L6
    L9:
        if (TextUtils.isEmpty(r3) == false) goto L12;
        com.yy.base.logger.m.d(com.yy.appbase.extensions.b.a(this), "feedback content is empty.", new Object[0]);
        return;
    L12:
        Message r1 = new Message();
        Bundle r4 = new Bundle();
        r4.putString("feedback_content", r3);
        r4.putBoolean("feedback_silent", r2);
        r1.what = com.yy.framework.core.d.REPORT_FEEDBACK;
        r1.arg1 = r9;
        r1.setData(r4);
        r1.obj = new a(r6);
        com.yy.framework.core.v.r().v(r1);
        return;
    L6:
        r0 = r3;
    L7:
        com.yy.base.logger.m.d(com.yy.appbase.extensions.b.a(this), "parse json error", new Object[0]);
        r9 = 5;
        r3 = r0;
        goto L9
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NotNull IWebBusinessHandler r4, @NotNull final String r5, @Nullable final IJsEventCallback r6) {
        Intrinsics.checkNotNullParameter(r4, "webHandler");
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.PARAM);
        com.yy.base.logger.m.l(com.yy.appbase.extensions.b.a(this), "", new Object[0]);
        if (TextUtils.isEmpty(r5) == false) goto L8;
        com.yy.base.logger.m.d(com.yy.appbase.extensions.b.a(this), "param is empty.", new Object[0]);
        if (r6 == null) goto L10;
        r6.callJs(BaseJsParam.errorParam(-1, "paramJson is null"));
        return;
    L10:
        return;
    L8:
        com.yy.base.taskexecutor.u.q(new e1(this, r6, r5));
    }

    @Override // com.yy.webservice.event.JsEvent
    @NotNull
    public JsMethod method() {
        JsMethod r0 = com.yy.appbase.web.c.f886J;
        Intrinsics.checkNotNullExpressionValue(r0, "submitFeedback");
        return r0;
    }
}
