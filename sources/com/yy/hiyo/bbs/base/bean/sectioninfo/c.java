package com.yy.hiyo.bbs.base.bean.sectioninfo;

import com.google.gson.annotations.SerializedName;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends b {

    @SerializedName("act_id")
    @NotNull
    private String a;

    @SerializedName("cover")
    @NotNull
    private String b;

    @SerializedName("name")
    @NotNull
    private String c;

    @SerializedName("desc")
    @NotNull
    private String d;

    @SerializedName("start")
    private long e;

    @SerializedName("end")
    private long f;

    @SerializedName("jump")
    @NotNull
    private String g;

    @SerializedName("source")
    @NotNull
    private String h;

    public c() {
        this.a = "";
        this.b = "";
        this.c = "";
        this.d = "";
        this.g = "";
        this.h = "";
    }

    @NotNull
    public final String a() {
        return this.b;
    }

    @NotNull
    public final String b() {
        return this.d;
    }

    public final long c() {
        return this.f;
    }

    @NotNull
    public final String d() {
        return this.g;
    }

    @NotNull
    public final String e() {
        return this.c;
    }

    public final long f() {
        return this.e;
    }
}
