package com.yy.hiyo.coins.gamecoins.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public abstract class AbsCoinGameHistoryView extends YYConstraintLayout {

    @Nullable
    private YYTextView d;

    @Nullable
    private YYTextView f;

    public AbsCoinGameHistoryView(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, 0);
        r3();
    }

    public AbsCoinGameHistoryView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        r3();
    }

    private final void r3() {
        LayoutInflater.from(getContext()).inflate(getLayoutID(), this);
        setBackgroundResource(R.drawable.shape_coin_game_history);
        this.d = (YYTextView) findViewById(R.id.tv_total_games_number);
        this.f = (YYTextView) findViewById(R.id.tv_win_number);
        YYTextView r0 = this.d;
        if (r0 == null) goto L5;
        com.yy.weight.extensions.k.H(r0);
    L5:
        YYTextView r1 = this.f;
        if (r1 == null) goto L9;
        com.yy.weight.extensions.k.H(r1);
        return;
    }

    public abstract int getLayoutID();

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setTotal(int r2) {
        YYTextView r0 = this.d;
        if (r0 == null) goto L7;
        r0.setText(String.valueOf(r2));
        return;
    }

    public final void setWin(int r2) {
        YYTextView r0 = this.f;
        if (r0 == null) goto L7;
        r0.setText(String.valueOf(r2));
        return;
    }
}
