package com.yy.hiyo.channel.module.recommend.v2.common;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class w extends a {

    @NotNull
    private final String a;

    @Nullable
    private com.yy.appbase.recommend.bean.p b;

    @Nullable
    private com.yy.hiyo.channel.module.recommend.base.bean.a0 c;

    @Nullable
    private com.yy.hiyo.channel.module.recommend.base.bean.n d;

    public w(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "jumpUrl");
        super(null);
        this.a = r2;
    }

    @Nullable
    public final com.yy.hiyo.channel.module.recommend.base.bean.n a() {
        return this.d;
    }

    @Nullable
    public final com.yy.hiyo.channel.module.recommend.base.bean.a0 b() {
        return this.c;
    }

    @NotNull
    public final String c() {
        return this.a;
    }

    @Nullable
    public final com.yy.appbase.recommend.bean.p d() {
        return this.b;
    }

    public final void e(@Nullable com.yy.hiyo.channel.module.recommend.base.bean.n r1) {
        this.d = r1;
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof w) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.a, ((w) r4).a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final void f(@Nullable com.yy.hiyo.channel.module.recommend.base.bean.a0 r1) {
        this.c = r1;
    }

    public final void g(@Nullable com.yy.appbase.recommend.bean.p r1) {
        this.b = r1;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @NotNull
    public String toString() {
        return "OnLotteryClick(jumpUrl=" + this.a + ')';
    }
}
