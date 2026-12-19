package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes5.dex */
public final class bc {

    @SerializedName("delay")
    private long a;

    @SerializedName("match_timeout")
    private long b;

    public bc() {
        this.b = 5000;
    }

    public final long a() {
        return this.a;
    }

    public final long b() {
        return this.b;
    }
}
