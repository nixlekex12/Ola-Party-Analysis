package com.yy.mobile.framework.revenuesdk.payservice.revenueservice.protocol;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class e {

    @NotNull
    private String a;
    private long b;
    private int c;

    @NotNull
    private String d;
    private int e;
    private long f;
    private int g;
    private long h;
    private long i;
    private int j;

    public e(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "rspData");
        this.a = "";
        this.c = -1;
        this.d = "";
        e(r3);
    }

    @NotNull
    public final String a() {
        return this.d;
    }

    @NotNull
    public final com.yy.mobile.framework.revenuesdk.payapi.callbackresult.b b() {
        return new com.yy.mobile.framework.revenuesdk.payapi.callbackresult.b(this.e, this.f, this.g, this.h, this.i, this.j);
    }

    public final int c() {
        return this.c;
    }

    @NotNull
    public final String d() {
        return this.a;
    }

    public void e(@Nullable String r8) {
        JSONObject r0 = new JSONObject(r8);
        String r9 = r0.optString("seq", "");
        Intrinsics.checkNotNullExpressionValue(r9, "jObject.optString(\"seq\", \"\")");
        this.a = r9;
        this.b = r0.optLong("uid", 0);
        this.c = r0.optInt("result", 0);
        String r10 = r0.optString(CrashHianalyticsData.MESSAGE, "");
        Intrinsics.checkNotNullExpressionValue(r10, "jObject.optString(\"message\", \"\")");
        this.d = r10;
        this.e = r0.optInt("srcCurrencyType", 0);
        this.f = r0.optLong("srcRemainAmount", 0);
        this.g = r0.optInt("destCurrencyType", 0);
        this.h = r0.optLong("descRemainAmount", 0);
        this.i = r0.optLong("exchangeDestAmount", 0);
        this.j = r0.optInt("exchangeAmount", 0);
    }
}
