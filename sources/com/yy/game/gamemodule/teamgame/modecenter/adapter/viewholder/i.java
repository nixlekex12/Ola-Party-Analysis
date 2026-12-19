package com.yy.game.gamemodule.teamgame.modecenter.adapter.viewholder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes5.dex */
public class i extends e<com.yy.game.gamemodule.teamgame.modecenter.model.j> {
    private RoundImageView c;

    protected i(View r2) {
        super(r2);
        this.c = (RoundImageView) r2.findViewById(R.id.iv_icon);
    }

    public static i w(ViewGroup r3) {
        return new i(LayoutInflater.from(r3.getContext()).inflate(R.layout.view_invite_icon_platform, r3, false));
    }

    @Override // com.yy.game.gamemodule.teamgame.modecenter.adapter.viewholder.a
    protected /* bridge */ /* synthetic */ void t(Object r1) {
        v((com.yy.game.gamemodule.teamgame.modecenter.model.j) r1);
    }

    protected void v(com.yy.game.gamemodule.teamgame.modecenter.model.j r2) {
        this.c.setImageResource(r2.b());
    }
}
