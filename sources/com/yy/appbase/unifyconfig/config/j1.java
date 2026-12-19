package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class j1 {

    @SerializedName("is_func_on")
    private boolean a;

    @SerializedName("level_url")
    @Nullable
    private String b;

    @SerializedName("dashboard_url")
    @Nullable
    private String c;

    public j1() {
    }

    @Nullable
    public final String a() {
        return this.c;
    }

    @Nullable
    public final String b() {
        return this.b;
    }
}
