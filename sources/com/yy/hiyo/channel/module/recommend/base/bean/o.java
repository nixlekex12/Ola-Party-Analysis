package com.yy.hiyo.channel.module.recommend.base.bean;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class o {

    @NotNull
    private final q0<com.yy.appbase.recommend.bean.c> a;

    @NotNull
    private final List<String> b;

    public o(@NotNull q0<com.yy.appbase.recommend.bean.c> r2, @NotNull List<String> r3) {
        Intrinsics.checkNotNullParameter(r2, "channelPageData");
        Intrinsics.checkNotNullParameter(r3, "countryData");
        this.a = r2;
        this.b = r3;
    }

    @NotNull
    public final q0<com.yy.appbase.recommend.bean.c> a() {
        return this.a;
    }

    @NotNull
    public final List<String> b() {
        return this.b;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof o) == true) goto L8;
        return false;
    L8:
        o r6 = (o) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    @NotNull
    public String toString() {
        return "GroupChannelsData(channelPageData=" + this.a + ", countryData=" + this.b + ')';
    }
}
