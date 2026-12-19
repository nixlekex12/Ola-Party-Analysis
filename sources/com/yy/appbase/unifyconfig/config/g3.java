package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class g3 {

    @SerializedName("channelActWebViewDeviceBlackList")
    @Nullable
    private final List<com.yy.appbase.unifyconfig.config.data.b> a;

    @SerializedName("channelScrollActWebViewDeviceBlackList")
    @Nullable
    private final List<com.yy.appbase.unifyconfig.config.data.b> b;

    @SerializedName("webViewReuseDeviceBlackList")
    @Nullable
    private final List<com.yy.appbase.unifyconfig.config.data.b> c;

    @SerializedName("maxCacheWebViewCount")
    @NotNull
    private final Map<Integer, Integer> d;

    public g3() {
        this.a = kotlin.collections.r.m();
        this.b = kotlin.collections.r.m();
        this.c = kotlin.collections.r.m();
        this.d = kotlin.collections.j0.k(new Pair[]{kotlin.o.a(1, 1), kotlin.o.a(2, 2), kotlin.o.a(3, 3)});
    }

    @Nullable
    public final List<com.yy.appbase.unifyconfig.config.data.b> a() {
        return this.a;
    }

    @Nullable
    public final List<com.yy.appbase.unifyconfig.config.data.b> b() {
        return this.b;
    }

    @NotNull
    public final Map<Integer, Integer> c() {
        return this.d;
    }

    @Nullable
    public final List<com.yy.appbase.unifyconfig.config.data.b> d() {
        return this.c;
    }
}
