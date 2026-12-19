package com.yy.mobile.framework.revenuesdk.gift.trace;

import com.inmobi.unification.sdk.InitializationStatus;
import com.yy.mobile.framework.revenuesdk.baseapi.log.b;
import com.yy.mobile.framework.revenuesdk.baseapi.reporter.c;
import com.yy.mobile.framework.revenuesdk.gift.requestparam.g;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.j0;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class a {

    @NotNull
    public static final a a = null;

    static {
        a = new a();
    }

    private a() {
    }

    @JvmStatic
    public static final void a(@NotNull c r1) {
        Intrinsics.checkNotNullParameter(r1, "reportConfig");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void d(a r6, String r7, int r8, String r9, String r10, Map r11, int r12, Object r13) {
        if ((r12 & 16) == 0) goto L5;
        r11 = j0.h();
    L5:
        r6.c(r7, r8, r9, r10, r11);
    }

    public final void b(@NotNull g r6, @NotNull String r7, boolean r8, @NotNull String r9, boolean r10, boolean r11) {
        Intrinsics.checkNotNullParameter(r6, "<this>");
        Intrinsics.checkNotNullParameter(r7, "traceId");
        Intrinsics.checkNotNullParameter(r9, "lastMd5Hash");
    L17:
        e = move-exception;
        b.d("Revenue.GiftTraceReportHelper", "reportAllGiftRequest exception", e);
        return;
    L4:
        if (r7.length() != 0) goto L6;
        boolean r2 = true;
    L7:
        if (r2 == false) goto L10;
        b.h("Revenue.GiftTraceReportHelper", "reportAllGiftRequest fail: traceId is empty");     // Catch: Exception -> L17
        return;
    L10:
        com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.a r3 = new com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.a("event_all_gift");     // Catch: Exception -> L17
        r3.X(String.valueOf(r6.d));     // Catch: Exception -> L17
        JSONObject r4 = new JSONObject();     // Catch: JSONException -> L13 Exception -> L17
        r4.put("lastMd5Hash", r9);     // Catch: JSONException -> L13 Exception -> L17
        r4.put("forceUpdate", r8);     // Catch: JSONException -> L13 Exception -> L17
        r4.put("usedChannel", r6.b);     // Catch: JSONException -> L13 Exception -> L17
        r4.put("liveCategoryId", r6.j);     // Catch: JSONException -> L13 Exception -> L17
        r4.put("version", r6.n);     // Catch: JSONException -> L13 Exception -> L17
        r4.put("currencyType", r6.c);     // Catch: JSONException -> L13 Exception -> L17
        r4.put("useSdkCache", r10);     // Catch: JSONException -> L13 Exception -> L17
        r4.put("useOptimization", r11);     // Catch: JSONException -> L13 Exception -> L17
        r4.put("language", r6.p);     // Catch: JSONException -> L13 Exception -> L17
        String r12 = r4.toString();     // Catch: JSONException -> L13 Exception -> L17
        Intrinsics.checkNotNullExpressionValue(r12, "typeJson.toString()");     // Catch: JSONException -> L13 Exception -> L17
        r3.Q(r12);     // Catch: JSONException -> L13 Exception -> L17
    L15:
        com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.b.b.c().n("TRACE_FOR_ALL_GIFT", r7, r3);     // Catch: Exception -> L17
        return;
    L13:
        e = move-exception;
        b.d("Revenue.GiftTraceReportHelper", "reportAllGiftRequest parse json exception", e);     // Catch: Exception -> L17
        goto L15
    L6:
        r2 = false;
        goto L7
    }

    public final void c(@NotNull String r7, int r8, @Nullable String r9, @NotNull String r10, @NotNull Map<String, ? extends Object> r11) {
        Intrinsics.checkNotNullParameter(r7, "traceId");
        Intrinsics.checkNotNullParameter(r10, "dataSource");
        Intrinsics.checkNotNullParameter(r11, "ext");
        com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.a r12 = com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.b.b.c().k("TRACE_FOR_ALL_GIFT", r7);     // Catch: Exception -> L30
        if (r12 != null) goto L7;
        b.h("Revenue.GiftTraceReportHelper", "reportAllGiftResult fail: info is null");     // Catch: Exception -> L30
        return;
    L7:
        boolean r1 = true;
    L16:
        e = move-exception;
        b.d("Revenue.GiftTraceReportHelper", "reportAllGiftResult parse json exception", e);     // Catch: Exception -> L30
    L18:
        r12.E(System.currentTimeMillis() - r12.c());     // Catch: Exception -> L30
        if (r8 != 1) goto L21;
        r9 = InitializationStatus.SUCCESS;
    L28:
        r12.S(r9);     // Catch: Exception -> L30
        r12.T(String.valueOf(r8));     // Catch: Exception -> L30
        r12.F(r10);     // Catch: Exception -> L30
        com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.b.b.c().i(r12);     // Catch: Exception -> L30
        return;
    L21:
        if (r9 != null) goto L23;
    L26:
        if (r1 == false) goto L28;
        r9 = "Fail";
        goto L28
    L23:
        if (r9.length() == 0) goto L26;
        r1 = false;
        goto L26
    L9:
        if ((!r11.isEmpty()) == false) goto L18;
        JSONObject r2 = new JSONObject(r12.s());     // Catch: JSONException -> L16 Exception -> L30
        Iterator<Map.Entry<String, ? extends Object>> r13 = r11.entrySet().iterator();     // Catch: JSONException -> L16 Exception -> L30
    L12:
        if (r13.hasNext() == false) goto L14;
        Map.Entry<String, ? extends Object> r3 = r13.next();     // Catch: JSONException -> L16 Exception -> L30
        r2.put(r3.getKey(), r3.getValue());     // Catch: JSONException -> L16 Exception -> L30
        goto L12
    L14:
        String r14 = r2.toString();     // Catch: JSONException -> L16 Exception -> L30
        Intrinsics.checkNotNullExpressionValue(r14, "json.toString()");     // Catch: JSONException -> L16 Exception -> L30
        r12.Q(r14);     // Catch: JSONException -> L16 Exception -> L30
    L30:
        e = move-exception;
        b.d("Revenue.GiftTraceReportHelper", "reportAllGiftResult exception", e);
    }
}
