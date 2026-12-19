package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class gd {

    @SerializedName("frequency")
    private long a;

    @SerializedName("lowFrequency")
    private long b;

    @SerializedName("enableLipSync")
    private boolean c;

    @SerializedName("resList")
    @NotNull
    private List<q7> d;

    @SerializedName("lipSyncSceneList")
    @NotNull
    private List<String> e;

    @SerializedName("lipSyncSceneConfig")
    @NotNull
    private Map<String, b7> f;

    @SerializedName("lipSyncFilterBs")
    private int g;

    @SerializedName("lipSyncConfig")
    @NotNull
    private a7 h;

    @SerializedName("enableSpaceSound")
    private boolean i;

    @SerializedName("spaceSoundSceneRange")
    @NotNull
    private Map<String, Float> j;

    @SerializedName("spaceSoundSceneList")
    @NotNull
    private List<String> k;

    @SerializedName("enableRhythm")
    private boolean l;

    @SerializedName("rhythmBelowAndIncludeLevel")
    private int m;

    @SerializedName("rhythmModelList")
    @NotNull
    private List<String> n;

    @SerializedName("rhythmConfig")
    @NotNull
    private ia o;

    @SerializedName("metaBoltEnable")
    private boolean p;

    public gd() {
        this.a = 40;
        this.b = 67;
        this.c = true;
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.f = new LinkedHashMap();
        this.g = 3;
        this.h = new a7();
        this.i = true;
        this.j = new LinkedHashMap();
        this.k = new ArrayList();
        this.l = true;
        this.n = new ArrayList();
        this.o = new ia();
        this.p = true;
    }

    public final boolean a() {
        return this.c;
    }

    public final boolean b() {
        return this.l;
    }

    public final boolean c() {
        return this.i;
    }

    public final long d() {
        return this.a;
    }

    @NotNull
    public final a7 e() {
        return this.h;
    }

    public final int f() {
        return this.g;
    }

    @NotNull
    public final Map<String, b7> g() {
        return this.f;
    }

    @NotNull
    public final List<String> h() {
        return this.e;
    }

    public final long i() {
        return this.b;
    }

    public final boolean j() {
        return this.p;
    }

    @NotNull
    public final List<q7> k() {
        return this.d;
    }

    public final int l() {
        return this.m;
    }

    @NotNull
    public final ia m() {
        return this.o;
    }

    @NotNull
    public final List<String> n() {
        return this.n;
    }

    @NotNull
    public final List<String> o() {
        return this.k;
    }

    @NotNull
    public final Map<String, Float> p() {
        return this.j;
    }
}
