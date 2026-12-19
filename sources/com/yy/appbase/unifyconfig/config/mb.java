package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class mb {

    @SerializedName("belowAndIncludeLevelInMeTab")
    private int a;

    @SerializedName("belowAndIncludeLevel")
    private int b;

    @SerializedName("belowAndIncludeLevelNotInIM")
    private int c;

    @SerializedName("belowAndIncludeLevelNotInVoiceRoom")
    private int d;

    @SerializedName("belowAndIncludeLevelNotInParty3d")
    private int e;

    @SerializedName("imExcludeModels")
    @NotNull
    private List<String> f;

    @SerializedName("voiceRoomExcludeModels")
    @NotNull
    private List<String> g;

    @SerializedName("party3dExcludeModels")
    @NotNull
    private List<String> h;

    @SerializedName("notUseUidInImAndRooms")
    @NotNull
    private List<Long> i;

    @SerializedName("excludePlugin")
    @NotNull
    private List<String> j;

    @SerializedName("excludePluginMode")
    @NotNull
    private List<Integer> k;

    @SerializedName("minMemory")
    private int l;

    @SerializedName("staticImgOptMeLevel")
    private int m;

    @SerializedName("staticImgOptProfileLevel")
    private int n;

    @SerializedName("soloShowGameLifeCycleSwitch")
    private boolean o;

    public mb() {
        this.f = new ArrayList();
        this.g = new ArrayList();
        this.h = new ArrayList();
        this.i = new ArrayList();
        this.j = new ArrayList();
        this.k = new ArrayList();
        this.l = -1;
        this.m = -2;
        this.n = -2;
    }

    public final int a() {
        return this.b;
    }

    public final int b() {
        return this.c;
    }

    public final int c() {
        return this.e;
    }

    public final int d() {
        return this.d;
    }

    @NotNull
    public final List<String> e() {
        return this.j;
    }

    @NotNull
    public final List<Integer> f() {
        return this.k;
    }

    @NotNull
    public final List<String> g() {
        return this.f;
    }

    public final int h() {
        return this.l;
    }

    @NotNull
    public final List<Long> i() {
        return this.i;
    }

    @NotNull
    public final List<String> j() {
        return this.h;
    }

    public final boolean k() {
        return this.o;
    }

    public final int l() {
        return this.m;
    }

    public final int m() {
        return this.n;
    }

    @NotNull
    public final List<String> n() {
        return this.g;
    }
}
