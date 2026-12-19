package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class cd {

    @SerializedName("excludeSdkList")
    @NotNull
    private List<Integer> a;

    @SerializedName("excludeModels")
    @NotNull
    private List<String> b;

    public cd() {
        this.a = new ArrayList();
        this.b = new ArrayList();
    }

    @NotNull
    public final List<String> a() {
        return this.b;
    }

    @NotNull
    public final List<Integer> b() {
        return this.a;
    }
}
