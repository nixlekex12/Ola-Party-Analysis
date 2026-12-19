package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class bd {

    @SerializedName("excludeSdkList")
    @NotNull
    private List<Integer> a;

    @SerializedName("otherData")
    @NotNull
    private cd b;

    public bd() {
        this.a = new ArrayList();
        this.b = new cd();
    }

    @NotNull
    public final List<Integer> a() {
        return this.a;
    }

    @NotNull
    public final cd b() {
        return this.b;
    }
}
