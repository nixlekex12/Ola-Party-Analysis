package com.yy.game.gamemodule.teamgame.teammatch.ui.component;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.FontUtils;
import com.yy.game.gamemodule.teamgame.teammatch.ui.base.d;

/* JADX INFO: loaded from: classes5.dex */
public class SimpleUserView extends YYLinearLayout implements d {
    private TextView a;
    private TextView b;

    public SimpleUserView(Context r1, AttributeSet r2) {
        super(r1, r2);
        r(r1);
    }

    public SimpleUserView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        r(r1);
    }

    private void r(Context r4) {
        LayoutInflater.from(r4).inflate(R.layout.view_teamgame_record_simple, this, true);
        this.a = (TextView) findViewById(R.id.tv_win_count);
        this.b = (TextView) findViewById(R.id.tv_play_count);
        TextView r5 = this.a;
        FontUtils.FontType r0 = FontUtils.FontType.DINMittelschriftAlternate;
        r5.setTypeface(FontUtils.b(r0));
        this.a.getPaint().setFakeBoldText(true);
        this.b.setTypeface(FontUtils.b(r0));
        this.b.getPaint().setFakeBoldText(true);
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.base.d
    public void R(String r1, int r2) {
    }

    public View getView() {
        return this;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.base.d
    public void setPlayCount(int r4) {
        this.b.setText("" + r4);
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, android.view.View
    public void setVisibility(int r2) {
        if (r2 != getVisibility()) goto L5;
        return;
    L5:
        super.setVisibility(r2);
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.base.d
    public void setWinCount(int r4) {
        this.a.setText("" + r4);
    }
}
