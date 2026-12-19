package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;

/* JADX INFO: loaded from: classes5.dex */
public final class k0 {

    @SerializedName("bannedAutoFeedback")
    private boolean a;

    @SerializedName(HiAnalyticsConstant.HaKey.BI_KEY_WAITTIME)
    private long b;

    public k0() {
        this.b = 500;
    }

    public final boolean a() {
        return this.a;
    }

    public final long b() {
        return this.b;
    }
}
