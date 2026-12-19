package com.yy.game.gamemodule.teamgame.modecenter.adapter.viewholder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.x1;
import com.yy.hiyo.game.base.gamemode.GameModeInfo;

/* JADX INFO: loaded from: classes5.dex */
public class j extends g<com.yy.game.gamemodule.teamgame.modecenter.model.h> {
    private TextView g;
    private TextView h;
    private RecycleImageView i;
    private RecycleImageView j;

    private j(View r2) {
        super(r2);
        this.g = (TextView) r2.findViewById(R.id.tv_title);
        this.h = (TextView) r2.findViewById(R.id.tv_desc);
        this.i = (RecycleImageView) r2.findViewById(R.id.iv_bg_base);
        this.j = (RecycleImageView) r2.findViewById(R.id.iv_bg_img);
        FontUtils.d(this.g, FontUtils.b(FontUtils.FontType.WenYueXinQingNianTi));
        FontUtils.d(this.h, FontUtils.b(FontUtils.FontType.DINMittelschriftAlternate));
    }

    public static j z(ViewGroup r3) {
        View r4 = LayoutInflater.from(r3.getContext()).inflate(R.layout.view_card_list_short_item, r3, false);
        if ((r4.getLayoutParams() instanceof FlexboxLayoutManager.LayoutParams) == false) goto L6;
        ((FlexboxLayoutManager.LayoutParams) r4.getLayoutParams()).setFlexBasisPercent(0.499f);
    L6:
        return new j(r4);
    }

    @Override // com.yy.game.gamemodule.teamgame.modecenter.adapter.viewholder.a
    public /* bridge */ /* synthetic */ void t(Object r1) {
        y((com.yy.game.gamemodule.teamgame.modecenter.model.h) r1);
    }

    public void y(com.yy.game.gamemodule.teamgame.modecenter.model.h r6) {
        GameModeInfo r0 = r6.b();
        if (r0 != null) goto L5;
        return;
    L5:
        this.g.setText(r0.getName());
        this.h.setText(r0.getDesc());
        this.i.l(false);
        com.yy.base.imageloader.g.Q(this.i, r0.getBackgroundUrl());
        com.yy.base.imageloader.g.Q(this.j, r0.getIconUrl() + x1.v(this.j.getWidth(), this.j.getHeight(), false));
        x(r6.c(), r0.getTagUrl());
        w(r6.d());
    }
}
