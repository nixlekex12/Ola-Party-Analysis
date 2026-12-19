package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class c0 {

    @SerializedName("btnMap")
    @NotNull
    private Map<String, String> a;

    public c0() {
        this.a = new LinkedHashMap();
    }

    @NotNull
    public final Map<String, String> a() {
        return this.a;
    }
}
