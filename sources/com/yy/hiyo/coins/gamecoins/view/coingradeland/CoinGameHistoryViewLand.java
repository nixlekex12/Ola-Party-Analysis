package com.yy.hiyo.coins.gamecoins.view.coingradeland;

import android.content.Context;
import android.util.AttributeSet;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.e;
import com.yy.hiyo.coins.gamecoins.view.AbsCoinGameHistoryView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class CoinGameHistoryViewLand extends AbsCoinGameHistoryView {
    public CoinGameHistoryViewLand(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, 0);
    }

    public CoinGameHistoryViewLand(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
    }

    @Override // com.yy.hiyo.coins.gamecoins.view.AbsCoinGameHistoryView
    public int getLayoutID() {
        return R.layout.layout_coin_game_history_land;
    }

    @Override // com.yy.hiyo.coins.gamecoins.view.AbsCoinGameHistoryView, com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }
}
