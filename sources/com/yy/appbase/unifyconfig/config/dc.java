package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class dc {

    @SerializedName("showTime")
    private long a;

    @SerializedName("showCount")
    private int b;

    @SerializedName("map")
    @NotNull
    private Map<String, z9> c;

    public dc() {
        this.b = 3;
        this.c = new LinkedHashMap();
    }

    @NotNull
    public final Map<String, z9> a() {
        return this.c;
    }
}
