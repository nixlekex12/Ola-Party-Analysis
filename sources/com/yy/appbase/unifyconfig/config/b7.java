package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class b7 {

    @SerializedName("lowDeviceEnable")
    private boolean a;

    @SerializedName("limitLipSyncModelList")
    @NotNull
    private List<String> b;

    @SerializedName("lipSyncBelowAndIncludeLevel")
    private int c;

    @SerializedName("lipSyncModelList")
    @NotNull
    private final List<String> d;

    @SerializedName("lipSyncMinMemory")
    private int e;

    @SerializedName("closeBelowMemory")
    private int f;

    public b7() {
        this.a = true;
        this.b = new ArrayList();
        this.d = new ArrayList();
        this.e = 3072;
    }

    public final int a() {
        return this.f;
    }

    @NotNull
    public final List<String> b() {
        return this.b;
    }

    public final int c() {
        return this.c;
    }

    public final int d() {
        return this.e;
    }

    @NotNull
    public final List<String> e() {
        return this.d;
    }

    public final boolean f() {
        return this.a;
    }
}
