package com.duowan.hiyo.dress.base.bean;

import com.yy.hiyo.game.base.bean.GameInfo;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class f {

    @Nullable
    private final g a;
    private boolean b;

    @NotNull
    private String c;
    private int d;

    @Nullable
    private GameInfo e;
    private boolean f;

    public f(@Nullable g r1) {
        this.a = r1;
        this.c = "";
    }

    @Nullable
    public final GameInfo a() {
        return this.e;
    }

    @NotNull
    public final String b() {
        return this.c;
    }

    public final int c() {
        return this.d;
    }

    public final boolean d() {
        return this.b;
    }

    @Nullable
    public final g e() {
        return this.a;
    }

    public final boolean f() {
        return this.f;
    }

    public final void g(@Nullable GameInfo r1) {
        this.e = r1;
    }

    public final void h(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.c = r2;
    }

    public final void i(int r1) {
        this.d = r1;
    }

    public final void j(boolean r1) {
        this.b = r1;
    }

    public final void k(boolean r1) {
        this.f = r1;
    }
}
