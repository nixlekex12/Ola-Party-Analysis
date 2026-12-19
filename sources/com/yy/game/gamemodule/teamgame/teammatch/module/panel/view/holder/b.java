package com.yy.game.gamemodule.teamgame.teammatch.module.panel.view.holder;

import android.view.View;
import android.view.ViewGroup;
import biz.PluginInfo;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.e0;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.game.gamemodule.teamgame.teammatch.module.panel.bean.d;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.i;
import com.yy.weight.image.RoundImageView;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class b extends a<com.yy.game.gamemodule.teamgame.teammatch.module.panel.bean.b> {
    private RoundImageView c;
    private YYImageView d;
    private YYTextView f;
    private YYTextView g;
    private View h;

    public b(View r2) {
        super(r2);
        this.c = (RoundImageView) r2.findViewById(R.id.iv_header);
        this.d = (YYImageView) r2.findViewById(R.id.iv_shape);
        this.f = (YYTextView) r2.findViewById(R.id.tv_channel_name);
        this.g = (YYTextView) r2.findViewById(R.id.tv_channel_type);
        this.h = r2.findViewById(R.id.v_line);
    }

    private void v() {
        int r1 = 8;
        if (getData() != null) goto L5;
    L15:
        this.g.setVisibility(r1);
        return;
    L5:
        if (getData().b == null) goto L15;
        if (getData().b.f == null) goto L15;
        PluginInfo r0 = getData().b.f;
        if (r0.type.intValue() == 1) goto L15;
        GameInfo r2 = ((i) ServiceManagerProxy.d().U(i.class)).getGameInfoByGid(r0.pid);
        r1 = 0;
        if (r2 == null) goto L15;
        this.g.setText(p1.p(x0.k(R.string.tips_invite_channel_item_plugin), new Object[]{r2.getGname()}));
        goto L15
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void onPartialUpdate(Object r1, List r2) {
        t((com.yy.game.gamemodule.teamgame.teammatch.module.panel.bean.b) r1, r2);
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.module.panel.view.holder.a
    protected void s(d r2) {
        if (getData() != null) goto L5;
    L7:
        this.b.setBackgroundResource(R.drawable.bg_d3d3d3_24_corner);
        this.b.setText(x0.k(R.string.invite));
        this.b.setTextColor(com.yy.base.utils.i.e("#ffffff"));
        return;
    L5:
        if (getData().a() == false) goto L7;
        super.s(r2);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        u((com.yy.game.gamemodule.teamgame.teammatch.module.panel.bean.b) r1);
    }

    public void t(com.yy.game.gamemodule.teamgame.teammatch.module.panel.bean.b r5, List<Object> r6) {
        super.onPartialUpdate(r5, r6);
        if (r.f(r6) == true) goto L19;
        int r0 = 0;
    L6:
        if (r0 >= r6.size()) goto L26;
        Object r1 = r6.get(r0);
        if ((r1 instanceof String) == false) goto L18;
        String r2 = (String) r1;
        if (p1.k(r2, "invite") == false) goto L13;
        s(r5.a);
        goto L18
    L13:
        if (p1.k(r2, "header") == false) goto L16;
        g.R(this.c, r5.b.a, R.drawable.icon_avatar_default_female);
        goto L18
    L16:
        if (p1.k(r2, "channel_type") == false) goto L18;
        v();
    L18:
        r0 = r0 + 1;
        goto L6
    L26:
        return;
    }

    public void u(com.yy.game.gamemodule.teamgame.teammatch.module.panel.bean.b r4) {
        super.setData(r4);
        if (r4 == null) goto L9;
        s(r4.a);
        g.R(this.c, r4.b.a, R.drawable.icon_avatar_default_female);
        this.f.setText(r4.b.name);
        v();
        ViewGroup.MarginLayoutParams r5 = (ViewGroup.MarginLayoutParams) this.d.getLayoutParams();
        int r0 = w0.d(44.0f);
        if (e0.i() == false) goto L7;
        r0 = -w0.d(3.0f);
    L7:
        r5.leftMargin = r0;
        r5.setMarginStart(r0);
        this.d.setLayoutParams(r5);
        return;
    }
}
