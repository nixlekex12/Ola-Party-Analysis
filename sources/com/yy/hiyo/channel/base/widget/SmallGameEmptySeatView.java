package com.yy.hiyo.channel.base.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class SmallGameEmptySeatView extends YYFrameLayout {
    public SmallGameEmptySeatView(@Nullable Context r1, @Nullable AttributeSet r2) {
        super(r1, r2);
        View.inflate(getContext(), R.layout.small_game_empty_seat_view, this);
    }

    public SmallGameEmptySeatView(@Nullable Context r1, @Nullable AttributeSet r2, int r3) {
        super(r1, r2, r3);
        View.inflate(getContext(), R.layout.small_game_empty_seat_view, this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
