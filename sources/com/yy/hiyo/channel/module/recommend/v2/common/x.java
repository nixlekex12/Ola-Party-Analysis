package com.yy.hiyo.channel.module.recommend.v2.common;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class x extends a {

    @NotNull
    private final com.yy.hiyo.channel.module.recommend.base.bean.d0 a;

    @Nullable
    private com.yy.appbase.recommend.bean.p b;

    @Nullable
    private com.yy.hiyo.channel.module.recommend.base.bean.a0 c;

    @Nullable
    private com.yy.appbase.common.helper.i d;

    public x(@NotNull com.yy.hiyo.channel.module.recommend.base.bean.d0 r2) {
        Intrinsics.checkNotNullParameter(r2, "group");
        super(null);
        this.a = r2;
    }

    @NotNull
    public final com.yy.hiyo.channel.module.recommend.base.bean.d0 a() {
        return this.a;
    }

    @Nullable
    public final com.yy.hiyo.channel.module.recommend.base.bean.a0 b() {
        return this.c;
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

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof x) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.a, ((x) r4).a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final void f(@Nullable com.yy.appbase.recommend.bean.p r1) {
        this.b = r1;
    }

    public final void g(@Nullable com.yy.appbase.common.helper.i r1) {
        this.d = r1;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @NotNull
    public String toString() {
        return "OnLotteryGroupShow(group=" + this.a + ')';
    }
}
