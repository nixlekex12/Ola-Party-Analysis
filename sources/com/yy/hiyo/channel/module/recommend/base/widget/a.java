package com.yy.hiyo.channel.module.recommend.base.widget;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @Nullable
    private final List<com.yy.appbase.recommend.bean.c> a;

    @NotNull
    private final b b;

    /* JADX WARN: Multi-variable type inference failed */
    public a(@Nullable List<? extends com.yy.appbase.recommend.bean.c> r2, @NotNull b r3) {
        Intrinsics.checkNotNullParameter(r3, "extra");
        this.a = r2;
        this.b = r3;
    }

    @Nullable
    public final List<com.yy.appbase.recommend.bean.c> a() {
        return this.a;
    }

    @NotNull
    public final b b() {
        return this.b;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof a) == true) goto L8;
        return false;
    L8:
        a r6 = (a) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public int hashCode() {
        List<com.yy.appbase.recommend.bean.c> r0 = this.a;
        if (r0 != null) goto L5;
        int r1 = 0;
    L7:
        return (r1 * 31) + this.b.hashCode();
    L5:
        r1 = r0.hashCode();
        goto L7
    }

    @NotNull
    public String toString() {
        return "DiscoveryRecommendChannelData(channels=" + this.a + ", extra=" + this.b + ')';
    }
}
