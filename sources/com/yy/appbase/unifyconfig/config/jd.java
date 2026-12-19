package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class jd {

    @SerializedName("defaultVolume")
    private final int a;

    @SerializedName("musicList")
    @NotNull
    private final List<hd> b;

    @SerializedName("volumeMap")
    @NotNull
    private final Map<String, Integer> c;

    public jd() {
        this.a = 40;
        this.b = new ArrayList();
        this.c = new LinkedHashMap();
    }

    public final int a() {
        return this.a;
    }

    @NotNull
    public final List<hd> b() {
        return this.b;
    }

    @NotNull
    public final Map<String, Integer> c() {
        return this.c;
    }
}
