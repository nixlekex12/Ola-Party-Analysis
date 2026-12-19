package com.yy.hiyo.coins.gamecoins.view;

import android.content.Context;
import android.util.AttributeSet;
import com.live.party.R;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class CoinGradeDoubleResultViewVertical extends AbsCoinGradeMultipleResultView {
    public CoinGradeDoubleResultViewVertical(@Nullable Context r1, @Nullable AttributeSet r2) {
        super(r1, r2);
    }

    @Override // com.yy.hiyo.coins.gamecoins.view.AbsCoinGradeMultipleResultView
    public int getLayoutId() {
        return R.layout.layout_coin_grade_double_result_vertical;
    }

    @Override // com.yy.hiyo.coins.gamecoins.view.AbsCoinGradeMultipleResultView, com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
