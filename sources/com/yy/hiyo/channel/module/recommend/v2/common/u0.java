package com.yy.hiyo.channel.module.recommend.v2.common;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class u0 extends a {

    @NotNull
    private final Object a;

    @Nullable
    private com.yy.appbase.recommend.bean.p b;

    @Nullable
    private com.yy.hiyo.channel.module.recommend.base.bean.a0 c;

    @Nullable
    private com.yy.appbase.common.helper.i d;

    public u0(@NotNull Object r2) {
        Intrinsics.checkNotNullParameter(r2, "module");
        super(null);
        this.a = r2;
    }

    @Nullable
    public final com.yy.hiyo.channel.module.recommend.base.bean.a0 a() {
        return this.c;
    }

    @NotNull
    public final Object b() {
        return this.a;
    }

    @Nullable
    public final com.yy.appbase.recommend.bean.p c() {
        return this.b;
    }

    @Nullable
    public final com.yy.appbase.common.helper.i d() {
        return this.d;
    }

    public final void e(@Nullable com.yy.hiyo.channel.module.recommend.base.bean.a0 r1) {
        this.c = r1;
    }

    public final void f(@Nullable com.yy.appbase.recommend.bean.p r1) {
        this.b = r1;
    }

    public final void g(@Nullable com.yy.appbase.common.helper.i r1) {
        this.d = r1;
    }

    @NotNull
    public String toString() {
        return "OnTabModuleShow";
    }
}
