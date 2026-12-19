package com.yy.game.gamemodule.pkgame.tools.ui;

import com.yy.game.gamemodule.pkgame.tools.Location;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
final class k {
    private final boolean a;

    @NotNull
    private final com.yy.game.gamemodule.pkgame.tools.g b;

    @NotNull
    private final Location c;

    @NotNull
    private final Function1<Function0<Unit>, Unit> d;

    /* JADX WARN: Multi-variable type inference failed */
    public k(boolean r2, @NotNull com.yy.game.gamemodule.pkgame.tools.g r3, @NotNull Location r4, @NotNull Function1<? super Function0<Unit>, Unit> r5) {
        Intrinsics.checkNotNullParameter(r3, "item");
        Intrinsics.checkNotNullParameter(r4, "location");
        Intrinsics.checkNotNullParameter(r5, "onDequeue");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
    }

    @NotNull
    public final Function1<Function0<Unit>, Unit> a() {
        return this.d;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof k) == true) goto L8;
        return false;
    L8:
        k r6 = (k) r5;
        if (this.a == r6.a) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r6.c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.d, r6.d) == true) goto L20;
        return false;
    L20:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    public int hashCode() {
        boolean r0 = this.a;
        ?? r1 = r0;
        if (r0 == false) goto L6;
        r1 = 1;
    L6:
        return (((((r1 * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode();
    }

    @NotNull
    public String toString() {
        return "QueueItem(isSend=" + this.a + ", item=" + this.b + ", location=" + this.c + ", onDequeue=" + this.d + ')';
    }
}
