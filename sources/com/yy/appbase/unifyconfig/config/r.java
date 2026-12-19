package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class r {

    @SerializedName("ad_list")
    @NotNull
    private List<i> a;

    @SerializedName("enable_windows")
    @NotNull
    private List<String> b;

    @SerializedName("abtest_action")
    @NotNull
    private String c;

    @SerializedName("back_from_background_seconds")
    private int d;

    @SerializedName("max_show_count")
    private int e;

    @SerializedName("max_show_count_per_user")
    private int f;

    public r() {
        this.a = kotlin.collections.r.m();
        this.b = kotlin.collections.r.m();
        this.c = "";
        this.d = 120;
        this.e = 1;
        this.f = 1;
    }

    @NotNull
    public final List<i> a() {
        return this.a;
    }

    public final int b() {
        return this.d;
    }

    @NotNull
    public final List<String> c() {
        return this.b;
    }

    public final int d() {
        return this.e;
    }

    public final int e() {
        return this.f;
    }

    @NotNull
    public String toString() {
        return "AppOpenAdData(adList=" + this.a + ", enableWindows=" + this.b + ", abTestAction='" + this.c + "', backFromBackgroundSeconds=" + this.d + ", maxShowCount=" + this.e + ')';
    }
}
