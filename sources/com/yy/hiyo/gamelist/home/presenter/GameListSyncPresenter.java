package com.yy.hiyo.gamelist.home.presenter;

import com.yy.framework.core.m;
import com.yy.hiyo.gamelist.home.data.HomeMainModelCenter;
import kotlin.LazyThreadSafetyMode;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class GameListSyncPresenter {

    @NotNull
    private final j a;

    public GameListSyncPresenter(@NotNull final m r3) {
        Intrinsics.checkNotNullParameter(r3, "env");
        this.a = k.a(LazyThreadSafetyMode.NONE, new GameListSyncPresenter$mGameExtController$2(r3));
    }

    private final b a() {
        return (b) this.a.getValue();
    }

    public final void b() {
        a().xO();
    }

    public final void c() {
        a().yO();
        if (a().a == false) goto L6;
        a().a = false;
        HomeMainModelCenter.INSTANCE.requestHomeData();
        return;
    }
}
