package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class pa {

    @SerializedName("gid")
    @NotNull
    private String a;

    @SerializedName(RemoteMessageConst.Notification.URL)
    @NotNull
    private String b;

    public pa() {
        this.a = "";
        this.b = "";
    }

    @NotNull
    public final String a() {
        return this.a;
    }

    @NotNull
    public final String b() {
        return this.b;
    }
}
