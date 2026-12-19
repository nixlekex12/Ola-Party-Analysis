package com.yy.hiyo.channel.plugins.bocai.ui.view.game.panel.page;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import com.live.party.R;

/* JADX INFO: loaded from: classes7.dex */
public class g extends a {
    public g() {
    }

    @Override // com.yy.hiyo.channel.plugins.bocai.ui.view.game.panel.page.a
    protected void e() {
        this.f.setVisibility(8);
        if ((this.e.getBackground() instanceof GradientDrawable) == false) goto L5;
        ((GradientDrawable) this.e.getBackground()).setColor(Color.parseColor("#33FFFFFF"));
    L5:
        this.e.setTextColor(Color.parseColor("#4CFFFFFF"));
        this.g.setText(R.string.short_tips_bocai_game_started);
    }

    @Override // com.yy.hiyo.channel.plugins.bocai.ui.view.game.panel.page.a
    protected void f() {
    }
}
