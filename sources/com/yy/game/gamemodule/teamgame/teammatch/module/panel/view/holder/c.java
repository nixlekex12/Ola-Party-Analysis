package com.yy.game.gamemodule.teamgame.teammatch.module.panel.view.holder;

import android.view.View;
import com.live.party.R;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.i;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.game.gamemodule.teamgame.teammatch.module.panel.bean.d;
import com.yy.weight.image.RoundImageView;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class c extends a<com.yy.game.gamemodule.teamgame.teammatch.module.panel.bean.c> {
    private RoundImageView c;
    private YYTextView d;
    private View f;

    public c(View r2) {
        super(r2);
        this.c = (RoundImageView) r2.findViewById(R.id.iv_header);
        this.d = (YYTextView) r2.findViewById(R.id.tv_name);
        this.f = r2.findViewById(R.id.iv_status);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void onPartialUpdate(Object r1, List r2) {
        t((com.yy.game.gamemodule.teamgame.teammatch.module.panel.bean.c) r1, r2);
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.module.panel.view.holder.a
    protected void s(d r3) {
        if (getData().b.m() == false) goto L5;
        super.s(r3);
        return;
    L5:
        String r0 = "#ffffff";
        if (r3.b() == false) goto L8;
        this.b.setBackgroundColor(i.e("#ffffff"));
        this.b.setText(x0.k(R.string.btn_invite_friend_notified));
        YYTextView r4 = this.b;
        r0 = "#999999";
    L9:
        r4.setTextColor(i.e(r0));
        return;
    L8:
        this.b.setBackgroundResource(R.drawable.shape_invite_friend_status_notifyable);
        this.b.setText(x0.k(R.string.btn_invite_friend_notifyable));
        r4 = this.b;
        goto L9
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        u((com.yy.game.gamemodule.teamgame.teammatch.module.panel.bean.c) r1);
    }

    public void t(com.yy.game.gamemodule.teamgame.teammatch.module.panel.bean.c r4, List<Object> r5) {
        super.onPartialUpdate(r4, r5);
        if (r.f(r5) == true) goto L13;
        int r0 = 0;
    L6:
        if (r0 >= r5.size()) goto L18;
        Object r1 = r5.get(r0);
        if ((r1 instanceof String) == false) goto L12;
        if (p1.k((String) r1, "invite") == false) goto L12;
        s(r4.a);
    L12:
        r0 = r0 + 1;
        goto L6
    L18:
        return;
    }

    public void u(com.yy.game.gamemodule.teamgame.teammatch.module.panel.bean.c r4) {
        super.setData(r4);
        if (r4 == null) goto L15;
        g.R(this.c, r4.b.b(), R.drawable.icon_avatar_default_female);
        this.d.setText(r4.b.c());
        s(r4.a);
        int r0 = 0;
        if (r4.b.k() == false) goto L8;
        r0 = R.drawable.shape_in_game_no_border;
    L13:
        this.f.setBackgroundResource(r0);
        return;
    L8:
        if (r4.b.l() == false) goto L11;
        r0 = R.drawable.shape_in_team_no_border;
        goto L13
    L11:
        if (r4.b.m() == false) goto L13;
        r0 = R.drawable.shape_online_no_border;
        goto L13
    }
}
