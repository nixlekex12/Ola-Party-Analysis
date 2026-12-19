package com.yy.hiyo.channel.plugins.teamup.profile.vh;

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
    private a g;

    public c(View r3) {
        super(r3);
        this.b = (RoundConerImageView) r3.findViewById(R.id.iv_game_list_header);
        this.c = r3.findViewById(R.id.iv_choosen_cover);
        this.b.l(false);
        this.d = (TextView) r3.findViewById(R.id.game_name);
        r3.setOnClickListener(new b(this));
    }

    private /* synthetic */ void lambda$new$0(View r2) {
        a r3 = this.g;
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
        g.Q(this.b, this.f.getIconUrl());
        View r4 = this.c;
        if (r3 == false) goto L8;
        int r5 = 0;
    L9:
        r4.setVisibility(r5);
        return;
    L8:
        r5 = 8;
        goto L9
    }
}
