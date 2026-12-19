package com.yy.hiyo.coins.gamecoins.view;

import android.content.Context;
import com.live.party.R;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class o extends GameCoinGradeBaseView {
    public o(@Nullable Context r1) {
        super(r1);
    }

    @Override // com.yy.hiyo.coins.gamecoins.view.c
    @NotNull
    public com.yy.hiyo.coins.gamecoins.bean.c getViewConfig() {
        return new com.yy.hiyo.coins.gamecoins.bean.c(R.layout.layout_game_coin_grade_vertical, 0);
    }

    @Override // com.yy.hiyo.coins.gamecoins.view.GameCoinGradeBaseView, com.yy.hiyo.coins.gamecoins.view.c, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.coins.gamecoins.view.c
    public boolean wc() {
        return false;
    }
}
