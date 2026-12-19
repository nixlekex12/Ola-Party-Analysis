package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes5.dex */
public final class m5 {

    @SerializedName("enable")
    private boolean a;

    @SerializedName("freshMin")
    private int b;

    public m5() {
        this.a = true;
        this.b = 3;
    }

    public final boolean a() {
        return this.a;
    }

    public final int b() {
        return this.b;
    }
}
