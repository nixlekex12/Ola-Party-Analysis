package com.yy.hiyo.coins.gamecoins.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class CoinGameHistoryViewVertical extends AbsCoinGameHistoryView {
    private int g;

    @Nullable
    private View h;

    public CoinGameHistoryViewVertical(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, 0);
        s3(r2, r3);
        r3();
    }

    public CoinGameHistoryViewVertical(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        s3(r2, r3);
        r3();
    }

    private final void r3() {
        View r0 = findViewById(R.id.divider_start);
        this.h = r0;
        if (r0 == null) goto L5;
        ViewGroup.LayoutParams r1 = r0.getLayoutParams();
    L6:
        Intrinsics.f(r1, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams r2 = (ConstraintLayout.LayoutParams) r1;
        if (this.g != 0) goto L9;
        float r3 = 19.5f;
    L10:
        ((ViewGroup.MarginLayoutParams) r2).topMargin = com.scwang.smartrefresh.layout.util.b.b(r3);
        View r4 = this.h;
        if (r4 == null) goto L15;
        r4.setLayoutParams(r2);
        return;
    L15:
        return;
    L9:
        r3 = 10.5f;
        goto L10
    L5:
        r1 = null;
        goto L6
    }

    private final void s3(Context r4, AttributeSet r5) {
        TypedArray r6 = r4.obtainStyledAttributes(r5, new int[]{R.attr.position});
        Intrinsics.checkNotNullExpressionValue(r6, "context.obtainStyledAttr…able.CoinGameHistoryView)");
        this.g = r6.getInt(0, 0);
    }

    @Override // com.yy.hiyo.coins.gamecoins.view.AbsCoinGameHistoryView
    public int getLayoutID() {
        return R.layout.layout_coin_game_history_vertical;
    }

    @Override // com.yy.hiyo.coins.gamecoins.view.AbsCoinGameHistoryView, com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
