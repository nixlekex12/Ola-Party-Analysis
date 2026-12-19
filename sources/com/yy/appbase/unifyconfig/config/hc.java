package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class hc {

    @SerializedName("defaultList")
    @NotNull
    private List<String> a;

    @SerializedName("gameTitleMap")
    @NotNull
    private Map<String, List<String>> b;

    public hc() {
        this.a = new ArrayList();
        this.b = new LinkedHashMap();
    }

    @NotNull
    public final List<String> a() {
        return this.a;
    }

    @NotNull
    public final Map<String, List<String>> b() {
        return this.b;
    }
}
