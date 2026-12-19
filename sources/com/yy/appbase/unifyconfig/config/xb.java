package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class xb {

    @SerializedName("map")
    @NotNull
    private Map<String, ka> a;

    @SerializedName("enableReLoadBg")
    private boolean b;

    public xb() {
        this.a = new LinkedHashMap();
    }

    public final boolean a() {
        return this.b;
    }

    @NotNull
    public final Map<String, ka> b() {
        return this.a;
    }
}
