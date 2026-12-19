package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class h {

    @SerializedName("wifi")
    private final int a;

    @SerializedName("nowifi")
    private final int b;

    @SerializedName("bidPlatform")
    @NotNull
    private final List<Integer> c;

    @SerializedName("native_ad_cache_size")
    private final int d;

    @SerializedName("use_google_extra_bundle")
    private final boolean e;

    @SerializedName("lc_ad_config")
    @Nullable
    private final LcAdConfig f;

    @SerializedName("ad_platform_configs")
    @Nullable
    private final List<j> g;

    @SerializedName("cache_time_when_expired")
    private final int h;

    public h() {
        this.a = 15;
        this.b = 20;
        this.c = kotlin.collections.r.m();
        this.e = true;
        this.h = 2;
    }

    @NotNull
    public final List<Integer> a() {
        return this.c;
    }

    public final int b() {
        return this.h;
    }

    @Nullable
    public final LcAdConfig c() {
        return this.f;
    }

    public final int d() {
        return this.d;
    }

    public final int e() {
        return this.b;
    }

    @Nullable
    public final List<j> f() {
        return this.g;
    }

    public final boolean g() {
        return this.e;
    }

    public final int h() {
        return this.a;
    }
}
