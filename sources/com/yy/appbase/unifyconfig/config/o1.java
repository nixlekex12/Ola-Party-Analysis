package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class o1 {

    @SerializedName("cpuList")
    @NotNull
    private List<String> a;

    public o1() {
        this.a = new ArrayList();
    }

    @NotNull
    public final List<String> a() {
        return this.a;
    }
}
