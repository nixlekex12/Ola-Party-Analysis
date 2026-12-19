package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes5.dex */
public final class wc {

    @SerializedName("activeValue")
    private float a;

    @SerializedName("useMin")
    private int b;

    public wc() {
        this.a = 0.7f;
        this.b = 30;
    }

    public final float a() {
        return this.a;
    }

    public final int b() {
        return this.b;
    }
}
