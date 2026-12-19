package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class x9 {

    @SerializedName("manAvatars")
    @Nullable
    private List<v9> a;

    @SerializedName("womanAvatars")
    @Nullable
    private List<v9> b;

    public x9() {
    }

    @Nullable
    public final List<v9> a() {
        return this.a;
    }

    @Nullable
    public final List<v9> b() {
        return this.b;
    }
}
