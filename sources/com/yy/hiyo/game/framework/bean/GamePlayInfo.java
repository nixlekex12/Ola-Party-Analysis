package com.yy.hiyo.game.framework.bean;

import androidx.lifecycle.t;
import com.yy.base.taskexecutor.u;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class GamePlayInfo {

    @NotNull
    public static final a k = null;

    @NotNull
    private t<Integer> a;

    @NotNull
    private t<Integer> b;
    private long c;
    private long d;
    private long e;
    private long f;
    private long g;
    private long h;
    private long i;
    private long j;

    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention
    public @interface GameInitCode {
    }

    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention
    public @interface GameStage {
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        k = new a(null);
    }

    public GamePlayInfo() {
        this.a = new t();
        this.b = new t();
    }

    public static /* synthetic */ void a(GamePlayInfo r0) {
        s(r0);
    }

    public static /* synthetic */ void b(GamePlayInfo r0) {
        o(r0);
    }

    private static final void o(GamePlayInfo r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.a.q(1);
    }

    private static final void s(GamePlayInfo r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.a.q(2);
    }

    public final long c() {
        return this.j;
    }

    public final long d() {
        return this.f;
    }

    @NotNull
    public final t<Integer> e() {
        return this.a;
    }

    public final long f() {
        return this.e;
    }

    @NotNull
    public final t<Integer> g() {
        return this.b;
    }

    public final long h() {
        return this.g;
    }

    public final long i() {
        return this.h;
    }

    public final long j() {
        return this.i;
    }

    public final void k() {
        com.yy.base.logger.m.l("GamePlayInfo", "onEngineLoadFinish", new Object[0]);
        this.j = System.currentTimeMillis() - this.f;
    }

    public final void l() {
        com.yy.base.logger.m.l("GamePlayInfo", "onEngineStartInit", new Object[0]);
        this.f = System.currentTimeMillis();
    }

    public final void m() {
        com.yy.base.logger.m.l("GamePlayInfo", "onGameStart GAME_RUNNING", new Object[0]);
        this.e = System.currentTimeMillis();
        this.a.q(4);
    }

    public final void n(int r5) {
        com.yy.base.logger.m.l("GamePlayInfo", "onInitFinish GAME_INIT code: " + r5, new Object[0]);
        this.b.n(Integer.valueOf(r5));
        if (this.c == 0) goto L5;
        this.g = System.currentTimeMillis() - this.c;
    L5:
        u.W(new j(this));
    }

    public final void p() {
        this.c = System.currentTimeMillis();
        com.yy.base.logger.m.l("GamePlayInfo", "onInitStart GAME_INITING", new Object[0]);
        this.a.q(0);
    }

    public final void q() {
        com.yy.base.logger.m.l("GamePlayInfo", "onLoadFinish GAME_LOAD", new Object[0]);
        if (this.d == 0) goto L5;
        this.h = System.currentTimeMillis() - this.d;
    L5:
        this.a.q(3);
    }

    public final void r() {
        com.yy.base.logger.m.l("GamePlayInfo", "onLoadStart GAME_LOADING", new Object[0]);
        this.d = System.currentTimeMillis();
        u.W(new i(this));
    }

    public final void t() {
        com.yy.base.logger.m.l("GamePlayInfo", "onPreload GAME_PRELOAD", new Object[0]);
        this.a.q(6);
    }
}
