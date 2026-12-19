package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class fa {

    @SerializedName("dirName")
    @NotNull
    private String a;

    @SerializedName("value")
    private int b;

    public fa() {
        this.a = "";
    }

    @NotNull
    public final String a() {
        return this.a;
    }

    public final int b() {
        return this.b;
    }
}
