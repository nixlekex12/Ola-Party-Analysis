package com.joyy.hiyo.setting.security.password;

import com.google.gson.annotations.SerializedName;
import com.yy.hiyo.http.BaseRes;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class n extends BaseRes {

    @SerializedName("token")
    @NotNull
    private String d;

    public n() {
        this.d = "";
    }

    @NotNull
    public final String d() {
        return this.d;
    }
}
