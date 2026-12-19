package com.yy.game.gamemodule.activity.mpl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class l {

    @NotNull
    private final String a;

    @NotNull
    private final String b;

    @NotNull
    private final com.yy.hiyo.game.service.bean.j c;

    public l(@NotNull String r2, @NotNull String r3, @NotNull com.yy.hiyo.game.service.bean.j r4) {
        Intrinsics.checkNotNullParameter(r2, "gameId");
        Intrinsics.checkNotNullParameter(r3, "roomId");
        Intrinsics.checkNotNullParameter(r4, "gamePlayContext");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    @NotNull
    public final String a() {
        return this.a;
    }

    @NotNull
    public final com.yy.hiyo.game.service.bean.j b() {
        return this.c;
    }

    @NotNull
    public final String c() {
        return this.b;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof l) == true) goto L8;
        return false;
    L8:
        l r6 = (l) r5;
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
        return "OnMplRankGameResultShowEvent(gameId=" + this.a + ", roomId=" + this.b + ", gamePlayContext=" + this.c + ')';
    }
}
