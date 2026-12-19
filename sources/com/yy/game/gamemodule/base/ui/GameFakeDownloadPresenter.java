package com.yy.game.gamemodule.base.ui;

import androidx.lifecycle.t;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.game.base.bean.GameInfo;
import kotlin.LazyThreadSafetyMode;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class GameFakeDownloadPresenter {

    @NotNull
    private final GameInfo a;

    @NotNull
    private final String b;

    @NotNull
    private final t<Integer> c;
    private long d;
    private boolean e;

    @NotNull
    private final j f;

    public GameFakeDownloadPresenter(@NotNull GameInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "gameInfo");
        this.a = r2;
        this.b = "GameFakeDownloadPresenter";
        this.c = new t();
        this.f = k.a(LazyThreadSafetyMode.NONE, new GameFakeDownloadPresenter$mCountTask$2(this));
    }

    public static final /* synthetic */ Runnable a(GameFakeDownloadPresenter r0) {
        return r0.f();
    }

    public static final /* synthetic */ long b(GameFakeDownloadPresenter r2) {
        return r2.d;
    }

    public static final /* synthetic */ int c(GameFakeDownloadPresenter r0) {
        return r0.g();
    }

    public static final /* synthetic */ void d(GameFakeDownloadPresenter r0, long r1) {
        r0.d = r1;
    }

    private final Runnable f() {
        return (Runnable) this.f.getValue();
    }

    private final int g() {
        return (int) (((Math.atan(this.d / 3.5d) / 3.141592653589793d) * ((double) 2)) * ((double) 100));
    }

    @NotNull
    public final t<Integer> e() {
        return this.c;
    }

    public final void h() {
        if (this.e == false) goto L5;
        return;
    L5:
        this.e = true;
        this.d = 1;
        f().run();
    }

    public final void i(boolean r2) {
        if (this.e == true) goto L5;
        return;
    L5:
        this.e = false;
        u.Y(f());
        if (r2 == false) goto L8;
        t<Integer> r3 = this.c;
        int r0 = 100;
    L9:
        r3.n(Integer.valueOf(r0));
        return;
    L8:
        r3 = this.c;
        r0 = -1;
        goto L9
    }
}
