package com.yy.hiyo.channel.module.recommend.v2.common;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class p0 extends a {

    @NotNull
    private final com.yy.hiyo.channel.module.recommend.base.bean.i a;

    @Nullable
    private com.yy.hiyo.channel.module.recommend.base.bean.h b;

    @Nullable
    private com.yy.appbase.recommend.bean.p c;

    @Nullable
    private com.yy.hiyo.channel.module.recommend.base.bean.a0 d;

    public p0(@NotNull com.yy.hiyo.channel.module.recommend.base.bean.i r2) {
        Intrinsics.checkNotNullParameter(r2, "item");
        super(null);
        this.a = r2;
    }

    @Nullable
    public final com.yy.hiyo.channel.module.recommend.base.bean.h a() {
        return this.b;
    }

    @NotNull
    public final com.yy.hiyo.channel.module.recommend.base.bean.i b() {
        return this.a;
    }

    @Nullable
    public final com.yy.hiyo.channel.module.recommend.base.bean.a0 c() {
        return this.d;
    }

    @Nullable
    public final com.yy.appbase.recommend.bean.p d() {
        return this.c;
    }

    public final void e(@Nullable com.yy.hiyo.channel.module.recommend.base.bean.h r1) {
        this.b = r1;
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof p0) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.a, ((p0) r4).a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final void f(@Nullable com.yy.hiyo.channel.module.recommend.base.bean.a0 r1) {
        this.d = r1;
    }

    public final void g(@Nullable com.yy.appbase.recommend.bean.p r1) {
        this.c = r1;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @NotNull
    public String toString() {
        return "OnTabFollowReminderItemClick(uid=" + this.a.i() + ", channelId=" + this.a.b() + ')';
    }
}
