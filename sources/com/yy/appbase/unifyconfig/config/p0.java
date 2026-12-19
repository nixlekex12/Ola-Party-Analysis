package com.yy.appbase.unifyconfig.config;

import com.google.android.gms.common.ConnectionResult;
import com.google.gson.annotations.SerializedName;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class p0 {

    @SerializedName("reason")
    @NotNull
    private String a;

    @SerializedName("block")
    @NotNull
    private String b;

    @SerializedName("video_bitrate")
    private int c;

    @SerializedName("img_wRatio")
    private float d;

    @SerializedName("img_hRatio")
    private float e;

    public p0() {
        this.a = "";
        this.b = "";
        this.c = ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED;
        this.d = 1.0f;
        this.e = 1.5f;
    }

    public final float a() {
        return this.e;
    }

    public final float b() {
        return this.d;
    }

    @NotNull
    public final String c() {
        return this.a;
    }

    public final int d() {
        return this.c;
    }
}
