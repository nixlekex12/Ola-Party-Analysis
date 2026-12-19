package com.yy.hiyo.channel.module.recommend.v2.common;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class l extends a {

    @NotNull
    private final com.yy.hiyo.channel.module.recommend.base.bean.k a;

    public l(@NotNull com.yy.hiyo.channel.module.recommend.base.bean.k r2) {
        Intrinsics.checkNotNullParameter(r2, "friends");
        super(null);
        this.a = r2;
    }

    @NotNull
    public final com.yy.hiyo.channel.module.recommend.base.bean.k a() {
        return this.a;
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof l) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.a, ((l) r4).a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @NotNull
    public String toString() {
        return "OnFriendsRefreshClick(id=" + this.a.c() + ')';
    }
}
