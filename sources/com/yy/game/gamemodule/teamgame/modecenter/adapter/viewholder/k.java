package com.yy.game.gamemodule.teamgame.modecenter.adapter.viewholder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.live.party.R;
import com.yy.base.utils.FontUtils;

/* JADX INFO: loaded from: classes5.dex */
public class k extends b<com.yy.game.gamemodule.teamgame.modecenter.model.k> {
    private TextView c;

    private k(View r2) {
        super(r2);
        TextView r3 = (TextView) r2.findViewById(R.id.tv_title);
        this.c = r3;
        FontUtils.d(r3, FontUtils.b(FontUtils.FontType.WenYueXinQingNianTi));
    }

    public static k w(ViewGroup r3) {
        View r4 = LayoutInflater.from(r3.getContext()).inflate(R.layout.view_card_list_title, r3, false);
        if ((r4.getLayoutParams() instanceof FlexboxLayoutManager.LayoutParams) == false) goto L6;
        ((FlexboxLayoutManager.LayoutParams) r4.getLayoutParams()).setFlexBasisPercent(1.0f);
    L6:
        return new k(r4);
    }

    @Override // com.yy.game.gamemodule.teamgame.modecenter.adapter.viewholder.a
    public /* bridge */ /* synthetic */ void t(Object r1) {
        v((com.yy.game.gamemodule.teamgame.modecenter.model.k) r1);
    }

    public void v(com.yy.game.gamemodule.teamgame.modecenter.model.k r2) {
        this.c.setText(r2.b());
    }
}
