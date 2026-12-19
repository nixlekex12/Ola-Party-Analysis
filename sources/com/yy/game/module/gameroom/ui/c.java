package com.yy.game.module.gameroom.ui;

import android.app.Activity;
import android.view.View;
import android.widget.RelativeLayout;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.game.base.bean.GameInfo;

/* JADX INFO: loaded from: classes5.dex */
public class c extends a {
    private View e;

    public c(Activity r1, RelativeLayout r2) {
        super(r1, r2);
    }

    @Override // com.yy.game.module.gameroom.ui.a
    public void l(GameInfo r1) {
        super.l(r1);
        m(r1);
    }

    public void m(GameInfo r3) {
        this.e = new YYView(f());
        RelativeLayout.LayoutParams r4 = new RelativeLayout.LayoutParams(-1, -1);
        e().addView(this.e, r4);
    }
}
