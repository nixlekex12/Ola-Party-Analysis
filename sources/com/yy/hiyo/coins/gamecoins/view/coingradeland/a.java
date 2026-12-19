package com.yy.hiyo.coins.gamecoins.view.coingradeland;

import android.content.Context;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.e;
import com.yy.hiyo.coins.gamecoins.bean.c;
import com.yy.hiyo.coins.gamecoins.view.GameCoinGradeBaseView;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends GameCoinGradeBaseView {
    public a(@Nullable Context r1) {
        super(r1);
    }

    @Override // com.yy.hiyo.coins.gamecoins.view.c
    @NotNull
    public c getViewConfig() {
        return new c(R.layout.layout_game_coin_grade_view_land, 0);
    }

    @Override // com.yy.hiyo.coins.gamecoins.view.GameCoinGradeBaseView, com.yy.hiyo.coins.gamecoins.view.c, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.hiyo.coins.gamecoins.view.c
    public boolean wc() {
        return true;
    }
}
