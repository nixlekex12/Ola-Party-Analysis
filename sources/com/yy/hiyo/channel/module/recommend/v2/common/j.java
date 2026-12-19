package com.yy.hiyo.channel.module.recommend.v2.common;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class j extends a {

    @NotNull
    private final com.yy.hiyo.channel.module.recommend.base.bean.i a;

    @Nullable
    private com.yy.hiyo.channel.module.recommend.base.bean.h b;

    public j(@NotNull com.yy.hiyo.channel.module.recommend.base.bean.i r2) {
        Intrinsics.checkNotNullParameter(r2, "item");
        super(null);
        this.a = r2;
    }

    @NotNull
    public final com.yy.hiyo.channel.module.recommend.base.bean.i a() {
        return this.a;
    }

    public final void b(@Nullable com.yy.hiyo.channel.module.recommend.base.bean.h r1) {
        this.b = r1;
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof j) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.a, ((j) r4).a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @NotNull
    public String toString() {
        return "OnFollowReminderItemShow(uid=" + this.a.i() + ", channelId=" + this.a.b() + ')';
    }
}
