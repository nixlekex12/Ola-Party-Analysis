package com.yy.mobile.framework.revenuesdk.payservice.reporter;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.mobile.framework.revenuesdk.baseapi.reporter.b;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class a implements com.yy.mobile.framework.revenuesdk.payapi.reporter.a {

    @Nullable
    private final b a;

    @NotNull
    private final String b;

    @NotNull
    private final String c;

    public a(@Nullable b r2, @NotNull String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r3, "clientVer");
        Intrinsics.checkNotNullParameter(r4, "country");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    private final Map<String, String> j(com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.c r4) {
        LinkedHashMap r0 = new LinkedHashMap();
        r0.put("uid", String.valueOf(r4.d));
        r0.put("paysource", String.valueOf(r4.e));
        r0.put("code", r4.b.toString());
        r0.put(RemoteMessageConst.MessageBody.MSG, r4.c.toString());
        r0.put("retry", "0");
        r0.put("clientver", this.b);
        String r1 = com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.c.z;
        Intrinsics.checkNotNullExpressionValue(r1, "mCountry");
        r0.put("country", r1);
        r0.put("sdkver", "4.2.2");
        String r2 = r4.m;
        Intrinsics.checkNotNullExpressionValue(r2, "response.mOrderId");
        r0.put("orderid", r2);
        String r3 = r4.a;
        Intrinsics.checkNotNullExpressionValue(r3, "response.mEventId");
        r0.put("eventid", r3);
        String r5 = r4.i;
        Intrinsics.checkNotNullExpressionValue(r5, "response.mEventaliae");
        r0.put("eventaliae", r5);
        String r6 = r4.l;
        Intrinsics.checkNotNullExpressionValue(r6, "response.mDelay");
        r0.put("delay", r6);
        String r7 = r4.n;
        Intrinsics.checkNotNullExpressionValue(r7, "response.mGPOrderId");
        r0.put("gporderid", r7);
        String r8 = r4.o;
        Intrinsics.checkNotNullExpressionValue(r8, "response.mPurchaseTime");
        r0.put("purchasetime", r8);
        String r9 = r4.p;
        Intrinsics.checkNotNullExpressionValue(r9, "response.mServiceName");
        r0.put("servicename", r9);
        String r10 = r4.q;
        Intrinsics.checkNotNullExpressionValue(r10, "response.mFunctionName");
        r0.put("functionname", r10);
        String r11 = r4.r;
        Intrinsics.checkNotNullExpressionValue(r11, "response.mPageId");
        r0.put("payentranceid", r11);
        String r12 = r4.s;
        Intrinsics.checkNotNullExpressionValue(r12, "response.mConfigTraceId");
        r0.put("configtraceid", r12);
        String r13 = r4.t;
        Intrinsics.checkNotNullExpressionValue(r13, "response.mPayTraceId");
        r0.put("paytraceid", r13);
        return r0;
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.reporter.a
    public void a(@NotNull com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.c r11) {
        Intrinsics.checkNotNullParameter(r11, "response");
        b r1 = this.a;
        if (r1 != null) goto L5;
        return;
    L5:
        if (com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.a().d() == true) goto L7;
        return;
    L7:
        if (com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.a().d() == false) goto L12;
        Map<String, String> r0 = j(r11);
        String r2 = com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.b.a;
        Intrinsics.checkNotNullExpressionValue(r2, "ACT");
        r1.b(r2, r0);
        String r3 = com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.a().c("onPayEntrancePage", r11);
        Intrinsics.checkNotNullExpressionValue(r3, "getInstance().getUri(\"on…yEntrancePage\", response)");
        int r4 = com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.b.b;
        String r5 = r11.l;
        Intrinsics.checkNotNullExpressionValue(r5, "response.mDelay");
        b.a.a(r1, r4, r3, Long.parseLong(r5), r11.b.toString(), null, 16, null);
        return;
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.reporter.a
    public void b(@NotNull com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.c r11) {
        Intrinsics.checkNotNullParameter(r11, "response");
        b r1 = this.a;
        if (r1 != null) goto L5;
        return;
    L5:
        if (com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.a().d() == true) goto L7;
        return;
    L7:
        if (com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.a().d() == false) goto L16;
        Map<String, String> r0 = j(r11);
        String r2 = com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.b.a;
        Intrinsics.checkNotNullExpressionValue(r2, "ACT");
        r1.b(r2, r0);
        if (r11.u == false) goto L11;
        com.yy.mobile.framework.revenuesdk.baseapi.reporter.a r3 = com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.a();
        String r4 = "onPayResultWithRetry";
    L12:
        String r5 = r3.c(r4, r11);
        Intrinsics.checkNotNullExpressionValue(r5, "{\n                      …se)\n                    }");
        String r6 = r11.b + "1000";
        int r7 = com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.b.b;
        String r12 = r11.l;
        Intrinsics.checkNotNullExpressionValue(r12, "response.mDelay");
        b.a.a(r1, r7, r5, Long.parseLong(r12), r6, null, 16, null);
        return;
    L11:
        r3 = com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.a();
        r4 = "onPayResult";
        goto L12
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.reporter.a
    public void c(@NotNull com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.c r11) {
        Intrinsics.checkNotNullParameter(r11, "response");
        b r1 = this.a;
        if (r1 != null) goto L5;
        return;
    L5:
        if (com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.a().d() == true) goto L7;
        return;
    L7:
        if (com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.a().d() == false) goto L12;
        Map<String, String> r0 = j(r11);
        String r2 = com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.b.a;
        Intrinsics.checkNotNullExpressionValue(r2, "ACT");
        r1.b(r2, r0);
        String r3 = com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.a().c("onDoHangJob", r11);
        Intrinsics.checkNotNullExpressionValue(r3, "getInstance().getUri(\"onDoHangJob\", response)");
        int r4 = com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.b.b;
        String r5 = r11.l;
        Intrinsics.checkNotNullExpressionValue(r5, "response.mDelay");
        b.a.a(r1, r4, r3, Long.parseLong(r5), r11.b.toString(), null, 16, null);
        return;
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.reporter.a
    public void d(@NotNull com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.c r8) {
        Intrinsics.checkNotNullParameter(r8, "response");
        b r1 = this.a;
        if (r1 != null) goto L5;
        return;
    L5:
        if (com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.a().d() == true) goto L7;
        return;
    L7:
        if (com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.a().d() == false) goto L12;
        Map<String, String> r0 = j(r8);
        String r2 = com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.b.a;
        Intrinsics.checkNotNullExpressionValue(r2, "ACT");
        r1.b(r2, r0);
        String r3 = com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.a().c("onPayStart", r8);
        Intrinsics.checkNotNullExpressionValue(r3, "getInstance().getUri(\"onPayStart\", response)");
        r1.e(com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.b.b, r3, "pay_start", 1);
        return;
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.reporter.a
    public void e(@NotNull com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.c r11) {
        Intrinsics.checkNotNullParameter(r11, "response");
        b r1 = this.a;
        if (r1 != null) goto L5;
        return;
    L5:
        if (com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.a().d() == true) goto L7;
        return;
    L7:
        if (com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.a().d() == false) goto L12;
        Map<String, String> r0 = j(r11);
        String r2 = com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.b.a;
        Intrinsics.checkNotNullExpressionValue(r2, "ACT");
        r1.b(r2, r0);
        String r3 = com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.a().c("onQueryProductList", r11);
        Intrinsics.checkNotNullExpressionValue(r3, "getInstance().getUri(\"on…ryProductList\", response)");
        int r4 = com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.b.b;
        String r5 = r11.l;
        Intrinsics.checkNotNullExpressionValue(r5, "response.mDelay");
        b.a.a(r1, r4, r3, Long.parseLong(r5), r11.b.toString(), null, 16, null);
        return;
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.reporter.a
    public void f(@NotNull com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.c r11) {
        Intrinsics.checkNotNullParameter(r11, "response");
        b r1 = this.a;
        if (r1 != null) goto L5;
        return;
    L5:
        if (com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.a().d() == true) goto L7;
        return;
    L7:
        if (com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.a().d() == false) goto L12;
        Map<String, String> r0 = j(r11);
        String r2 = com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.b.a;
        Intrinsics.checkNotNullExpressionValue(r2, "ACT");
        r1.b(r2, r0);
        String r3 = com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.a().c("onPurchaseReportResult", r11);
        Intrinsics.checkNotNullExpressionValue(r3, "getInstance().getUri(\"on…eReportResult\", response)");
        int r4 = com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.b.b;
        String r5 = r11.l;
        Intrinsics.checkNotNullExpressionValue(r5, "response.mDelay");
        b.a.a(r1, r4, r3, Long.parseLong(r5), r11.b.toString(), null, 16, null);
        return;
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.reporter.a
    public void g(@NotNull com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.c r11) {
        Intrinsics.checkNotNullParameter(r11, "response");
        b r1 = this.a;
        if (r1 != null) goto L5;
        return;
    L5:
        if (com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.a().d() == true) goto L7;
        return;
    L7:
        if (com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.a().d() == false) goto L12;
        Map<String, String> r0 = j(r11);
        String r2 = com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.b.a;
        Intrinsics.checkNotNullExpressionValue(r2, "ACT");
        r1.b(r2, r0);
        String r3 = com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.a().b("Purchase", r11);
        Intrinsics.checkNotNullExpressionValue(r3, "getInstance().getSummaryUri(\"Purchase\", response)");
        int r4 = com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.b.c;
        String r5 = r11.l;
        Intrinsics.checkNotNullExpressionValue(r5, "response.mDelay");
        b.a.a(r1, r4, r3, Long.parseLong(r5), r11.b.toString(), null, 16, null);
        return;
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.reporter.a
    public void h(@NotNull com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.c r8) {
        Intrinsics.checkNotNullParameter(r8, "response");
        b r1 = this.a;
        if (r1 != null) goto L5;
        return;
    L5:
        if (com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.a().d() == true) goto L7;
        return;
    L7:
        if (com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.a().d() == false) goto L12;
        Map<String, String> r0 = j(r8);
        String r2 = com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.b.a;
        Intrinsics.checkNotNullExpressionValue(r2, "ACT");
        r1.b(r2, r0);
        String r3 = com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.a().c("onRequestPay", r8);
        Intrinsics.checkNotNullExpressionValue(r3, "getInstance().getUri(\"onRequestPay\", response)");
        r1.e(com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.b.b, r3, "request_pay", 1);
        return;
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.reporter.a
    public void i(@NotNull com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.c r11) {
        Intrinsics.checkNotNullParameter(r11, "response");
        b r1 = this.a;
        if (r1 != null) goto L5;
        return;
    L5:
        if (com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.a().d() == true) goto L7;
        return;
    L7:
        if (com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.a().d() == false) goto L12;
        Map<String, String> r0 = j(r11);
        String r2 = com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.b.a;
        Intrinsics.checkNotNullExpressionValue(r2, "ACT");
        r1.b(r2, r0);
        String r3 = com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.a().c("onOrderResult", r11);
        Intrinsics.checkNotNullExpressionValue(r3, "getInstance().getUri(\"onOrderResult\", response)");
        int r4 = com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.b.b;
        String r5 = r11.l;
        Intrinsics.checkNotNullExpressionValue(r5, "response.mDelay");
        b.a.a(r1, r4, r3, Long.parseLong(r5), r11.b.toString(), null, 16, null);
        return;
    }
}
