package com.yy.hiyo.wallet.base.gold;

import android.content.Context;
import android.view.ViewGroup;
import com.yy.hiyo.game.base.CocoViewBean;
import com.yy.hiyo.game.base.GameGoldChangeBean;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public interface a {
    @NotNull
    ViewGroup a();

    @Nullable
    CocoViewBean b();

    void c(@NotNull GameGoldChangeBean r1);

    boolean d();

    @NotNull
    Context getContext();

    @NotNull
    String getGameId();

    @NotNull
    String getRoomId();
}
