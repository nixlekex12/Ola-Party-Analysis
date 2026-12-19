package com.yy.hiyo.channel.module.recommend.v2.data;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.t;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a {

    @NotNull
    private final t<Boolean> a;

    @NotNull
    private final List<com.yy.appbase.recommend.bean.c> b;

    @NotNull
    private final t<Boolean> c;
    private long d;

    public a() {
        t<Boolean> r0 = new t();
        this.a = r0;
        this.b = new ArrayList();
        this.c = new t();
        r0.q(Boolean.FALSE);
    }

    public final long a() {
        return this.d;
    }

    @NotNull
    public final t<Boolean> b() {
        return this.c;
    }

    @NotNull
    public final t<Boolean> c() {
        return this.a;
    }

    @NotNull
    public final List<com.yy.appbase.recommend.bean.c> d() {
        return this.b;
    }

    @NotNull
    public abstract LiveData<com.yy.appbase.common.m<com.yy.appbase.common.k<com.yy.appbase.recommend.bean.c>>> e(@Nullable String r1);

    @NotNull
    public abstract LiveData<com.yy.appbase.common.m<com.yy.appbase.common.k<com.yy.appbase.recommend.bean.c>>> f(@Nullable String r1);

    public final void g(long r1) {
        this.d = r1;
    }
}
