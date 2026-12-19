package com.yy.hiyo.channel.module.recommend.v2.common;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class a0 extends a {

    @NotNull
    private final com.yy.appbase.recommend.bean.c a;

    @Nullable
    private com.yy.hiyo.channel.module.recommend.base.bean.n b;

    @Nullable
    private com.yy.hiyo.channel.module.recommend.base.bean.a0 c;
    private boolean d;

    public a0(@NotNull com.yy.appbase.recommend.bean.c r2) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        super(null);
        this.a = r2;
    }

    @NotNull
    public final com.yy.appbase.recommend.bean.c a() {
        return this.a;
    }

    @Nullable
    public final com.yy.hiyo.channel.module.recommend.base.bean.n b() {
        return this.b;
    }

    @Nullable
    public final com.yy.hiyo.channel.module.recommend.base.bean.a0 c() {
        return this.c;
    }

    public final boolean d() {
        return this.d;
    }

    public final void e(@Nullable com.yy.hiyo.channel.module.recommend.base.bean.n r1) {
        this.b = r1;
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof a0) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.a, ((a0) r4).a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final void f(@Nullable com.yy.hiyo.channel.module.recommend.base.bean.a0 r1) {
        this.c = r1;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @NotNull
    public String toString() {
        return "OnMorePageChannelClick(channelId=" + this.a.getId() + ')';
    }
}
