package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes5.dex */
public final class a0 {

    @SerializedName("playTime")
    private long a;

    @SerializedName("dayTimes")
    private long b;

    public a0() {
        this.b = 1;
    }

    public final long a() {
        return this.b;
    }

    public final long b() {
        return this.a;
    }
}
