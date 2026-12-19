package com.yy.hiyo.gamelist.home.adapter.item.room;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.cardview.widget.CardView;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x1;
import com.yy.hiyo.x2c.X2CUtils;

/* JADX INFO: loaded from: classes8.dex */
public class w extends CardView implements t.a {
    private SVGAImageView a;
    private RecycleImageView b;
    private RoomPartyItemData c;

    public w(Context r1) {
        super(r1);
        a(r1);
    }

    private void a(Context r3) {
        View r4 = X2CUtils.mergeInflate(r3, R.layout.layout_home_room_item_party_new, this);
        this.a = (SVGAImageView) r4.findViewById(R.id.svgaBg);
        this.b = (RecycleImageView) r4.findViewById(R.id.ivBg);
        int r0 = (com.yy.hiyo.gamelist.home.ui.k.d() - w0.d(40.0f)) / 2;
        setLayoutParams(new ViewGroup.LayoutParams(r0, (r0 * 3) / 4));
        setRadius(w0.d(10.0f));
        setCardElevation(0.0f);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.room.t.a
    public void B2(RoomPartyItemData r4) {
        this.c = r4;
        if (r4 == null) goto L14;
        String r0 = r4.bgUrl;
        if (p1.E(r0) == false) goto L8;
        r0 = r4.url;
    L8:
        if (r0 != null) goto L10;
    L12:
        this.a.setVisibility(8);
        com.yy.base.imageloader.g.R(this.b, r0 + x1.u(), R.drawable.home_bg_chat);
        return;
    L10:
        if (r0.endsWith(".svga") == false) goto L12;
        this.a.setVisibility(0);
        com.yy.base.imageloader.g.P(this.b, R.drawable.home_bg_chat);
        com.yy.framework.core.ui.svga.i.m(this.a, r0, true);
        return;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        RoomPartyItemData r0 = this.c;
        if (r0 == null) goto L6;
        B2(r0);
        return;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }
}
