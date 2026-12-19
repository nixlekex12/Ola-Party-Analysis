package com.yy.hiyo.module.webbussiness.base;

import android.text.TextUtils;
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
public final class r0 implements JsEvent {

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

    public r0() {
    }

    public static /* synthetic */ void a(r0 r0, String r1, IJsEventCallback r2) {
        b(r0, r1, r2);
    }

    private static final void b(r0 r1, String r2, IJsEventCallback r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$param");
        r1.c(r2, r3);
    }

    private final void c(String r2, IJsEventCallback r3) {
        com.yy.hiyo.module.webbussiness.base.a r4 = (com.yy.hiyo.module.webbussiness.base.a) com.yy.base.utils.json.a.j(r2, com.yy.hiyo.module.webbussiness.base.a.class);
        if (r4 != null) goto L9;
        BaseJsParam r5 = BaseJsParam.errorParam(-1, "paramJson is illegal");
        if (r3 == null) goto L16;
        r3.callJs(r5);
        return;
    L16:
        return;
    L9:
        if (TextUtils.isEmpty(r4.a()) == false) goto L14;
        BaseJsParam r6 = BaseJsParam.errorParam(-2, "layer id is empty");
        if (r3 == null) goto L17;
        r3.callJs(r6);
        return;
    L17:
        return;
    L14:
        com.yy.appbase.abtest.b.s().x(r4.a());
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NotNull IWebBusinessHandler r3, @NotNull final String r4, @Nullable final IJsEventCallback r5) {
        Intrinsics.checkNotNullParameter(r3, "webHandler");
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.PARAM);
        if (TextUtils.isEmpty(r4) == false) goto L8;
        com.yy.base.logger.m.d("ReportAbJsEvent", "param is empty", new Object[0]);
        if (r5 == null) goto L10;
        r5.callJs(BaseJsParam.errorParam(0, "paramJson is null"));
        return;
    L10:
        return;
    L8:
        com.yy.base.taskexecutor.u.q(new q0(this, r4, r5));
    }

    @Override // com.yy.webservice.event.JsEvent
    @NotNull
    public JsMethod method() {
        JsMethod r0 = com.yy.appbase.web.c.H;
        Intrinsics.checkNotNullExpressionValue(r0, "reportAb");
        return r0;
    }
}
