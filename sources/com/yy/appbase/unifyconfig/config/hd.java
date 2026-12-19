package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class hd {

    @SerializedName("dir")
    @NotNull
    private final String a;

    @SerializedName("name")
    @NotNull
    private final String b;

    @SerializedName("md5")
    @NotNull
    private final String c;

    @SerializedName("resUrl")
    @NotNull
    private final String d;

    @SerializedName("model")
    private final int e;

    @SerializedName(RemoteMessageConst.Notification.PRIORITY)
    private final long f;

    public hd() {
        this.a = "";
        this.b = "";
        this.c = "";
        this.d = "";
    }

    @NotNull
    public final String a() {
        return this.a;
    }

    @NotNull
    public final String b() {
        return this.c;
    }

    public final int c() {
        return this.e;
    }

    @NotNull
    public final String d() {
        return this.b;
    }

    public final long e() {
        return this.f;
    }

    @NotNull
    public final String f() {
        return this.d;
    }
}
