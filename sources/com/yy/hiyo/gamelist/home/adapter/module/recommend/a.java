package com.yy.hiyo.gamelist.home.adapter.module.recommend;

import common.Page;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    @NotNull
    private final String a;

    @NotNull
    private final String b;

    @NotNull
    private final Page c;

    public a() {
        this(null, null, null, 7, null);
    }

    public a(@NotNull String r2, @NotNull String r3, @NotNull Page r4) {
        Intrinsics.checkNotNullParameter(r2, "algoToken");
        Intrinsics.checkNotNullParameter(r3, "gameOpenSource");
        Intrinsics.checkNotNullParameter(r4, "page");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    public /* synthetic */ a(String r5, String r6, Page r7, int r8, DefaultConstructorMarker r9) {
        if ((r8 & 1) == 0) goto L6;
        r5 = "";
    L6:
        if ((r8 & 2) == 0) goto L9;
        r6 = "";
    L9:
        if ((r8 & 4) == 0) goto L11;
        r7 = new Page(0L, 0L, 20L, 0L);
    L11:
        this(r5, r6, r7);
    }

    @NotNull
    public final String a() {
        return this.a;
    }

    @NotNull
    public final Page b() {
        return this.c;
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
        if (Intrinsics.c(this.b, r6.b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r6.c) == true) goto L17;
        return false;
    L17:
        return true;
    }

    public int hashCode() {
        return (((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
    }

    @NotNull
    public String toString() {
        return "GameRecommendInfo(algoToken=" + this.a + ", gameOpenSource=" + this.b + ", page=" + this.c + ')';
    }
}
