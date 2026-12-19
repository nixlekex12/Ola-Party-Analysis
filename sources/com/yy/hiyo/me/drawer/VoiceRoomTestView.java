package com.yy.hiyo.me.drawer;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.utils.x0;

/* JADX INFO: loaded from: classes8.dex */
public class VoiceRoomTestView extends YYConstraintLayout {
    public VoiceRoomTestView(Context r1, AttributeSet r2) {
        super(r1, r2);
        r3(r1);
    }

    public VoiceRoomTestView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        r3(r1);
    }

    private void r3(Context r3) {
        LayoutInflater.from(r3).inflate(R.layout.layout_drawer_item, this, true);
        int r4 = x0.d(R.dimen.drawer_setting_padding);
        setPadding(0, r4, 0, r4);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
