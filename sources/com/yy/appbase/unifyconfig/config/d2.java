package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class d2 {

    @SerializedName("forceClosedGidList")
    @NotNull
    private List<String> a;

    public d2() {
        this.a = new ArrayList();
    }

    @NotNull
    public final List<String> a() {
        return this.a;
    }
}
