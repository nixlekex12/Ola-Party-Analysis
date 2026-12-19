package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class x5 {

    @SerializedName("enable")
    private boolean a;

    @SerializedName("tip_link")
    @Nullable
    private String b;

    @SerializedName("show_label")
    private boolean c;

    public x5() {
        this.a = true;
    }

    public final boolean a() {
        return this.a;
    }

    public final boolean b() {
        return this.c;
    }

    @Nullable
    public final String c() {
        return this.b;
    }
}
