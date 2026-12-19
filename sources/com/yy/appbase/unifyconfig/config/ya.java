package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;

/* JADX INFO: loaded from: classes5.dex */
public final class ya {

    @SerializedName("txQuality")
    private int a;

    @SerializedName("count")
    private int b;

    @SerializedName(CrashHianalyticsData.TIME)
    private long c;

    public ya() {
        this.a = 4;
        this.b = 1;
        this.c = 30;
    }

    public final int a() {
        return this.b;
    }

    public final long b() {
        return this.c;
    }

    public final int c() {
        return this.a;
    }
}
