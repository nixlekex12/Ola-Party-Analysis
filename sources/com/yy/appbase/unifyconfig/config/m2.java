package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes5.dex */
public final class m2 {

    @SerializedName("pic_limit")
    private boolean a;

    @SerializedName("voice_limit")
    private boolean b;

    public m2() {
        this.a = true;
        this.b = true;
    }

    public final boolean a() {
        return this.a;
    }

    public final boolean b() {
        return this.b;
    }
}
