package com.yy.game.gamemodule.teamgame.modecenter.adapter.viewholder;

import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes5.dex */
public class c extends e<com.yy.game.gamemodule.teamgame.modecenter.model.b> {
    private RoundImageView c;
    private YYView d;

    protected c(View r2) {
        super(r2);
        this.c = (RoundImageView) r2.findViewById(R.id.iv_avatar);
        this.d = (YYView) r2.findViewById(R.id.view_status);
    }

    public static c w(ViewGroup r3) {
        return new c(LayoutInflater.from(r3.getContext()).inflate(R.layout.view_invite_icon_friend, r3, false));
    }

    @Override // com.yy.game.gamemodule.teamgame.modecenter.adapter.viewholder.a
    protected /* bridge */ /* synthetic */ void t(Object r1) {
        v((com.yy.game.gamemodule.teamgame.modecenter.model.b) r1);
    }

    protected void v(com.yy.game.gamemodule.teamgame.modecenter.model.b r5) {
        if (r5.b() != null) goto L5;
        return;
    L5:
        if (r5.b().mFriends == null) goto L20;
        com.yy.appbase.kvo.a r6 = r5.b().mFriends;
        com.yy.base.imageloader.g.S(this.c, r6.b() + x1.s(75), 0, com.yy.appbase.ui.utils.b.a(r6.f()));
        Drawable r0 = null;
        if (r6.k() == false) goto L12;
        int r7 = R.drawable.shape_in_game_invite_card;
    L10:
        r0 = x0.e(r7);
    L17:
        this.d.setBackgroundDrawable(r0);
        return;
    L12:
        if (r6.l() == false) goto L15;
        r7 = R.drawable.shape_in_team_invite_card;
        goto L10
    L15:
        if (r6.m() == false) goto L17;
        r7 = R.drawable.shape_online_invite_card;
        goto L10
    }
}
