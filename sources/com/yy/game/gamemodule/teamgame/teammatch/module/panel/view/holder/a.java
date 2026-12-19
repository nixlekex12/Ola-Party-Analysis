package com.yy.game.gamemodule.teamgame.teammatch.module.panel.view.holder;

import android.view.View;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.i;
import com.yy.base.utils.x0;
import com.yy.game.gamemodule.teamgame.teammatch.module.panel.bean.d;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a<T> extends BaseItemBinder.ViewHolder<T> {
    public YYTextView b;

    public a(View r2) {
        super(r2);
        this.b = (YYTextView) r2.findViewById(R.id.tv_invite);
    }

    protected void s(d r3) {
        String r0 = "#ffffff";
        if (r3.b() == false) goto L5;
        this.b.setBackgroundColor(i.e("#ffffff"));
        this.b.setText(x0.k(R.string.invited));
        YYTextView r4 = this.b;
        r0 = "#999999";
    L6:
        r4.setTextColor(i.e(r0));
        return;
    L5:
        this.b.setBackgroundResource(R.drawable.shape_ffc102_24);
        this.b.setText(x0.k(R.string.invite));
        r4 = this.b;
        goto L6
    }
}
