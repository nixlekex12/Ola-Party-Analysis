package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class n3 {

    @SerializedName("lang")
    @NotNull
    private String a;

    @SerializedName("text")
    @Nullable
    private List<String> b;

    public n3() {
        this.a = "";
    }

    @NotNull
    public final String a() {
        return this.a;
    }

    @Nullable
    public final List<String> b() {
        return this.b;
    }
}
