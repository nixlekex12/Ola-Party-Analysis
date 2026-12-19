package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class oa {

    @SerializedName("room_bg")
    @Nullable
    private List<pa> a;

    @SerializedName("game_loading_resource")
    @Nullable
    private List<pa> b;

    @SerializedName("mp4_phone_level")
    private int c;

    public oa() {
        this.c = 3;
    }

    @Nullable
    public final List<pa> a() {
        return this.b;
    }

    public final int b() {
        return this.c;
    }

    @Nullable
    public final List<pa> c() {
        return this.a;
    }
}
