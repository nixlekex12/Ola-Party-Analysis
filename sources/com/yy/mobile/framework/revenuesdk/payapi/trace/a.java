package com.yy.mobile.framework.revenuesdk.payapi.trace;

import com.inmobi.unification.sdk.InitializationStatus;
import com.yy.mobile.framework.revenuesdk.baseapi.RevenuePurchaseState;
import com.yy.mobile.framework.revenuesdk.baseapi.c;
import com.yy.mobile.framework.revenuesdk.baseapi.log.b;
import com.yy.mobile.framework.revenuesdk.payapi.PayType;
import com.yy.mobile.framework.revenuesdk.payapi.bean.PurchaseInfo;
import com.yy.mobile.framework.revenuesdk.payapi.bean.j;
import com.yy.mobile.framework.revenuesdk.payapi.callbackresult.e;
import com.yy.mobile.framework.revenuesdk.payapi.callbackresult.f;
import com.yy.mobile.framework.revenuesdk.payapi.request.h;
import com.yy.mobile.framework.revenuesdk.payapi.request.k;
import com.yy.mobile.framework.revenuesdk.payapi.request.l;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class a {

    @NotNull
    public static final a a = null;

    /* JADX INFO: renamed from: com.yy.mobile.framework.revenuesdk.payapi.trace.a$a, reason: collision with other inner class name */
    @Metadata
    public static final class C2669a implements com.yy.mobile.framework.revenuesdk.baseapi.a<j> {
        final /* synthetic */ com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.a a;
        final /* synthetic */ k b;

        C2669a(com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.a r1, k r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.mobile.framework.revenuesdk.baseapi.a
        public /* bridge */ /* synthetic */ void a(j r1, c r2) {
            e(r1, r2);
        }

        @Override // com.yy.mobile.framework.revenuesdk.baseapi.a
        public void b(int r2, @Nullable String r3, @Nullable c r4) {
            b.h("Revenue.TraceReportHelper", "Get orderId fail: " + r2 + ' ' + r3);
        }

        public void e(@Nullable j r3, @Nullable c r4) {
            StringBuilder r5 = new StringBuilder();
            r5.append("Get orderId success: ");
            String r0 = null;
            if (r3 == null) goto L5;
            String r1 = r3.b;
        L6:
            r5.append(r1);
            b.b("Revenue.TraceReportHelper", r5.toString());
            com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.a r6 = this.a;
            if (r3 == null) goto L9;
            r0 = r3.b;
        L9:
            if (r0 != null) goto L11;
            r0 = "";
        L11:
            r6.I(r0);
            com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.b.b.c().n("TRACE_FOR_PAY_TOKEN", this.b.p(), this.a);
            return;
        L5:
            r1 = null;
            goto L6
        }
    }

    static {
        a = new a();
    }

    private a() {
    }

    public final void a(@NotNull h r5) {
        Intrinsics.checkNotNullParameter(r5, "<this>");
    L12:
        e = move-exception;
        b.d("Revenue.TraceReportHelper", "List request fail", e);
        return;
    L4:
        if (r5.p().length() != 0) goto L6;
        boolean r1 = true;
    L7:
        if (r1 == false) goto L10;
        b.h("Revenue.TraceReportHelper", "List request fail: traceId is empty");     // Catch: Exception -> L12
        return;
    L10:
        com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.a r2 = new com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.a("1003");     // Catch: Exception -> L12
        r2.V(r5.p());     // Catch: Exception -> L12
        r2.X(String.valueOf(r5.q()));     // Catch: Exception -> L12
        com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.b.b.c().n("TRACE_FOR_LIST", r5.p(), r2);     // Catch: Exception -> L12
        return;
    L6:
        r1 = false;
        goto L7
    }

    public final void b(@Nullable com.yy.mobile.framework.revenuesdk.baseapi.deliver.a r4, boolean r5, int r6) {
        com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.a r0 = new com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.a("event_ship_balance_result");     // Catch: Exception -> L10
        if (r4 == null) goto L5;
        r0.X(String.valueOf(r4.e()));     // Catch: Exception -> L10
        r0.K(r4.c());     // Catch: Exception -> L10
        r0.V(r4.d());     // Catch: Exception -> L10
        r0.I(r4.a());     // Catch: Exception -> L10
        r0.M(r4.b());     // Catch: Exception -> L10
    L5:
        if (r5 == false) goto L7;
        String r7 = InitializationStatus.SUCCESS;
    L8:
        r0.S(r7);     // Catch: Exception -> L10
        r0.T(String.valueOf(r6));     // Catch: Exception -> L10
        com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.b.b.c().i(r0);     // Catch: Exception -> L10
        return;
    L7:
        r7 = "Fail";
    L10:
        e = move-exception;
        b.d("Revenue.TraceReportHelper", "Deliver result fail", e);
    }

    public final void c(@Nullable l r9, @Nullable f r10, int r11, @Nullable String r12) {
        if (r9 != null) goto L47;
    L6:
        String r13 = "";
    L8:
        if (r13.length() != 0) goto L10;
        boolean r1 = true;
    L11:
        if (r1 == false) goto L14;
        b.e("Revenue.TraceReportHelper", "List request result fail: traceId is empty", new Object[0]);     // Catch: Exception -> L44
        return;
    L14:
        com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.a r14 = com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.b.b.c().k("TRACE_FOR_LIST", r13);     // Catch: Exception -> L44
        if (r14 != null) goto L17;
        return;
    L17:
        if (r14.m().length() <= 0) goto L19;
        boolean r2 = true;
    L20:
        if (r2 == false) goto L54;
        r14.E(System.currentTimeMillis() - r14.c());     // Catch: Exception -> L44
        JSONArray r3 = new JSONArray();     // Catch: Exception -> L44
        if (r10 == null) goto L37;
        List<com.yy.mobile.framework.revenuesdk.payapi.bean.h> r15 = r10.a();     // Catch: Exception -> L44
        if (r15 == null) goto L37;
        Iterator<com.yy.mobile.framework.revenuesdk.payapi.bean.h> r16 = r15.iterator();     // Catch: Exception -> L44
    L27:
        if (r16.hasNext() == false) goto L37;
        com.yy.mobile.framework.revenuesdk.payapi.bean.h r4 = r16.next();     // Catch: Exception -> L44
        String r5 = r4.A;     // Catch: Exception -> L44
        if (r5 != null) goto L31;
    L34:
        boolean r6 = true;
    L35:
        if (r6 == true) goto L27;
        JSONObject r7 = new JSONObject();     // Catch: Exception -> L44
        r7.put("prodId", r4.A);     // Catch: Exception -> L44
        r3.put(r7);     // Catch: Exception -> L44
        goto L27
    L31:
        if (r5.length() == 0) goto L34;
        r6 = false;
    L37:
        String r17 = r3.toString();     // Catch: Exception -> L44
        Intrinsics.checkNotNullExpressionValue(r17, "arr.toString()");     // Catch: Exception -> L44
        r14.Q(r17);     // Catch: Exception -> L44
        r14.T(String.valueOf(r11));     // Catch: Exception -> L44
        if (r11 != 1) goto L40;
        r12 = InitializationStatus.SUCCESS;
    L42:
        r14.S(r12);     // Catch: Exception -> L44
        com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.b.b.c().i(r14);     // Catch: Exception -> L44
        return;
    L40:
        if (r12 != null) goto L42;
        r12 = "Fail";
        goto L42
    L54:
        return;
    L19:
        r2 = false;
        goto L20
    L10:
        r1 = false;
        goto L11
    L47:
        r13 = r9.p();     // Catch: Exception -> L44
        if (r13 != null) goto L8;
    L44:
        e = move-exception;
        b.d("Revenue.TraceReportHelper", "List request result fail", e);
    }

    public final void d(@Nullable com.yy.mobile.framework.revenuesdk.payapi.request.a r8, @NotNull e r9, int r10, @Nullable String r11) {
        Intrinsics.checkNotNullParameter(r9, "orderResult");
        if (r8 != null) goto L26;
    L6:
        String r12 = "";
    L8:
        if (r12.length() != 0) goto L10;
        boolean r1 = true;
    L11:
        if (r1 == false) goto L14;
        b.e("Revenue.TraceReportHelper", "Order result fail: traceId is empty", new Object[0]);     // Catch: Exception -> L23
        return;
    L14:
        com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.b.a r2 = com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.b.b;     // Catch: Exception -> L23
        com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.a r13 = r2.c().k("TRACE_FOR_ORDER", r12);     // Catch: Exception -> L23
        if (r13 == null) goto L27;
        r13.E(System.currentTimeMillis() - r13.c());     // Catch: Exception -> L23
        String r3 = r9.b();     // Catch: Exception -> L23
        Intrinsics.checkNotNullExpressionValue(r3, "orderResult.orderId");     // Catch: Exception -> L23
        r13.I(r3);     // Catch: Exception -> L23
        String r14 = r9.c();     // Catch: Exception -> L23
        Intrinsics.checkNotNullExpressionValue(r14, "orderResult.payUrl");     // Catch: Exception -> L23
        r13.Y(r14);     // Catch: Exception -> L23
        if (r10 != 1) goto L19;
        r11 = InitializationStatus.SUCCESS;
    L21:
        r13.S(r11);     // Catch: Exception -> L23
        r13.T(String.valueOf(r10));     // Catch: Exception -> L23
        r2.c().i(r13);     // Catch: Exception -> L23
        return;
    L19:
        if (r11 != null) goto L21;
        r11 = "Fail";
        goto L21
    L27:
        return;
    L10:
        r1 = false;
        goto L11
    L26:
        r12 = r8.p();     // Catch: Exception -> L23
        if (r12 != null) goto L8;
    L23:
        e = move-exception;
        b.d("Revenue.TraceReportHelper", "Order result fail", e);
    }

    public final void e(@Nullable com.yy.mobile.framework.revenuesdk.payapi.request.a r8, int r9, @Nullable String r10) {
        if (r8 != null) goto L30;
    L9:
        String r11 = "";
    L11:
        if (r11.length() != 0) goto L13;
        boolean r2 = true;
    L14:
        if (r2 == false) goto L17;
        b.e("Revenue.TraceReportHelper", "Pay page result fail: traceId is empty", new Object[0]);     // Catch: Exception -> L7
        return;
    L17:
        com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.b.a r3 = com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.b.b;     // Catch: Exception -> L7
        com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.a r12 = r3.c().k("TRACE_FOR_PAY_PAGE", r11);     // Catch: Exception -> L7
        if (r12 == null) goto L31;
        r12.E(System.currentTimeMillis() - r12.c());     // Catch: Exception -> L7
        r12.T(String.valueOf(r9));     // Catch: Exception -> L7
        if (r9 != 0) goto L22;
        String r13 = InitializationStatus.SUCCESS;
    L23:
        r12.S(r13);     // Catch: Exception -> L7
        if (r10 != null) goto L26;
        r10 = "";
    L26:
        r12.M(r10);     // Catch: Exception -> L7
        r3.c().i(r12);     // Catch: Exception -> L7
        return;
    L22:
        r13 = "Fail";
        goto L23
    L31:
        return;
    L13:
        r2 = false;
        goto L14
    L30:
        r11 = r8.p();     // Catch: Exception -> L7
        if (r11 != null) goto L11;
    L7:
        e = move-exception;
        b.d("Revenue.TraceReportHelper", "Pay page result fail", e);
    }

    public final void f(@Nullable com.yy.mobile.framework.revenuesdk.payapi.request.a r12, @Nullable PurchaseInfo r13, @Nullable String r14, @Nullable String r15, int r16, int r17, @Nullable String r18, @Nullable String r19) {
        String r2 = "";
        if (r12 != null) goto L55;
    L9:
        String r3 = "";
    L10:
        boolean r5 = true;
        if (r3.length() != 0) goto L13;
        boolean r4 = true;
    L14:
        if (r4 == false) goto L17;
        b.e("Revenue.TraceReportHelper", "Pay result fail: traceId is empty", new Object[0]);     // Catch: Exception -> L7
        return;
    L17:
        com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.a r6 = com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.b.b.c().k("TRACE_FOR_PAY_REQ", r3);     // Catch: Exception -> L7
        if (r6 == null) goto L58;
        r6.E(System.currentTimeMillis() - r6.c());     // Catch: Exception -> L7
        if (r14 != null) goto L22;
        String r7 = "";
    L23:
        r6.I(r7);     // Catch: Exception -> L7
        if (r15 != null) goto L26;
        String r8 = "";
    L27:
        r6.M(r8);     // Catch: Exception -> L7
        if (r13 != null) goto L30;
        if (r18 != null) goto L35;
        String r0 = "Fail";
    L36:
        r6.S(r0);     // Catch: Exception -> L7
        r6.T(String.valueOf(r16));     // Catch: Exception -> L7
    L50:
        b.e("Revenue.TraceReportHelper", "Pay result parse json fail", new Object[0]);     // Catch: Exception -> L7
    L51:
        com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.b.b.c().i(r6);     // Catch: Exception -> L7
        return;
    L7:
        e = move-exception;
        b.d("Revenue.TraceReportHelper", "Pay result fail", e);
        return;
    L38:
        if (r6.k().length() > 0) goto L41;
        r5 = false;
    L41:
        if (r5 == false) goto L43;
        JSONObject r1 = new JSONObject(r6.k());     // Catch: Exception -> L7 JSONException -> L50
    L44:
        r1.put("paymentFailureRetries", r17);     // Catch: Exception -> L7 JSONException -> L50
        if (r19 == null) goto L48;
        r2 = r19;
    L48:
        r1.put("paymentFailureRetryMessage", r2);     // Catch: Exception -> L7 JSONException -> L50
        String r9 = r1.toString();     // Catch: Exception -> L7 JSONException -> L50
        Intrinsics.checkNotNullExpressionValue(r9, "orderMsgJson.toString()");     // Catch: Exception -> L7 JSONException -> L50
        r6.J(r9);     // Catch: Exception -> L7 JSONException -> L50
    L43:
        r1 = new JSONObject();     // Catch: Exception -> L7 JSONException -> L50
        goto L44
    L35:
        r0 = r18;
        goto L36
    L30:
        if (r13.revenuePurchaseState != RevenuePurchaseState.PENDING) goto L32;
        r0 = "Pending";
        goto L36
    L32:
        r0 = InitializationStatus.SUCCESS;
        goto L36
    L26:
        r8 = r15;
        goto L27
    L22:
        r7 = r14;
        goto L23
    L58:
        return;
    L13:
        r4 = false;
        goto L14
    L55:
        r3 = r12.p();     // Catch: Exception -> L7
        if (r3 != null) goto L10;
        goto L10
    }

    public final void g(@Nullable k r8, int r9, @Nullable String r10) {
        if (r8 != null) goto L27;
    L6:
        String r11 = "";
    L8:
        if (r11.length() != 0) goto L10;
        boolean r1 = true;
    L11:
        if (r1 == false) goto L14;
        b.e("Revenue.TraceReportHelper", "Report purchase result fail: traceId is empty", new Object[0]);     // Catch: Exception -> L24
        return;
    L14:
        com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.b.a r2 = com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.b.b;     // Catch: Exception -> L24
        com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.a r12 = r2.c().k("TRACE_FOR_PAY_TOKEN", r11);     // Catch: Exception -> L24
        if (r12 == null) goto L28;
        r12.E(System.currentTimeMillis() - r12.c());     // Catch: Exception -> L24
        r12.T(String.valueOf(r9));     // Catch: Exception -> L24
        if (r9 == (-20)) goto L21;
        if (r9 == 1) goto L21;
        if (r10 != null) goto L22;
        r10 = "Fail";
    L22:
        r12.S(r10);     // Catch: Exception -> L24
        r2.c().i(r12);     // Catch: Exception -> L24
        return;
    L21:
        r10 = InitializationStatus.SUCCESS;
        goto L22
    L28:
        return;
    L10:
        r1 = false;
        goto L11
    L27:
        r11 = r8.p();     // Catch: Exception -> L24
        if (r11 != null) goto L8;
    L24:
        e = move-exception;
        b.d("Revenue.TraceReportHelper", "Report purchase result fail", e);
    }

    public final void h(@NotNull com.yy.mobile.framework.revenuesdk.payapi.request.a r8) {
        Intrinsics.checkNotNullParameter(r8, "<this>");
    L18:
        e = move-exception;
        b.d("Revenue.TraceReportHelper", "Order request fail", e);
        return;
    L4:
        if (r8.p().length() != 0) goto L6;
        boolean r1 = true;
    L7:
        if (r1 == false) goto L10;
        b.h("Revenue.TraceReportHelper", "Order request fail traceId is empty");     // Catch: Exception -> L18
        return;
    L10:
        com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.a r2 = new com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.a("event_order_request");     // Catch: Exception -> L18
        r2.X(String.valueOf(r8.q()));     // Catch: Exception -> L18
        r2.V(r8.p());     // Catch: Exception -> L18
        String r3 = r8.P();     // Catch: Exception -> L18
        if (r3 != null) goto L13;
        r3 = "";
    L13:
        r2.P(r3);     // Catch: Exception -> L18
        JSONObject r4 = new JSONObject();     // Catch: Exception -> L18
        PayType r5 = r8.O();     // Catch: Exception -> L18
        if (r5 == null) goto L16;
        r4.put("chid-payMethod-subChannel", r5.getChannel() + '-' + r5.getMethod());     // Catch: Exception -> L18
    L16:
        r4.put("prodId", r8.P());     // Catch: Exception -> L18
        r4.put("originalCurrency", r8.J());     // Catch: Exception -> L18
        r4.put("originalAmount", r8.T());     // Catch: Exception -> L18
        String r9 = r4.toString();     // Catch: Exception -> L18
        Intrinsics.checkNotNullExpressionValue(r9, "json.toString()");     // Catch: Exception -> L18
        r2.J(r9);     // Catch: Exception -> L18
        com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.b.b.c().n("TRACE_FOR_ORDER", r2.z(), r2);     // Catch: Exception -> L18
        return;
    L6:
        r1 = false;
        goto L7
    }

    public final void i(@NotNull com.yy.mobile.framework.revenuesdk.payapi.request.a r7, @Nullable String r8, @Nullable String r9, @Nullable String r10) {
        String r0 = "";
        Intrinsics.checkNotNullParameter(r7, "<this>");
        String r1 = r7.p();
        if (r1.length() != 0) goto L5;
        boolean r2 = true;
    L7:
        if (r2 == false) goto L10;
        b.e("Revenue.TraceReportHelper", "Pay page request fail: traceId is empty", new Object[0]);
        return;
    L10:
        JSONArray r3 = new JSONArray();
        JSONObject r4 = new JSONObject();     // Catch: JSONException -> L13
        r4.put("chid", r8);     // Catch: JSONException -> L13
        r4.put("payMethod", r9);     // Catch: JSONException -> L13
        r3.put(r4);     // Catch: JSONException -> L13
        String r11 = r3.toString();     // Catch: JSONException -> L13
    L45:
        com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.a r12 = new com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.a("event_payment_channelPage_request");     // Catch: Exception -> L28
        r12.V(r1);     // Catch: Exception -> L28
        String r5 = r7.P();     // Catch: Exception -> L28
        if (r5 != null) goto L18;
        r5 = "";
    L18:
        r12.P(r5);     // Catch: Exception -> L28
        r12.X(String.valueOf(r7.q()));     // Catch: Exception -> L28
        if (r10 != null) goto L21;
        String r6 = "";
    L22:
        r12.I(r6);     // Catch: Exception -> L28
        if (r11 != null) goto L25;
        String r13 = "";
    L26:
        r12.L(r13);     // Catch: Exception -> L28
        com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.b.b.c().i(r12);     // Catch: Exception -> L28
    L47:
        com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.a r14 = new com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.a("event_payment_channelPage_result");     // Catch: Exception -> L42
        r14.V(r1);     // Catch: Exception -> L42
        String r15 = r7.P();     // Catch: Exception -> L42
        if (r15 != null) goto L33;
        r15 = "";
    L33:
        r14.P(r15);     // Catch: Exception -> L42
        r14.X(String.valueOf(r7.q()));     // Catch: Exception -> L42
        if (r10 != null) goto L36;
        r10 = "";
    L36:
        r14.I(r10);     // Catch: Exception -> L42
        if (r11 == null) goto L40;
        r0 = r11;
    L40:
        r14.L(r0);     // Catch: Exception -> L42
        com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.b.b.c().n("TRACE_FOR_PAY_PAGE", r1, r14);     // Catch: Exception -> L42
        return;
    L42:
        e = move-exception;
        b.d("Revenue.TraceReportHelper", "Pay page request second fail", e);
        return;
    L25:
        r13 = r11;
        goto L26
    L21:
        r6 = r10;
    L28:
        e = move-exception;
        b.d("Revenue.TraceReportHelper", "Pay page request first fail", e);
    L13:
        e = move-exception;
        b.d("Revenue.TraceReportHelper", "Pay page request json fail", e);
        r11 = null;
        goto L45
    L5:
        r2 = false;
        goto L7
    }

    public final void j(@NotNull com.yy.mobile.framework.revenuesdk.payapi.request.a r5, boolean r6) {
        Intrinsics.checkNotNullParameter(r5, "<this>");
    L15:
        e = move-exception;
        b.d("Revenue.TraceReportHelper", "Pay request fail", e);
        return;
    L4:
        if (r5.p().length() != 0) goto L6;
        boolean r1 = true;
    L7:
        if (r1 == false) goto L10;
        b.h("Revenue.TraceReportHelper", "Pay request fail: traceId is empty");     // Catch: Exception -> L15
        return;
    L10:
        com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.a r2 = new com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.a("105");     // Catch: Exception -> L15
        r2.V(r5.p());     // Catch: Exception -> L15
        String r3 = r5.P();     // Catch: Exception -> L15
        if (r3 != null) goto L13;
        r3 = "";
    L13:
        r2.P(r3);     // Catch: Exception -> L15
        r2.X(String.valueOf(r5.q()));     // Catch: Exception -> L15
        JSONObject r4 = new JSONObject();     // Catch: Exception -> L15
        r4.put("enablePaymentFailureRetries", r6);     // Catch: Exception -> L15
        String r7 = r4.toString();     // Catch: Exception -> L15
        Intrinsics.checkNotNullExpressionValue(r7, "json.toString()");     // Catch: Exception -> L15
        r2.J(r7);     // Catch: Exception -> L15
        com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.b.b.c().n("TRACE_FOR_PAY_REQ", r5.p(), r2);     // Catch: Exception -> L15
        return;
    L6:
        r1 = false;
        goto L7
    }

    public final void k(@NotNull k r13, @NotNull String r14) {
        Intrinsics.checkNotNullParameter(r13, "<this>");
        Intrinsics.checkNotNullParameter(r14, "payloadFrom");
        boolean r3 = true;
        if (r13.p().length() != 0) goto L6;
        boolean r2 = true;
    L7:
        if (r2 == false) goto L10;
        b.h("Revenue.TraceReportHelper", "Report purchase by do hang fail: traceId is empty");     // Catch: Exception -> L47
        return;
    L10:
        com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.a r4 = new com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.a("20151");     // Catch: Exception -> L47
        r4.X(String.valueOf(r13.q()));     // Catch: Exception -> L47
        r4.V(r13.p());     // Catch: Exception -> L47
        String r5 = r13.L();     // Catch: Exception -> L47
        String r6 = "";
        if (r5 != null) goto L14;
        r5 = "";
    L14:
        r4.I(r5);     // Catch: Exception -> L47
        String r7 = r13.O();     // Catch: Exception -> L47
        if (r7 != null) goto L17;
        r7 = "";
    L17:
        r4.P(r7);     // Catch: Exception -> L47
        String r8 = r13.J();     // Catch: JSONException -> L27 Exception -> L47
        if (r8 == null) goto L29;
        JSONObject r9 = new JSONObject(r8);     // Catch: JSONException -> L27 Exception -> L47
        r9.remove("purchaseToken");     // Catch: JSONException -> L27 Exception -> L47
        String r10 = r9.toString();     // Catch: JSONException -> L27 Exception -> L47
        Intrinsics.checkNotNullExpressionValue(r10, "purchaseJson.toString()");     // Catch: JSONException -> L27 Exception -> L47
        JSONObject r11 = new JSONObject();     // Catch: JSONException -> L27 Exception -> L47
        r11.put("purchaseData", r10);     // Catch: JSONException -> L27 Exception -> L47
        r11.put("payloadFrom", r14);     // Catch: JSONException -> L27 Exception -> L47
        String r15 = r11.toString();     // Catch: JSONException -> L27 Exception -> L47
        Intrinsics.checkNotNullExpressionValue(r15, "json.toString()");     // Catch: JSONException -> L27 Exception -> L47
        r4.J(r15);     // Catch: JSONException -> L27 Exception -> L47
        String r16 = r9.optString("orderId", "");     // Catch: JSONException -> L27 Exception -> L47
        if (r16 != null) goto L24;
        r16 = "";
    L25:
        r4.M(r16);     // Catch: JSONException -> L27 Exception -> L47
        r4.R(String.valueOf(r9.optLong("purchaseTime", 0)));     // Catch: JSONException -> L27 Exception -> L47
        String r17 = r9.optString("chOrderId");     // Catch: JSONException -> L27 Exception -> L47
        Intrinsics.checkNotNullExpressionValue(r17, "purchaseJson.optString(P…Utils.JSON_KEY_CHORDERID)");     // Catch: JSONException -> L27 Exception -> L47
        r6 = r17;
        goto L29
    L24:
        Intrinsics.checkNotNullExpressionValue(r16, "purchaseJson.optString(\"orderId\", \"\") ?: \"\"");     // Catch: JSONException -> L27 Exception -> L47
    L29:
        com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.b.b.c().n("TRACE_FOR_PAY_TOKEN", r13.p(), r4);     // Catch: Exception -> L47
        if (r4.j().length() != 0) goto L32;
        boolean r18 = true;
    L33:
        if (r18 == true) goto L35;
        return;
    L35:
        if (r6.length() == 0) goto L38;
        r3 = false;
    L38:
        if (r3 == false) goto L42;
        b.h("Revenue.TraceReportHelper", "Get orderId fail: chOrderId is empty");     // Catch: Exception -> L47
        return;
    L42:
        if (r13.q() != 0) goto L45;
        b.h("Revenue.TraceReportHelper", "Get orderId fail: uid is 0");     // Catch: Exception -> L47
        return;
    L45:
        com.yy.mobile.framework.revenuesdk.payapi.purchasestatus.c.l(r13.f(), r6, new C2669a(r4, r13));     // Catch: Exception -> L47
        return;
    L32:
        r18 = false;
    L27:
        e = move-exception;
        b.h("Revenue.TraceReportHelper", "Report purchase parse purchaseData fail: " + e.getMessage());     // Catch: Exception -> L47
        goto L29
    L6:
        r2 = false;
    L47:
        e = move-exception;
        b.d("Revenue.TraceReportHelper", "Report purchase by do hang fail", e);
    }

    public final void l(@NotNull k r9, @NotNull String r10, @NotNull String r11) {
        Intrinsics.checkNotNullParameter(r9, "<this>");
        Intrinsics.checkNotNullParameter(r10, "orderId");
        Intrinsics.checkNotNullParameter(r11, "payloadFrom");
    L27:
        e = move-exception;
        b.d("Revenue.TraceReportHelper", "Report purchase fail", e);
        return;
    L4:
        if (r9.p().length() != 0) goto L6;
        boolean r3 = true;
    L7:
        if (r3 == false) goto L10;
        b.h("Revenue.TraceReportHelper", "Report purchase fail: traceId is empty");     // Catch: Exception -> L27
        return;
    L10:
        com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.a r4 = new com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.a("20150");     // Catch: Exception -> L27
        r4.X(String.valueOf(r9.q()));     // Catch: Exception -> L27
        r4.V(r9.p());     // Catch: Exception -> L27
        r4.I(r10);     // Catch: Exception -> L27
        String r12 = r9.O();     // Catch: Exception -> L27
        String r5 = "";
        if (r12 != null) goto L14;
        r12 = "";
    L14:
        r4.P(r12);     // Catch: Exception -> L27
        String r13 = r9.J();     // Catch: JSONException -> L23 Exception -> L27
        if (r13 == null) goto L25;
        JSONObject r6 = new JSONObject(r13);     // Catch: JSONException -> L23 Exception -> L27
        r6.remove("purchaseToken");     // Catch: JSONException -> L23 Exception -> L27
        String r14 = r6.toString();     // Catch: JSONException -> L23 Exception -> L27
        Intrinsics.checkNotNullExpressionValue(r14, "purchaseJson.toString()");     // Catch: JSONException -> L23 Exception -> L27
        JSONObject r7 = new JSONObject();     // Catch: JSONException -> L23 Exception -> L27
        r7.put("purchaseData", r14);     // Catch: JSONException -> L23 Exception -> L27
        r7.put("payloadFrom", r11);     // Catch: JSONException -> L23 Exception -> L27
        String r15 = r7.toString();     // Catch: JSONException -> L23 Exception -> L27
        Intrinsics.checkNotNullExpressionValue(r15, "json.toString()");     // Catch: JSONException -> L23 Exception -> L27
        r4.J(r15);     // Catch: JSONException -> L23 Exception -> L27
        String r16 = r6.optString("orderId", "");     // Catch: JSONException -> L23 Exception -> L27
        if (r16 == null) goto L21;
        Intrinsics.checkNotNullExpressionValue(r16, "purchaseJson.optString(\"orderId\", \"\") ?: \"\"");     // Catch: JSONException -> L23 Exception -> L27
        r5 = r16;
    L21:
        r4.M(r5);     // Catch: JSONException -> L23 Exception -> L27
        r4.R(String.valueOf(r6.optLong("purchaseTime", 0)));     // Catch: JSONException -> L23 Exception -> L27
    L25:
        com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.b.b.c().n("TRACE_FOR_PAY_TOKEN", r9.p(), r4);     // Catch: Exception -> L27
        return;
    L23:
        e = move-exception;
        b.h("Revenue.TraceReportHelper", "Report purchase parse purchaseData fail: " + e.getMessage());     // Catch: Exception -> L27
        goto L25
    L6:
        r3 = false;
        goto L7
    }
}
