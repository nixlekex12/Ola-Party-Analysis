package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class s6 {

    @SerializedName("id")
    private int a;

    @SerializedName("name")
    @NotNull
    private String b;

    @SerializedName(RemoteMessageConst.Notification.ICON)
    @NotNull
    private String c;

    public s6() {
        this.b = "1";
        this.c = "";
    }

    @NotNull
    public final String a() {
        return this.c;
    }

    public final int b() {
        return this.a;
    }

    @NotNull
    public final String c() {
        return this.b;
    }
}
