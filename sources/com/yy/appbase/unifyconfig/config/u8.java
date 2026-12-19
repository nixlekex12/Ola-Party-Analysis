package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class u8 {

    @SerializedName(RemoteMessageConst.Notification.URL)
    @NotNull
    private String a;

    @SerializedName("position")
    private int b;

    @SerializedName("ddl")
    @NotNull
    private String c;

    public u8() {
        this.a = "https://o-static.ihago.net/hgx/0190e932c409e2c66b5fe3321ed090e2/bg_party_modules.png";
        this.c = "";
    }
}
