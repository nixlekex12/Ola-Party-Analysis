package com.yy.hiyo.channel.component.play.game;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.weight.image.RoundConerImageView;
import net.ihago.rec.srv.home.FlagType;

/* JADX INFO: loaded from: classes6.dex */
public class h extends RecyclerView.a0 {
    private RoundConerImageView b;
    private TextView c;
    private GameInfo d;
    private com.yy.hiyo.channel.base.play.game.b f;
    private int g;
    private View h;

    public h(View r2, int r3) {
        super(r2);
        this.g = r3;
        RoundConerImageView r4 = (RoundConerImageView) r2.findViewById(R.id.iv_game_list_header);
        this.b = r4;
        r4.l(false);
        TextView r5 = (TextView) r2.findViewById(R.id.game_name);
        this.c = r5;
        r5.setTextColor(this.g);
        this.h = r2.findViewById(R.id.red_dot);
        r2.setOnClickListener(new g(this));
    }

    private /* synthetic */ void lambda$new$0(View r2) {
        com.yy.hiyo.channel.base.play.game.b r3 = this.f;
        if (r3 == null) goto L6;
        r3.y1(this.d);
        return;
    }

    public static /* synthetic */ void s(h r0, View r1) {
        r0.lambda$new$0(r1);
    }

    public void t(GameInfo r4) {
        this.d = r4;
        if (r4 != null) goto L5;
        return;
    L5:
        this.c.setText(r4.getGname());
        com.yy.hiyo.channel.base.play.game.a r0 = com.yy.hiyo.channel.base.play.game.a.a;
        if (r0.a(this.d) == false) goto L10;
        RoundConerImageView r1 = this.b;
        int r2 = R.drawable.icon_game_default;
    L8:
        com.yy.base.imageloader.g.P(r1, r2);
    L14:
        if (r4.getVoiceRoomFlag() != FlagType.FlagTypeNew.getValue()) goto L16;
        View r5 = this.h;
        int r3 = 0;
    L17:
        r5.setVisibility(r3);
        return;
    L16:
        r5 = this.h;
        r3 = 8;
        goto L17
    L10:
        if (r0.b(this.d) == false) goto L12;
        r1 = this.b;
        r2 = R.drawable.game_turntable;
        goto L8
    L12:
        com.yy.base.imageloader.g.R(this.b, this.d.getIconUrl(), R.drawable.bg_393944_10);
        goto L14
    }

    public void u(com.yy.hiyo.channel.base.play.game.b r1) {
        this.f = r1;
    }
}
