package com.yy.mobile.framework.revenuesdk.gift.protocol;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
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
public final class n {

    @NotNull
    private final String a;

    @NotNull
    private String b;

    @NotNull
    private String c;
    private int d;
    private int e;
    private long f;
    private long g;

    @Nullable
    private List<com.yy.mobile.framework.revenuesdk.gift.bean.d> h;

    public n(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        this.a = r2;
        this.b = "";
        this.c = "";
        h(r2);
    }

    public final int a() {
        return this.d;
    }

    @NotNull
    public final String b() {
        return this.c;
    }

    public final int c() {
        return this.e;
    }

    @NotNull
    public final com.yy.mobile.framework.revenuesdk.gift.callbackresult.j d() {
        com.yy.mobile.framework.revenuesdk.gift.callbackresult.j r0 = new com.yy.mobile.framework.revenuesdk.gift.callbackresult.j();
        r0.a(this.d);
        r0.b(this.c);
        r0.c(this.g);
        r0.d(this.h);
        return r0;
    }

    @NotNull
    public final String e() {
        return this.b;
    }

    public final long f() {
        return this.f;
    }

    public final boolean g() {
        if (this.e == 1) goto L7;
        return false;
    L7:
        return true;
    }

    public void h(@Nullable String r7) {
        JSONObject r0 = new JSONObject(r7);
        int r1 = 0;
        if (r0.optInt("cmd", 0) == 2047) goto L5;
        return;
    L5:
        String r8 = r0.optString("seq");
        Intrinsics.checkNotNullExpressionValue(r8, "jsonObject.optString(\"seq\")");
        this.b = r8;
        this.f = r0.optLong("uid");
        this.d = r0.optInt("appId");
        this.e = r0.optInt("result");
        String r9 = r0.optString(CrashHianalyticsData.MESSAGE);
        Intrinsics.checkNotNullExpressionValue(r9, "jsonObject.optString(\"message\")");
        this.c = r9;
        this.g = r0.optLong("serverCurrentTime");
        JSONArray r10 = r0.optJSONArray("userCouponList");
        if (r10 != null) goto L8;
        return;
    L8:
        if (r10.length() <= 0) goto L14;
        ArrayList r2 = new ArrayList();
        this.h = r2;
        int r3 = r10.length();
    L10:
        if (r1 >= r3) goto L15;
        com.yy.mobile.framework.revenuesdk.gift.bean.d.a r4 = com.yy.mobile.framework.revenuesdk.gift.bean.d.r;
        JSONObject r5 = r10.optJSONObject(r1);
        Intrinsics.checkNotNullExpressionValue(r5, "itemArray.optJSONObject(i)");
        r2.add(r4.a(r5));
        r1 = r1 + 1;
        goto L10
    L15:
        return;
    }
}
