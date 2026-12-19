package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class rb {

    @SerializedName("fill_guide_team_up_list")
    private boolean a;

    @SerializedName("gameSeatCount")
    @NotNull
    private Map<String, Integer> b;

    @SerializedName("defaultGameMap")
    @NotNull
    private Map<String, String> c;

    @SerializedName("notify_max_times")
    private int d;

    @SerializedName("notify_interval")
    private int e;

    @SerializedName("notify_room_max_times")
    private int f;

    public rb() {
        this.b = new LinkedHashMap();
        this.c = new LinkedHashMap();
    }

    @NotNull
    public final Map<String, String> a() {
        return this.c;
    }

    @NotNull
    public final Map<String, Integer> b() {
        return this.b;
    }

    public final int c() {
        return this.e;
    }

    public final int d() {
        return this.d;
    }

    public final int e() {
        return this.f;
    }
}
