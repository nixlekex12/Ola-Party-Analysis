package com.yy.mobile.framework.revenuesdk.payservice.revenueservice.protocol;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class w {
    private long a;

    @NotNull
    private String b;
    private int c;

    @NotNull
    private String d;

    @NotNull
    private String e;
    private int f;

    @NotNull
    private String g;

    @NotNull
    private String h;

    @NotNull
    private String i;

    @NotNull
    private String j;

    @NotNull
    private List<com.yy.mobile.framework.revenuesdk.payapi.bean.b> k;

    public w(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "rspData");
        this.b = "";
        this.c = -1;
        this.d = "";
        this.e = "";
        this.g = "";
        this.h = "";
        this.i = "";
        this.j = "";
        this.k = new ArrayList();
        e(r3);
    }

    @NotNull
    public final String a() {
        return this.d;
    }

    @NotNull
    public final com.yy.mobile.framework.revenuesdk.payapi.callbackresult.g b() {
        return new com.yy.mobile.framework.revenuesdk.payapi.callbackresult.g(this.k, this.f);
    }

    public final int c() {
        return this.c;
    }

    @NotNull
    public final String d() {
        return this.b;
    }

    public void e(@Nullable String r26) {
        JSONObject r1 = new JSONObject(r26);
        String r2 = r1.optString("seq", "");
        Intrinsics.checkNotNullExpressionValue(r2, "jObject.optString(\"seq\", \"\")");
        this.b = r2;
        this.a = r1.optLong("uid", 0);
        int r4 = 0;
        this.c = r1.optInt("result", 0);
        String r3 = r1.optString(CrashHianalyticsData.MESSAGE, "");
        Intrinsics.checkNotNullExpressionValue(r3, "jObject.optString(\"message\", \"\")");
        this.d = r3;
        this.f = r1.optInt("total", 0);
        String r5 = r1.optString("countryCode", "");
        Intrinsics.checkNotNullExpressionValue(r5, "jObject.optString(\"countryCode\", \"\")");
        this.g = r5;
        String r6 = r1.optString("language", "");
        Intrinsics.checkNotNullExpressionValue(r6, "jObject.optString(\"language\", \"\")");
        this.h = r6;
        String r7 = r1.optString("liveCategoryId", "");
        Intrinsics.checkNotNullExpressionValue(r7, "jObject.optString(\"liveCategoryId\", \"\")");
        this.i = r7;
        String r8 = r1.optString("traceId", "");
        Intrinsics.checkNotNullExpressionValue(r8, "jObject.optString(\"traceId\", \"\")");
        this.j = r8;
        JSONArray r9 = r1.optJSONArray("chargeOrderList");
        if (r9 != null) goto L5;
        return;
    L5:
        if (r9.length() <= 0) goto L7;
        boolean r10 = true;
    L8:
        if (r10 == true) goto L11;
        r9 = null;
    L11:
        if (r9 == null) goto L17;
        int r11 = r9.length();
    L13:
        if (r4 >= r11) goto L18;
        JSONObject r12 = r9.optJSONObject(r4);
        String r13 = r12.optString("rechargeAmount");
        Intrinsics.checkNotNullExpressionValue(r13, "jsonOrder.optString(\"rechargeAmount\")");
        long r14 = r12.optLong("createTime");
        int r15 = r12.optInt("diamondAmount");
        String r16 = r12.optString("currencySymbol");
        Intrinsics.checkNotNullExpressionValue(r16, "jsonOrder.optString(\"currencySymbol\")");
        String r17 = r12.optString("payChannel");
        Intrinsics.checkNotNullExpressionValue(r17, "jsonOrder.optString(\"payChannel\")");
        long r18 = r12.optLong("id");
        int r19 = r12.optInt("status");
        JSONArray r27 = r9;
        int r20 = r12.optInt("offersType");
        int r110 = r12.optInt("offersRate");
        int r111 = r12.optInt("srcAmount");
        int r112 = r12.optInt("destAmount");
        int r113 = r12.optInt("destCurrencyType");
        int r21 = r12.optInt("payAmount");
        String r22 = r12.optString("otherChargeOrderId");
        Intrinsics.checkNotNullExpressionValue(r22, "jsonOrder.optString(\"otherChargeOrderId\")");
        com.yy.mobile.framework.revenuesdk.payapi.bean.b r114 = new com.yy.mobile.framework.revenuesdk.payapi.bean.b(r13, r14, r15, r16, r17, r18, r19, r20, r110, r111, r112, r113, r21, r22, r12.optInt("chargeConfigType"));
        this.k.add(r114);
        r4 = r4 + 1;
        r9 = r27;
        r11 = r11;
        goto L13
    L18:
        return;
    L17:
        return;
    L7:
        r10 = false;
        goto L8
    }
}
