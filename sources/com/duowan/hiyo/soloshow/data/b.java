package com.duowan.hiyo.soloshow.data;

import com.duowan.hiyo.soloshow.base.ProfileSetData;
import com.duowan.hiyo.soloshow.base.SoloPageData;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    @NotNull
    private final Map<String, SoloPageData> a;

    @NotNull
    private final Map<String, c> b;

    @NotNull
    private final Map<String, com.duowan.hiyo.soloshow.base.a> c;

    @NotNull
    private final Map<Long, ProfileSetData> d;

    public b() {
        this.a = new LinkedHashMap();
        this.b = new LinkedHashMap();
        this.c = new LinkedHashMap();
        this.d = new LinkedHashMap();
    }

    @NotNull
    public final Map<String, com.duowan.hiyo.soloshow.base.a> a() {
        return this.c;
    }

    @NotNull
    public final Map<String, SoloPageData> b() {
        return this.a;
    }

    @NotNull
    public final Map<String, c> c() {
        return this.b;
    }

    @NotNull
    public final Map<Long, ProfileSetData> d() {
        return this.d;
    }
}
