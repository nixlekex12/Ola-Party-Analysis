package com.yy.game.gamemodule.pkgame.gameresult.ui.rec;

import com.yy.hiyo.game.base.bean.GameInfo;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class a {
    private final long a;

    @NotNull
    private final GameInfo b;
    private boolean c;
    private int d;
    private int e;

    @NotNull
    private String f;

    @NotNull
    private String g;

    public a(long r2, @NotNull GameInfo r4) {
        Intrinsics.checkNotNullParameter(r4, "gameInfo");
        this.a = r2;
        this.b = r4;
        this.f = "";
        this.g = "";
    }

    @NotNull
    public final String a() {
        return this.f;
    }

    @NotNull
    public final GameInfo b() {
        return this.b;
    }

    @NotNull
    public final String c() {
        return this.g;
    }

    public final long d() {
        return this.a;
    }

    public final int e() {
        return this.d;
    }

    public final int f() {
        return this.e;
    }

    public final boolean g() {
        return this.c;
    }

    public final void h(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.f = r2;
    }

    public final void i(boolean r1) {
        this.c = r1;
    }

    public final void j(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.g = r2;
    }

    public final void k(int r1) {
        this.d = r1;
    }

    public final void l(int r1) {
        this.e = r1;
    }
}
