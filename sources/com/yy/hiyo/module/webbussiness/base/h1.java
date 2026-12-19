package com.yy.hiyo.module.webbussiness.base;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.thirdreport.ThirdTrackEvent;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.data.AfAndFirebaseStatConfig;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class h1 implements JsEvent {

    @NotNull
    private final String a;

    public h1() {
        this.a = "TrackReportEvent";
    }

    public static /* synthetic */ void a(String r0, h1 r1) {
        b(r0, r1);
    }

    private static final void b(String r9, h1 r10) {
        Intrinsics.checkNotNullParameter(r9, "$param");
        Intrinsics.checkNotNullParameter(r10, "this$0");
        JSONObject r3 = com.yy.base.utils.json.a.f(r9);     // Catch: Exception -> L26
        String r4 = r3.optString("function_id", "");     // Catch: Exception -> L26
        Intrinsics.checkNotNullExpressionValue(r4, "functionId");     // Catch: Exception -> L26
        boolean r6 = true;
        if (r4.length() <= 0) goto L6;
        boolean r5 = true;
    L7:
        if (r5 == false) goto L24;
        com.yy.appbase.unifyconfig.config.a r11 = UnifyConfig.INSTANCE.getConfigData(BssCode.AF_FIREBASE_STAT_CONFIG);     // Catch: Exception -> L26
        if ((r11 instanceof AfAndFirebaseStatConfig) == false) goto L35;
        List<AfAndFirebaseStatConfig.b> r12 = ((AfAndFirebaseStatConfig) r11).a(r4);     // Catch: Exception -> L26
        if (r12 != null) goto L13;
    L16:
        if (r6 == true) goto L36;
        HashMap r13 = new HashMap();     // Catch: Exception -> L26
        Iterator<String> r7 = r3.keys();     // Catch: Exception -> L26
    L19:
        if (r7.hasNext() == false) goto L23;
        String r8 = r7.next();     // Catch: Exception -> L26
        if (Intrinsics.c(r8, "function_id") == true) goto L19;
        Intrinsics.checkNotNullExpressionValue(r8, "key");     // Catch: Exception -> L26
        String r14 = r3.optString(r8, "");     // Catch: Exception -> L26
        Intrinsics.checkNotNullExpressionValue(r14, "json.optString(key, \"\")");     // Catch: Exception -> L26
        r13.put(r8, r14);     // Catch: Exception -> L26
        goto L19
    L23:
        com.yy.appbase.thirdreport.h.a.f(new ThirdTrackEvent(r4, r13));     // Catch: Exception -> L26
        return;
    L36:
        return;
    L13:
        if (r12.isEmpty() == true) goto L16;
        r6 = false;
        goto L16
    L35:
        return;
    L24:
        com.yy.base.logger.m.w(r10.a, "jsCall ignore, no functionId json: " + r9, new Object[0]);     // Catch: Exception -> L26
        return;
    L6:
        r5 = false;
    L26:
        e = move-exception;
        com.yy.base.logger.m.c(r10.a, "jsCall error", e, new Object[0]);
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NotNull IWebBusinessHandler r1, @NotNull final String r2, @Nullable IJsEventCallback r3) {
        Intrinsics.checkNotNullParameter(r1, "webHandler");
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
        com.yy.base.taskexecutor.u.q(new g1(r2, this));
    }

    @Override // com.yy.webservice.event.JsEvent
    @NotNull
    public JsMethod method() {
        JsMethod r0 = com.yy.appbase.web.c.N;
        Intrinsics.checkNotNullExpressionValue(r0, "trackReport");
        return r0;
    }
}
