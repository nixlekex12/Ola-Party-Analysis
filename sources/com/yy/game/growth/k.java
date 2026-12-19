package com.yy.game.growth;

import com.yy.hiyo.game.base.bean.GameDef;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class k {

    @NotNull
    public static final a e = null;
    private long a;

    @NotNull
    private GameDef.GameResult b;
    private int c;
    private int d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        e = new a(null);
    }

    public k() {
        this.b = GameDef.GameResult.GAME_WIN;
    }

    @NotNull
    public final GameDef.GameResult a() {
        return this.b;
    }

    public final int b() {
        return this.c;
    }

    public final int c() {
        return this.d;
    }

    public final long d() {
        return this.a;
    }

    public final void e(@NotNull GameDef.GameResult r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.b = r2;
    }

    public final void f(int r1) {
        this.c = r1;
    }

    public final void g(int r1) {
        this.d = r1;
    }

    public final void h(long r1) {
        this.a = r1;
    }
}
