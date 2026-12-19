package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class y6 {

    @SerializedName("userTypeMap")
    @NotNull
    private Map<String, wc> a;

    @SerializedName("toTabMap")
    @NotNull
    private Map<String, String> b;

    public y6() {
        this.a = new LinkedHashMap();
        this.b = new LinkedHashMap();
    }

    @NotNull
    public final Map<String, String> a() {
        return this.b;
    }

    @NotNull
    public final Map<String, wc> b() {
        return this.a;
    }
}
