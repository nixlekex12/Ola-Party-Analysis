package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes5.dex */
public final class w1 {

    @SerializedName("showEnable")
    private boolean a;

    @SerializedName("autoDefaultTransId")
    private int b;

    @SerializedName("hdTransId")
    private int c;

    @SerializedName("sdTransId")
    private int d;

    public w1() {
        this.a = true;
        this.d = 2;
    }

    public final int a() {
        return this.b;
    }

    public final int b() {
        return this.c;
    }

    public final int c() {
        return this.d;
    }
}
