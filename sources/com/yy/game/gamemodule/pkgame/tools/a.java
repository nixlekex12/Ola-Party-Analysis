package com.yy.game.gamemodule.pkgame.tools;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class a {
    private final long a;
    private final long b;

    @NotNull
    private final g c;
    private final long d;

    public a(long r2, long r4, @NotNull g r6, long r7) {
        Intrinsics.checkNotNullParameter(r6, "item");
        this.a = r2;
        this.b = r4;
        this.c = r6;
        this.d = r7;
    }

    public /* synthetic */ a(long r11, long r13, g r15, long r16, int r18, DefaultConstructorMarker r19) {
        if ((r18 & 8) == 0) goto L5;
        long r8 = System.currentTimeMillis();
    L6:
        this(r11, r13, r15, r8);
        return;
    L5:
        r8 = r16;
        goto L6
    }

    @NotNull
    public final g a() {
        return this.c;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof a) == true) goto L8;
        return false;
    L8:
        a r9 = (a) r8;
        if (this.a == r9.a) goto L12;
        return false;
    L12:
        if (this.b == r9.b) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r9.c) == true) goto L18;
        return false;
    L18:
        if (this.d == r9.d) goto L20;
        return false;
    L20:
        return true;
    }

    public int hashCode() {
        return (((((androidx.privacysandbox.ads.adservices.adselection.b.a(this.a) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.b)) * 31) + this.c.hashCode()) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.d);
    }

    @NotNull
    public String toString() {
        return "AnimEvent(fromUid=" + this.a + ", toUid=" + this.b + ", item=" + this.c + ", ts=" + this.d + ')';
    }
}
