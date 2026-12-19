package com.joyy.hiyo.setting.security.password;

import com.google.gson.annotations.SerializedName;
import com.yy.hiyo.http.BaseRes;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class p extends BaseRes {

    @SerializedName("rest_count")
    private int d;

    @SerializedName("token")
    @NotNull
    private String e;

    @SerializedName("rest_ttl")
    private int f;

    public p() {
        this.e = "";
    }

    public final int d() {
        return this.d;
    }

    public final int e() {
        return this.f;
    }

    @NotNull
    public final String f() {
        return this.e;
    }
}
