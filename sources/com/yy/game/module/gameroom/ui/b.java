package com.yy.game.module.gameroom.ui;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.live.party.R;
import com.yy.base.utils.x0;
import com.yy.hiyo.game.base.bean.GameInfo;

/* JADX INFO: loaded from: classes5.dex */
public class b extends a {
    private View e;

    public b(Activity r1, RelativeLayout r2) {
        super(r1, r2);
    }

    @Override // com.yy.game.module.gameroom.ui.a
    public void l(GameInfo r1) {
        super.l(r1);
        m(r1);
    }

    public void m(GameInfo r3) {
        g r4 = this.d;
        if (r4 != null) goto L5;
        return;
    L5:
        if (r4.Ja() != null) goto L8;
        return;
    L8:
        if (this.e != null) goto L10;
        View r5 = this.d.Ja().uO();
        this.e = r5;
        r5.setId(R.id.top_bar);
    L10:
        View r6 = this.e;
        if (r6 != null) goto L13;
    L15:
        RelativeLayout.LayoutParams r7 = new RelativeLayout.LayoutParams(-2, -2);
        r7.addRule(10);
        r7.setMargins(0, x0.d(R.dimen.game_icon_size), 0, 0);
        e().addView(this.e, r7);
        return;
    L13:
        if ((r6.getParent() instanceof ViewGroup) == false) goto L15;
        ((ViewGroup) this.e.getParent()).removeView(this.e);
        goto L15
    }
}
