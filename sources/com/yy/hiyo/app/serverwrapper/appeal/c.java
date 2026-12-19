package com.yy.hiyo.app.serverwrapper.appeal;

import com.google.gson.annotations.SerializedName;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class c {

    @SerializedName("name")
    @NotNull
    private String a;

    @SerializedName("vid")
    private int b;

    @SerializedName("uid")
    private long c;

    @SerializedName("begin_time")
    private int d;

    @SerializedName("end_time")
    private int e;

    @SerializedName("offset")
    private int f;

    @SerializedName("limit")
    private int g;

    public c() {
        this.a = "";
        this.g = 1;
    }

    public final void a(long r1) {
        this.c = r1;
    }
}
