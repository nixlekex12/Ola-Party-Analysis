package com.yy.hiyo.channel.creator.page.partypage.item;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.base.imageloader.g;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.weight.image.RoundConerImageView;

/* JADX INFO: loaded from: classes7.dex */
public class c extends RecyclerView.a0 {
    private RoundConerImageView b;
    private View c;
    private TextView d;
    private GameInfo f;
    private com.yy.hiyo.channel.base.play.game.b g;

    public c(View r3) {
        super(r3);
        this.b = (RoundConerImageView) r3.findViewById(R.id.iv_game_list_header);
        this.c = r3.findViewById(R.id.iv_choosen_cover);
        this.b.l(false);
        this.d = (TextView) r3.findViewById(R.id.game_name);
        r3.setOnClickListener(new b(this));
    }

    private /* synthetic */ void lambda$new$0(View r2) {
        com.yy.hiyo.channel.base.play.game.b r3 = this.g;
        if (r3 == null) goto L6;
        r3.y1(this.f);
        return;
    }

    public static /* synthetic */ void s(c r0, View r1) {
        r0.lambda$new$0(r1);
    }

    public void t(GameInfo r2, boolean r3) {
        this.f = r2;
        if (r2 != null) goto L5;
        return;
    L5:
        this.d.setText(r2.getGname());
        com.yy.hiyo.channel.base.play.game.a r4 = com.yy.hiyo.channel.base.play.game.a.a;
        if (r4.a(this.f) == false) goto L10;
        RoundConerImageView r5 = this.b;
        int r0 = R.drawable.icon_game_default;
    L8:
        g.P(r5, r0);
    L13:
        View r6 = this.c;
        if (r3 == false) goto L16;
        r6.setVisibility(0);
        View r7 = this.c;
        float r8 = 1.05f;
    L17:
        r7.setScaleX(r8);
        this.c.setScaleY(r8);
        this.b.setScaleX(r8);
        this.b.setScaleY(r8);
        return;
    L16:
        r6.setVisibility(8);
        r7 = this.c;
        r8 = 1.0f;
        goto L17
    L10:
        if (r4.b(this.f) == false) goto L12;
        r5 = this.b;
        r0 = R.drawable.game_turntable;
        goto L8
    L12:
        g.Q(this.b, this.f.getIconUrl());
        goto L13
    }
}
