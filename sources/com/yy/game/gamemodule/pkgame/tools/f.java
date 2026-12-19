package com.yy.game.gamemodule.pkgame.tools;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.ymicro.srv.gamemall.GamePropType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class f {

    @NotNull
    private final String a;

    @NotNull
    private final List<g> b;

    @NotNull
    private final GamePropType c;
    private final long d;
    private final int e;

    public f(@NotNull String r2, @NotNull List<g> r3, @NotNull GamePropType r4, long r5, int r7) {
        Intrinsics.checkNotNullParameter(r2, "id");
        Intrinsics.checkNotNullParameter(r3, "tools");
        Intrinsics.checkNotNullParameter(r4, "type");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r7;
    }

    public final int a() {
        return this.e;
    }

    public final long b() {
        return this.d;
    }

    @NotNull
    public final List<g> c() {
        return this.b;
    }

    @NotNull
    public final GamePropType d() {
        return this.c;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof f) == true) goto L8;
        return false;
    L8:
        f r9 = (f) r8;
        if (Intrinsics.c(this.a, r9.a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r9.b) == true) goto L15;
        return false;
    L15:
        if (this.c == r9.c) goto L18;
        return false;
    L18:
        if (this.d == r9.d) goto L21;
        return false;
    L21:
        if (this.e == r9.e) goto L23;
        return false;
    L23:
        return true;
    }

    public int hashCode() {
        return (((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.d)) * 31) + this.e;
    }

    @NotNull
    public String toString() {
        return "ToolGroup(id=" + this.a + ", tools=" + this.b + ", type=" + this.c + ", price=" + this.d + ", currencyId=" + this.e + ')';
    }
}
