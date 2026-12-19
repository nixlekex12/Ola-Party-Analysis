package com.yy.game.gamemodule.teamgame.modecenter.adapter.viewholder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.live.party.R;
import com.yy.base.utils.FontUtils;

/* JADX INFO: loaded from: classes5.dex */
public class h extends e<com.yy.game.gamemodule.teamgame.modecenter.model.i> {
    private TextView c;

    protected h(View r3) {
        super(r3);
        TextView r0 = (TextView) r3.findViewById(R.id.tv_count);
        this.c = r0;
        FontUtils.d(r0, FontUtils.a(r3.getContext(), FontUtils.FontType.DINMittelschriftAlternate));
    }

    public static h w(ViewGroup r3) {
        return new h(LayoutInflater.from(r3.getContext()).inflate(R.layout.view_invite_icon_online_count, r3, false));
    }

    @Override // com.yy.game.gamemodule.teamgame.modecenter.adapter.viewholder.a
    protected /* bridge */ /* synthetic */ void t(Object r1) {
        v((com.yy.game.gamemodule.teamgame.modecenter.model.i) r1);
    }

    protected void v(com.yy.game.gamemodule.teamgame.modecenter.model.i r4) {
        this.c.setText("" + r4.b());
    }
}
