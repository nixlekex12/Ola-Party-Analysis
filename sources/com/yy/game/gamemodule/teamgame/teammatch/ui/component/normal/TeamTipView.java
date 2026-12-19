package com.yy.game.gamemodule.teamgame.teammatch.ui.component.normal;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.e;

/* JADX INFO: loaded from: classes5.dex */
public class TeamTipView extends YYRelativeLayout {
    public TeamTipView(Context r1, AttributeSet r2) {
        super(r1, r2);
        createView(r1);
    }

    public TeamTipView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        createView(r1);
    }

    private void createView(Context r3) {
        LayoutInflater.from(r3).inflate(R.layout.view_team_tip, this, true);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }
}
