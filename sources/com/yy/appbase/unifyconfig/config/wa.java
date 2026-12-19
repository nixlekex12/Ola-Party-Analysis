package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class wa {

    @SerializedName("codeList")
    @NotNull
    private List<String> a;

    @SerializedName("regionList")
    @NotNull
    private List<String> b;

    public wa() {
        this.a = new ArrayList();
        this.b = new ArrayList();
    }

    @NotNull
    public final List<String> a() {
        return this.a;
    }

    @NotNull
    public final List<String> b() {
        return this.b;
    }
}
