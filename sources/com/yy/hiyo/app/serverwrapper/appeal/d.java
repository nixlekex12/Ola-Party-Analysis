package com.yy.hiyo.app.serverwrapper.appeal;

import com.google.gson.annotations.SerializedName;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class d {

    @SerializedName(CrashHianalyticsData.TIME)
    private long a;

    @SerializedName("uid")
    private long b;

    @SerializedName("device")
    @NotNull
    private String c;

    @SerializedName("vid")
    private long d;

    @SerializedName("name")
    @NotNull
    private String e;

    @SerializedName("avatar")
    @NotNull
    private String f;

    @SerializedName("sex")
    private int g;

    @SerializedName("first_login_time")
    private long h;

    @SerializedName("ban_status")
    private int i;

    @SerializedName("unseal_time")
    private long j;

    @SerializedName(RemoteMessageConst.Notification.CONTENT)
    @NotNull
    private String k;

    @SerializedName("appeal_result")
    private int l;

    @SerializedName("ban_time")
    private long m;

    @SerializedName("tips")
    @NotNull
    private String n;

    public d() {
        this.c = "";
        this.e = "";
        this.f = "";
        this.g = 1;
        this.k = "";
        this.n = "";
    }

    public final int a() {
        return this.l;
    }

    public final long b() {
        return this.m;
    }

    public final long c() {
        return this.a;
    }

    @NotNull
    public final String d() {
        return this.n;
    }

    public final long e() {
        return this.b;
    }
}
