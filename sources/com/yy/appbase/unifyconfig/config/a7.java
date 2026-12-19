package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class a7 {

    @SerializedName("bs_post_smooth")
    @NotNull
    private final String a;

    @SerializedName("head_post_smooth")
    @NotNull
    private final String b;

    @SerializedName("head_post_alpha")
    @NotNull
    private final String c;

    @SerializedName("jawDrop")
    @NotNull
    private final String d;

    @SerializedName("jawThrust")
    @NotNull
    private final String e;

    @SerializedName("pucker")
    @NotNull
    private final String f;

    @SerializedName("use_random_pose")
    @NotNull
    private final String g;

    @SerializedName("jawDropLipTowards")
    @NotNull
    private final String h;

    @SerializedName("funneler")
    @NotNull
    private final String i;

    public a7() {
        this.a = "0.0";
        this.b = "0.8";
        this.c = "0.5";
        this.d = "1.2";
        this.e = "1.5";
        this.f = "1.5";
        this.g = "1.0";
        this.h = "0.6";
        this.i = "1.5";
    }

    @NotNull
    public final String a() {
        return this.a;
    }

    @NotNull
    public final String b() {
        return this.i;
    }

    @NotNull
    public final String c() {
        return this.c;
    }

    @NotNull
    public final String d() {
        return this.b;
    }

    @NotNull
    public final String e() {
        return this.d;
    }

    @NotNull
    public final String f() {
        return this.h;
    }

    @NotNull
    public final String g() {
        return this.e;
    }

    @NotNull
    public final String h() {
        return this.f;
    }

    @NotNull
    public final String i() {
        return this.g;
    }
}
