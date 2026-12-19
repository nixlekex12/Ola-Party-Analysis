package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class i {

    @SerializedName("ad_id")
    private int a;

    @SerializedName("max_show_count")
    private int b;

    @SerializedName("show_interval_seconds")
    private int c;

    public i() {
        this.b = 1;
    }

    public final int a() {
        return this.a;
    }

    public final int b() {
        return this.b;
    }

    public final int c() {
        return this.c;
    }

    @NotNull
    public String toString() {
        return "AdItem(locationId=" + this.a + ", maxShowCount=" + this.b + ", showIntervalSeconds=" + this.c + ')';
    }
}
