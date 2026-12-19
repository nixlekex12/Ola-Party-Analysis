package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;

/* JADX INFO: loaded from: classes5.dex */
public final class ub {

    @SerializedName(CrashHianalyticsData.TIME)
    private long a;

    public ub() {
        this.a = 10;
    }

    public final long a() {
        return this.a;
    }
}
