package com.yy.hiyo.coins.gamecoins.view;

import android.content.Context;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.game.base.bean.GameInfo;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class r extends c {
    public r(@Nullable Context r1) {
        super(r1);
    }

    @Override // com.yy.hiyo.coins.gamecoins.view.c, com.yy.hiyo.coins.gamecoins.interfaces.d
    public void G4(int r2, @NotNull GameInfo r3, @NotNull com.yy.hiyo.coins.gamecoins.interfaces.c r4) {
        Intrinsics.checkNotNullParameter(r3, "gameInfo");
        Intrinsics.checkNotNullParameter(r4, "callbacks");
        super.G4(r2, r3, r4);
        YYTextView r5 = getTvName();
        if (r5 == null) goto L6;
        com.yy.weight.extensions.k.H(r5);
        return;
    }

    @Override // com.yy.hiyo.coins.gamecoins.view.c
    @NotNull
    public com.yy.hiyo.coins.gamecoins.bean.c getViewConfig() {
        return new com.yy.hiyo.coins.gamecoins.bean.c(R.layout.layout_game_coin_horrizontal, 0);
    }

    @Override // com.yy.hiyo.coins.gamecoins.view.c, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.coins.gamecoins.view.c
    public boolean wc() {
        return true;
    }
}
