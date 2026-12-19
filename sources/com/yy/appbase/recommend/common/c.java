package com.yy.appbase.recommend.common;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class c extends com.yy.appbase.common.event.a {

    @NotNull
    private final com.yy.appbase.recommend.bean.c a;

    public c(@NotNull com.yy.appbase.recommend.bean.c r2) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        this.a = r2;
    }

    @NotNull
    public final com.yy.appbase.recommend.bean.c a() {
        return this.a;
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof c) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.a, ((c) r4).a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @NotNull
    public String toString() {
        return "OnChannelClick(channelId=" + this.a.getId() + ')';
    }
}
