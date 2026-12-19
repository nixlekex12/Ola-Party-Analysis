package com.yy.hiyo.module.webbussiness.base;

import com.hiyo.grace.components.dispatcher.DispatchType;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.http.GraceConfigManager;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.BaseJsParam;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class i implements JsEvent {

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

    public i() {
    }

    public static /* synthetic */ void a(i r0, String r1, IJsEventCallback r2) {
        e(r0, r1, r2);
    }

    public static /* synthetic */ void b(long r0, IJsEventCallback r2, String r3) {
        d(r0, r2, r3);
    }

    private final void c(String r5, final IJsEventCallback r6) {
        final long r0 = System.currentTimeMillis();
        com.hiyo.grace.components.dispatcher.config.a r7 = GraceConfigManager.INSTANCE.getNetDispatchConfig();
        int r2 = com.hiyo.grace.common.b.a.a("key_random_percent");
        if (r7 == null) goto L5;
        com.hiyo.grace.components.config.c r8 = r7.b();
    L6:
        final String r9 = f(r8, r2);
        com.yy.base.taskexecutor.u.W(new h(r0, r6, r9));
        return;
    L5:
        r8 = null;
        goto L6
    }

    private static final void d(long r0, IJsEventCallback r2, String r3) {
        Intrinsics.checkNotNullParameter(r3, "$resultJson");
        if (r2 == null) goto L6;
        r2.callJs(BaseJsParam.dataParam(r3));
        return;
    }

    private static final void e(i r1, String r2, IJsEventCallback r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$param");
        r1.c(r2, r3);
    }

    private final String f(com.hiyo.grace.components.config.c r10, int r11) {
        JSONObject r0 = com.yy.base.utils.json.a.e();
        if (r10 != null) goto L43;
        List<List<com.hiyo.grace.dispatcher.bean.a>> r12 = null;
    L9:
        if (r12 != null) goto L11;
    L14:
        boolean r3 = true;
    L15:
        if (r3 == true) goto L41;
        Iterator<List<com.hiyo.grace.dispatcher.bean.a>> r13 = r12.iterator();     // Catch: Exception -> L5
    L17:
        if (r13.hasNext() == false) goto L41;
        List<com.hiyo.grace.dispatcher.bean.a> r4 = r13.next();     // Catch: Exception -> L5
        if (r4 != null) goto L22;
    L25:
        boolean r5 = true;
    L26:
        if (r5 == true) goto L17;
        JSONObject r6 = com.yy.base.utils.json.a.e();     // Catch: Exception -> L5
        r6.put("main", ((com.hiyo.grace.dispatcher.bean.a) kotlin.collections.r.h0(r4)).b());     // Catch: Exception -> L5
        if (r4.size() <= 1) goto L33;
        JSONArray r7 = new JSONArray();     // Catch: Exception -> L5
        int r8 = r4.size();     // Catch: Exception -> L5
        int r9 = 1;
    L30:
        if (r9 >= r8) goto L32;
        r7.put(r4.get(r9).b());     // Catch: Exception -> L5
        r9 = r9 + 1;     // Catch: Exception -> L5
        goto L30
    L32:
        r6.put("backup", r7);     // Catch: Exception -> L5
    L33:
        Iterator<com.hiyo.grace.dispatcher.bean.a> r14 = r4.iterator();     // Catch: Exception -> L5
    L35:
        if (r14.hasNext() == false) goto L17;
        com.hiyo.grace.dispatcher.bean.a r15 = r14.next();     // Catch: Exception -> L5
        if (r0.has(r15.b()) == true) goto L35;
        r0.put(r15.b(), r6);     // Catch: Exception -> L5
        goto L35
    L22:
        if (r4.isEmpty() == true) goto L25;
        r5 = false;
    L5:
        e = move-exception;
        com.yy.base.logger.m.c("CdnDispatchJsEvent", "parseCdnJson error", e, new Object[0]);
    L41:
        String r16 = r0.toString();
        Intrinsics.checkNotNullExpressionValue(r16, "resultJson.toString()");
        return r16;
    L11:
        if (r12.isEmpty() == true) goto L14;
        r3 = false;
        goto L15
    L43:
        r12 = r10.j(DispatchType.GENERAL, r11, "CdnDispatchJsEvent");     // Catch: Exception -> L5
        goto L9
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NotNull IWebBusinessHandler r3, @NotNull final String r4, @Nullable final IJsEventCallback r5) {
        Intrinsics.checkNotNullParameter(r3, "webHandler");
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.PARAM);
        com.yy.base.logger.m.l("CdnDispatchJsEvent", "jsCall param: " + r4, new Object[0]);
        com.yy.base.taskexecutor.u.q(new g(this, r4, r5));
    }

    @Override // com.yy.webservice.event.JsEvent
    @NotNull
    public JsMethod method() {
        JsMethod r0 = com.yy.appbase.web.c.L;
        Intrinsics.checkNotNullExpressionValue(r0, "cdn");
        return r0;
    }
}
