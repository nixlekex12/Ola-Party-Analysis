package com.yy.hiyo.report.base;

import com.google.gson.annotations.SerializedName;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class i {

    @SerializedName("msgid")
    @Nullable
    private String a;

    @SerializedName(RemoteMessageConst.Notification.CONTENT)
    @Nullable
    private String b;

    @SerializedName(CrashHianalyticsData.TIME)
    private long c;

    public i() {
    }

    public final void a(@Nullable String r1) {
        this.b = r1;
    }

    public final void b(@Nullable String r1) {
        this.a = r1;
    }

    public final void c(long r1) {
        this.c = r1;
    }
}
