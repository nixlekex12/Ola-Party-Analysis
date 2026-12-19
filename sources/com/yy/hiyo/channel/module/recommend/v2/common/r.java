package com.yy.hiyo.channel.module.recommend.v2.common;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class r extends a {

    @NotNull
    private final com.yy.hiyo.channel.module.recommend.base.bean.n a;

    public r(@NotNull com.yy.hiyo.channel.module.recommend.base.bean.n r2) {
        Intrinsics.checkNotNullParameter(r2, "group");
        super(null);
        this.a = r2;
    }

    @NotNull
    public final com.yy.hiyo.channel.module.recommend.base.bean.n a() {
        return this.a;
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof r) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.a, ((r) r4).a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @NotNull
    public String toString() {
        return "OnGroupMoreClick(id=" + this.a.c() + ')';
    }
}
