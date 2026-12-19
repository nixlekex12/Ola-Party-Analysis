package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class p4 {

    @SerializedName(RemoteMessageConst.Notification.URL)
    @NotNull
    private String a;

    @SerializedName("position")
    private int b;

    @SerializedName("gid")
    @NotNull
    private String c;

    public p4() {
        this.a = "https://o-static.ihago.net/hgx/faff91827e772d76a337687ad5aefb73/bg_game_modules.png";
        this.b = 1;
        this.c = "";
    }
}
