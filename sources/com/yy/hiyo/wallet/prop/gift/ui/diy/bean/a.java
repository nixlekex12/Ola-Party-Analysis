package com.yy.hiyo.wallet.prop.gift.ui.diy.bean;

import com.google.gson.annotations.SerializedName;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class a {

    @SerializedName("diyContent")
    @Nullable
    private String a;

    @SerializedName("receivedCid")
    @Nullable
    private String b;

    @SerializedName(CrashHianalyticsData.TIME)
    private long c;

    @SerializedName("sendUid")
    private long d;

    public a() {
        this.a = "";
        this.b = "";
    }

    @Nullable
    public final String a() {
        return this.a;
    }

    @Nullable
    public final String b() {
        return this.b;
    }

    public final long c() {
        return this.d;
    }

    public final long d() {
        return this.c;
    }

    public final void e(@Nullable String r1) {
        this.a = r1;
    }

    public final void f(@Nullable String r1) {
        this.b = r1;
    }

    public final void g(long r1) {
        this.d = r1;
    }

    public final void h(long r1) {
        this.c = r1;
    }
}
