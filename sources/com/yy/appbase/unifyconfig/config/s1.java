package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes5.dex */
public final class s1 {

    @SerializedName("enableSwitchWhenSceneChange")
    private boolean a;

    @SerializedName("enableSwitch3d")
    private boolean b;

    @SerializedName("scene_data_refresh_interval")
    private long c;

    @SerializedName("refresh_scene_data_on_login")
    private boolean d;

    public s1() {
        this.a = true;
    }

    public final boolean a() {
        return this.b;
    }

    public final boolean b() {
        return this.a;
    }

    public final boolean c() {
        return this.d;
    }

    public final long d() {
        return this.c;
    }
}
