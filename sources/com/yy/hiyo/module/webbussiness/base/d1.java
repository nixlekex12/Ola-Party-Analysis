package com.yy.hiyo.module.webbussiness.base;

import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.BaseJsParam;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class d1 implements JsEvent {

    @NotNull
    private final com.google.gson.e a;

    public static final class a extends com.google.gson.reflect.a<HashMap<String, String>> {
        a() {
        }
    }

    public d1() {
        this.a = new com.google.gson.e();
    }

    public static /* synthetic */ void a(d1 r0, String r1) {
        b(r0, r1);
    }

    private static final void b(d1 r1, String r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$param");
        r1.c(r2);
    }

    private final void c(String r5) {
        JSONObject r6 = com.yy.base.utils.json.a.f(r5);     // Catch: Exception -> L7
        String r0 = r6.optString("eventId");     // Catch: Exception -> L7
        String r1 = r6.optString("functionId");     // Catch: Exception -> L7
        Object r7 = this.a.m(r6.optString("paramJsonMap"), new a().getType());     // Catch: Exception -> L7
        Intrinsics.checkNotNullExpressionValue(r7, "gson.fromJson(\n         …>() {}.type\n            )");     // Catch: Exception -> L7
        Map<String, String> r8 = (Map) r7;     // Catch: Exception -> L7
        com.yy.yylite.commonbase.hiido.a r2 = com.yy.yylite.commonbase.hiido.a.o().d(r0).p("function_id", r1);     // Catch: Exception -> L7
        if ((!r8.isEmpty()) == false) goto L5;
        r2.q(r8);     // Catch: Exception -> L7
    L5:
        com.yy.yylite.commonbase.hiido.i.O(r2);     // Catch: Exception -> L7
        return;
    L7:
        com.yy.base.logger.m.d(com.yy.appbase.extensions.b.a(this), "parse json error", new Object[0]);
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NotNull IWebBusinessHandler r4, @NotNull final String r5, @Nullable IJsEventCallback r6) {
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
        com.yy.base.taskexecutor.u.q(new c1(this, r5));
    }

    @Override // com.yy.webservice.event.JsEvent
    @NotNull
    public JsMethod method() {
        JsMethod r0 = com.yy.appbase.web.c.K;
        Intrinsics.checkNotNullExpressionValue(r0, "stat");
        return r0;
    }
}
