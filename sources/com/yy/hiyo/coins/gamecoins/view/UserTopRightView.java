package com.yy.hiyo.coins.gamecoins.view;

import android.content.Context;
import android.util.AttributeSet;
import com.live.party.R;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class UserTopRightView extends BaseUserView implements com.yy.hiyo.coins.gamecoins.interfaces.i {
    public UserTopRightView(@Nullable Context r1, @Nullable AttributeSet r2) {
        super(r1, r2);
    }

    @Override // com.yy.hiyo.coins.gamecoins.interfaces.i
    public void D5(int r1, @Nullable com.yy.hiyo.coins.gamecoins.bean.a r2) {
        super.mc(r1);
    }

    @Override // com.yy.hiyo.coins.gamecoins.view.BaseUserView
    @NotNull
    public com.yy.hiyo.coins.gamecoins.bean.c getViewConfig() {
        return new com.yy.hiyo.coins.gamecoins.bean.c(R.layout.layout_coin_user_top_right, 1);
    }

    @Override // com.yy.hiyo.coins.gamecoins.view.BaseUserView, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
