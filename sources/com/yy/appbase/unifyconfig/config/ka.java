package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class ka {

    @SerializedName("seatBg")
    @NotNull
    private String a;

    @SerializedName("avatarBg")
    @NotNull
    private String b;

    @SerializedName("seatEmptyBg")
    @NotNull
    private String c;

    @SerializedName("seatLockBg")
    @NotNull
    private String d;

    @SerializedName("startBtnBg")
    @NotNull
    private String e;

    @SerializedName("defaultSeatCount")
    private final int f;

    public ka() {
        this.a = "";
        this.b = "";
        this.c = "";
        this.d = "";
        this.e = "";
        this.f = 8;
    }

    @NotNull
    public final String a() {
        return this.b;
    }

    public final int b() {
        return this.f;
    }

    @NotNull
    public final String c() {
        return this.a;
    }

    @NotNull
    public final String d() {
        return this.c;
    }

    @NotNull
    public final String e() {
        return this.d;
    }

    @NotNull
    public final String f() {
        return this.e;
    }
}
