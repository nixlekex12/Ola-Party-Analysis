package com.yy.game.gamerecom.bean;

import com.yy.hiyo.game.base.bean.GameInfo;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class c extends a {

    @Nullable
    private final String a;

    @Nullable
    private final String b;

    @NotNull
    private final GameInfo c;
    private int d;
    private long e;

    public c(@Nullable String r2, @Nullable String r3, @NotNull GameInfo r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "gameInfo");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = -1;
    }

    public /* synthetic */ c(String r1, String r2, GameInfo r3, int r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 8) == 0) goto L5;
        r4 = 0;
    L5:
        this(r1, r2, r3, r4);
    }

    @NotNull
    public final GameInfo a() {
        return this.c;
    }

    @Nullable
    public final String b() {
        return this.a;
    }

    public final int c() {
        return this.d;
    }

    public final long d() {
        return this.e;
    }

    @Nullable
    public final String e() {
        return this.b;
    }

    public final void f(int r1) {
        this.d = r1;
    }

    public final void g(long r1) {
        this.e = r1;
    }
}
