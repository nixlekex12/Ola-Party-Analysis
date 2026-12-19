package com.yy.hiyo.bbs.base.bean.sectioninfo;

import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends b {

    @SerializedName(RemoteMessageConst.Notification.ICON)
    @NotNull
    private String a;

    @SerializedName("name")
    @NotNull
    private String b;

    @SerializedName("desc")
    @NotNull
    private String c;

    @SerializedName("start")
    private long d;

    @SerializedName("end")
    private long e;

    @SerializedName("jump")
    @NotNull
    private String f;

    @SerializedName("party_over")
    @NotNull
    private String g;

    @SerializedName("act_id")
    @NotNull
    private String h;

    public d() {
        this.a = "";
        this.b = "";
        this.c = "";
        this.f = "";
        this.g = "";
        this.h = "";
    }

    @NotNull
    public final String a() {
        return this.h;
    }

    @NotNull
    public final String b() {
        return this.c;
    }

    public final long c() {
        return this.e;
    }

    @NotNull
    public final String d() {
        return this.a;
    }

    @NotNull
    public final String e() {
        return this.f;
    }

    @NotNull
    public final String f() {
        return this.b;
    }

    @NotNull
    public final String g() {
        return this.g;
    }

    public final long h() {
        return this.d;
    }
}
