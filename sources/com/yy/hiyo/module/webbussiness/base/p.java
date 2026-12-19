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
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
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

    public static final class b implements com.yy.appbase.abtest.l {
        final /* synthetic */ IJsEventCallback a;

        b(IJsEventCallback r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.abtest.l
        public void a(@Nullable JSONObject r3, int r4) {
            com.yy.base.logger.m.l("GetAbConfigJsEvent", "getAbConfig error: %d, json: %", new Object[]{Integer.valueOf(r4), r3});
            if (r3 != null) goto L8;
            BaseJsParam r5 = BaseJsParam.errorParam(-3, "abtest sdk 返回值为空，可能");
            IJsEventCallback r6 = this.a;
            if (r6 == null) goto L12;
            r6.callJs(r5);
            return;
        L12:
            return;
        L8:
            IJsEventCallback r7 = this.a;
            if (r7 == null) goto L13;
            r7.callJs(BaseJsParam.dataParam(r3.toString()));
            return;
        }
    }

    static {
        a = new a(null);
    }

    public p() {
    }

    public static /* synthetic */ void a(p r0, String r1, IJsEventCallback r2) {
        c(r0, r1, r2);
    }

    private final void b(String r3, IJsEventCallback r4) {
        com.yy.hiyo.module.webbussiness.base.a r5 = (com.yy.hiyo.module.webbussiness.base.a) com.yy.base.utils.json.a.j(r3, com.yy.hiyo.module.webbussiness.base.a.class);
        if (r5 != null) goto L9;
        BaseJsParam r6 = BaseJsParam.errorParam(-1, "paramJson is illegal");
        if (r4 == null) goto L16;
        r4.callJs(r6);
        return;
    L16:
        return;
    L9:
        if (TextUtils.isEmpty(r5.a()) == false) goto L14;
        BaseJsParam r7 = BaseJsParam.errorParam(-2, "layer id is empty");
        if (r4 == null) goto L17;
        r4.callJs(r7);
        return;
    L17:
        return;
    L14:
        com.yy.appbase.abtest.b.s().q(r5.a(), new b(r4));
    }

    private static final void c(p r1, String r2, IJsEventCallback r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$param");
        r1.b(r2, r3);
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NotNull IWebBusinessHandler r3, @NotNull final String r4, @Nullable final IJsEventCallback r5) {
        Intrinsics.checkNotNullParameter(r3, "webHandler");
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.PARAM);
        if (TextUtils.isEmpty(r4) == false) goto L8;
        com.yy.base.logger.m.d("GetAbConfigJsEvent", "param is empty", new Object[0]);
        if (r5 == null) goto L10;
        r5.callJs(BaseJsParam.errorParam(0, "paramJson is null"));
        return;
    L10:
        return;
    L8:
        com.yy.base.taskexecutor.u.q(new o(this, r4, r5));
    }

    @Override // com.yy.webservice.event.JsEvent
    @NotNull
    public JsMethod method() {
        JsMethod r0 = com.yy.appbase.web.c.G;
        Intrinsics.checkNotNullExpressionValue(r0, "getAbConfig");
        return r0;
    }
}
