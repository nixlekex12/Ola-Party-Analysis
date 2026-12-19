package com.yy.hiyo.gamelist.home.adapter.module.partygame;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class CreateRoomView extends YYFrameLayout {
    public CreateRoomView(@Nullable Context r1, @Nullable AttributeSet r2) {
        super(r1, r2);
        View.inflate(getContext(), R.layout.item_party_game_empty, this);
    }

    public CreateRoomView(@Nullable Context r1, @Nullable AttributeSet r2, int r3) {
        super(r1, r2, r3);
        View.inflate(getContext(), R.layout.item_party_game_empty, this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
