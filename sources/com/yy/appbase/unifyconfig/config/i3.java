package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class i3 {

    @SerializedName("mode")
    private int a;

    @SerializedName("disable_all")
    private boolean b;

    @SerializedName("disable_ids")
    @Nullable
    private List<String> c;

    public i3() {
        this.b = true;
        this.c = kotlin.collections.r.m();
    }

    public final boolean a() {
        return this.b;
    }

    @Nullable
    public final List<String> b() {
        return this.c;
    }

    public final int c() {
        return this.a;
    }
}
