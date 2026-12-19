package com.yy.hiyo.channel.component.textgroup.gameplay.gameinvite.indiegame.bean;

import com.yy.base.utils.r;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    @NotNull
    private final String a;

    @NotNull
    private final List<b> b;

    public a(@NotNull String r2, @NotNull List<b> r3) {
        Intrinsics.checkNotNullParameter(r2, "gameId");
        Intrinsics.checkNotNullParameter(r3, "models");
        this.a = r2;
        this.b = r3;
    }

    @NotNull
    public final String a() {
        return this.a;
    }

    @NotNull
    public final List<b> b() {
        return this.b;
    }

    public final boolean c() {
        if (r.f(this.b) == false) goto L5;
    L7:
        return false;
    L5:
        if (this.b.size() < 2) goto L7;
        return true;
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
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    @NotNull
    public String toString() {
        return "IndieGame(gameId=" + this.a + ", models=" + this.b + ')';
    }
}
