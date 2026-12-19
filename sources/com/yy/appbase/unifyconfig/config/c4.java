package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class c4 {

    @SerializedName("enterType2ePath")
    @NotNull
    private HashMap<String, String> a;

    @SerializedName("ePath2text")
    @NotNull
    private HashMap<String, String> b;

    public c4() {
        this.a = new HashMap();
        this.b = new HashMap();
    }

    @NotNull
    public final HashMap<String, String> a() {
        return this.b;
    }

    @NotNull
    public final HashMap<String, String> b() {
        return this.a;
    }
}
