package com.yy.appbase.unifyconfig.config.album;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class b {

    @SerializedName("hidi_black_list")
    @Nullable
    private List<String> a;

    @SerializedName("device_black_list")
    @Nullable
    private List<c> b;

    public b() {
    }

    @Nullable
    public final List<c> a() {
        return this.b;
    }

    @Nullable
    public final List<String> b() {
        return this.a;
    }
}
