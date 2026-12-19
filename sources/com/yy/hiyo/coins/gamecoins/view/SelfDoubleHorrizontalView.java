package com.yy.hiyo.coins.gamecoins.view;

import android.content.Context;
import android.util.AttributeSet;
import com.live.party.R;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class SelfDoubleHorrizontalView extends SelfDoubleView {
    public SelfDoubleHorrizontalView(@Nullable Context r1, @Nullable AttributeSet r2) {
        super(r1, r2);
    }

    @Override // com.yy.hiyo.coins.gamecoins.view.SelfDoubleView
    public int getLayoutId() {
        return R.layout.layout_self_coin_double_horrizontal;
    }

    @Override // com.yy.hiyo.coins.gamecoins.view.SelfDoubleView, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
