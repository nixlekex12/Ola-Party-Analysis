package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes5.dex */
public final class z2 {

    @SerializedName("stay_room_second")
    private int a;

    @SerializedName("guide_times")
    private int b;

    public z2() {
        this.a = 60;
        this.b = 1;
    }

    public final int a() {
        return this.a;
    }

    public final int b() {
        return this.b;
    }
}
