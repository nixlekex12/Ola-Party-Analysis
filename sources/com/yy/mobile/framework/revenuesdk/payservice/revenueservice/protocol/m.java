package com.yy.mobile.framework.revenuesdk.payservice.revenueservice.protocol;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.yy.mobile.framework.revenuesdk.payapi.callbackresult.GetChargeOrderStatusResult;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class m {

    @NotNull
    private String a;
    private long b;
    private int c;

    @NotNull
    private String d;

    @NotNull
    private String e;

    @NotNull
    private String f;
    private double g;
    private int h;
    private double i;
    private long j;

    @NotNull
    private String k;

    @NotNull
    private String l;

    @NotNull
    private String m;
    private int n;

    @NotNull
    private String o;

    public m(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "rspData");
        this.a = "";
        this.c = -1;
        this.d = "";
        this.e = "";
        this.f = "";
        this.k = "";
        this.l = "";
        this.m = "";
        this.o = "";
        e(r3);
    }

    @NotNull
    public final String a() {
        return this.d;
    }

    @NotNull
    public final GetChargeOrderStatusResult b() {
        return new GetChargeOrderStatusResult(this.e, Intrinsics.c(this.f, "true"), this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o);
    }

    public final int c() {
        return this.c;
    }

    @NotNull
    public final String d() {
        return this.a;
    }

    public void e(@NotNull String r10) {
        Intrinsics.checkNotNullParameter(r10, "jsonMsg");
        JSONObject r0 = new JSONObject(r10);
        String r11 = r0.optString("seq", "");
        Intrinsics.checkNotNullExpressionValue(r11, "jObject.optString(\"seq\", \"\")");
        this.a = r11;
        this.b = r0.optLong("uid", 0);
        this.c = r0.optInt("result", 0);
        String r12 = r0.optString(CrashHianalyticsData.MESSAGE, "");
        Intrinsics.checkNotNullExpressionValue(r12, "jObject.optString(\"message\", \"\")");
        this.d = r12;
        String r13 = r0.optString("status", "");
        Intrinsics.checkNotNullExpressionValue(r13, "jObject.optString(\"status\", \"\")");
        this.e = r13;
        String r14 = r0.optString("finish", "");
        Intrinsics.checkNotNullExpressionValue(r14, "jObject.optString(\"finish\", \"\")");
        this.f = r14;
        this.g = r0.optDouble("amount", 0.0d);
        this.h = r0.optInt("currencyType", 0);
        this.i = r0.optDouble("currencyAmount", 0.0d);
        this.j = r0.optLong("createTime", 0);
        String r15 = r0.optString("orderId", "");
        Intrinsics.checkNotNullExpressionValue(r15, "jObject.optString(\"orderId\", \"\")");
        this.k = r15;
        String r16 = r0.optString("externOrderId", "");
        Intrinsics.checkNotNullExpressionValue(r16, "jObject.optString(\"externOrderId\", \"\")");
        this.l = r16;
        String r17 = r0.optString("chOrderId", "");
        Intrinsics.checkNotNullExpressionValue(r17, "jObject.optString(\"chOrderId\", \"\")");
        this.m = r17;
        this.n = r0.optInt("hasGotSalePromotion", 0);
        String r18 = r0.optString("expand", "");
        Intrinsics.checkNotNullExpressionValue(r18, "jObject.optString(\"expand\", \"\")");
        this.o = r18;
    }
}
