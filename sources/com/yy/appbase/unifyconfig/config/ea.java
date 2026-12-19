package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class ea {

    @SerializedName("isSupportConfig")
    private boolean a;

    @SerializedName("isSupportInvisiblePropPreload")
    private boolean b;

    @SerializedName("isSupportInvisiblePropPreloadDir")
    @Nullable
    private List<String> c;

    @SerializedName("preloadPropWhiteList")
    @Nullable
    private List<Integer> d;

    @SerializedName("newInstallUserPreloadTotal")
    private int e;

    @SerializedName("newInstallUserPreloadDirCount")
    @Nullable
    private List<fa> f;

    @SerializedName("validityData")
    private int g;

    @SerializedName("dirValidityData")
    @Nullable
    private List<fa> h;

    @SerializedName("mobileNetworkPreloadTotal")
    private int i;

    @SerializedName("mobileNetworkPreloadDirCount")
    @Nullable
    private List<fa> j;

    @SerializedName("supportDeleteVersion")
    private int k;

    public ea() {
        this.e = 10;
        this.i = 50;
    }

    @Nullable
    public final List<fa> a() {
        return this.h;
    }

    @Nullable
    public final List<fa> b() {
        return this.j;
    }

    public final int c() {
        return this.i;
    }

    @Nullable
    public final List<fa> d() {
        return this.f;
    }

    public final int e() {
        return this.e;
    }

    @Nullable
    public final List<Integer> f() {
        return this.d;
    }

    public final int g() {
        return this.k;
    }

    public final int h() {
        return this.g;
    }

    public final boolean i() {
        return this.a;
    }

    public final boolean j() {
        return this.b;
    }

    @Nullable
    public final List<String> k() {
        return this.c;
    }
}
