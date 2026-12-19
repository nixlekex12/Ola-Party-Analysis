package com.yy.hiyo.channel.module.recommend.v2.common;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class m0 extends a {

    @NotNull
    private final com.yy.appbase.recommend.bean.e a;

    @Nullable
    private com.yy.appbase.recommend.bean.p b;

    public m0(@NotNull com.yy.appbase.recommend.bean.e r2) {
        Intrinsics.checkNotNullParameter(r2, "channelGuidance");
        super(null);
        this.a = r2;
    }

    @NotNull
    public final com.yy.appbase.recommend.bean.e a() {
        return this.a;
    }

    @Nullable
    public final com.yy.appbase.recommend.bean.p b() {
        return this.b;
    }

    public final void c(@Nullable com.yy.appbase.recommend.bean.p r1) {
        this.b = r1;
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof m0) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.a, ((m0) r4).a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @NotNull
    public String toString() {
        return "OnTabChannelGuideClick(tabType=" + this.a.a() + ')';
    }
}
