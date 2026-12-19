package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class v6 {

    @SerializedName("coderate")
    private int a;

    @SerializedName("newCoderate")
    private int b;

    @SerializedName("cpuList")
    @NotNull
    private List<String> c;

    @SerializedName("defaultCodeRate")
    private int d;

    public v6() {
        this.a = 1;
        this.b = 1;
        this.c = new ArrayList();
        this.d = 1;
    }

    @NotNull
    public final List<String> a() {
        return this.c;
    }

    public final int b() {
        return this.d;
    }

    public final int c() {
        return this.b;
    }
}
