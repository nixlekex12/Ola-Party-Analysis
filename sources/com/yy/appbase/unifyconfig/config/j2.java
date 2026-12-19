package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes5.dex */
public final class j2 {

    @SerializedName("cacheTime")
    private long a;

    @SerializedName("cacheSize")
    private int b;

    public j2() {
        this.a = 1202000;
        this.b = 30;
    }

    public final int a() {
        return this.b;
    }

    public final long b() {
        return this.a;
    }
}
