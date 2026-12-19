package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes5.dex */
public final class l2 {

    @SerializedName("lessApi")
    private int a;

    @SerializedName("enableNewApi")
    private boolean b;

    public l2() {
        this.a = 30;
        this.b = true;
    }

    public final boolean a() {
        return this.b;
    }

    public final int b() {
        return this.a;
    }
}
