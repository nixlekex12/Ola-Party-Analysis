package com.yy.hiyo.gamelist.home.adapter.item.topchart;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public class e implements a {
    private final int a;
    private final int b;

    @NotNull
    private final TopChartGameItemData c;

    @NotNull
    private final ShowDate d;

    @NotNull
    private final String e;
    private final long f;
    private final int g;
    private boolean h;

    public e(int r2, int r3, @NotNull TopChartGameItemData r4, @NotNull ShowDate r5, @NotNull String r6, long r7, int r9, boolean r10) {
        Intrinsics.checkNotNullParameter(r4, "gameItem");
        Intrinsics.checkNotNullParameter(r5, "showDate");
        Intrinsics.checkNotNullParameter(r6, "updateDayStr");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
        this.f = r7;
        this.g = r9;
        this.h = r10;
    }

    public final int a() {
        return this.a;
    }

    @NotNull
    public final TopChartGameItemData b() {
        return this.c;
    }

    public final long c() {
        return this.f;
    }

    public final int d() {
        return this.g;
    }

    public final int e() {
        return this.b;
    }
}
