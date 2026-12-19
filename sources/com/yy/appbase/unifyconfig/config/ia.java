package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes5.dex */
public final class ia {

    @SerializedName("rhythmFrequency")
    private long a;

    @SerializedName("min")
    private float b;

    @SerializedName("max")
    private float c;

    @SerializedName("ratio")
    private int d;

    public ia() {
        this.a = 40;
        this.b = 0.5f;
        this.c = 2.0f;
        this.d = 1;
    }

    public final float a() {
        return this.c;
    }

    public final float b() {
        return this.b;
    }

    public final int c() {
        return this.d;
    }

    public final long d() {
        return this.a;
    }
}
