package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class p5 {

    @SerializedName("supportGidList")
    @NotNull
    private List<String> a;

    @SerializedName("maxAvatarSize")
    private int b;

    public p5() {
        this.a = new ArrayList();
        this.b = 6;
    }

    public final int a() {
        return this.b;
    }

    @NotNull
    public final List<String> b() {
        return this.a;
    }
}
