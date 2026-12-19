package com.yy.game.gamemodule.pkgame.tools.ui;

import com.yy.game.gamemodule.pkgame.tools.Location;
import java.util.ArrayDeque;
import java.util.Queue;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
final class a {

    @NotNull
    private final Location a;

    @NotNull
    private final Queue<k> b;

    @Nullable
    private k c;

    public a(@NotNull Location r2, @NotNull Queue<k> r3, @Nullable k r4) {
        Intrinsics.checkNotNullParameter(r2, "location");
        Intrinsics.checkNotNullParameter(r3, "queue");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    public /* synthetic */ a(Location r1, Queue r2, k r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = new ArrayDeque();
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = null;
    L8:
        this(r1, r2, r3);
    }

    public final boolean a() {
        if (this.c == null) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean b(@NotNull k r2) {
        Intrinsics.checkNotNullParameter(r2, "item");
        return this.b.offer(r2);
    }

    @Nullable
    public final k c() {
        return this.b.poll();
    }

    public final void d(@Nullable k r1) {
        this.c = r1;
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
        int r0 = ((this.a.hashCode() * 31) + this.b.hashCode()) * 31;
        k r1 = this.c;
        if (r1 != null) goto L5;
        int r2 = 0;
    L7:
        return r0 + r2;
    L5:
        r2 = r1.hashCode();
        goto L7
    }

    @NotNull
    public String toString() {
        return "AnimQueue(location=" + this.a + ", queue=" + this.b + ", playingItem=" + this.c + ')';
    }
}
