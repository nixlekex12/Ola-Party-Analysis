package com.tencent.tcr.sdk.plugin.bean;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes4.dex */
public class AutoLogin {

    @SerializedName("psw")
    public String password;

    @SerializedName("timeout")
    public int timeout;

    @SerializedName("type")
    public String type;

    @SerializedName("user_name")
    public String userName;

    public AutoLogin(String r2, String r3) {
        this.type = "auto_login";
        this.timeout = 300;
        this.userName = r2;
        this.password = r3;
    }
}
