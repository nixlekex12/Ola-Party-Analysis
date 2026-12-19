package com.yy.hiyo.gamelist.home.adapter.item.room;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.w0;
import com.yy.base.utils.x1;
import com.yy.hiyo.x2c.X2CUtils;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes8.dex */
public class v extends YYConstraintLayout implements t.a {
    private RoundImageView d;
    private YYTextView f;
    private YYTextView g;
    private YYTextView h;
    private RecycleImageView i;

    public v(Context r1) {
        super(r1);
        r3(r1);
    }

    private void r3(Context r3) {
        View r4 = X2CUtils.mergeInflate(r3, R.layout.layout_home_room_item_party, this);
        this.g = (YYTextView) r4.findViewById(R.id.tvType);
        this.f = (YYTextView) r4.findViewById(R.id.tvName);
        this.h = (YYTextView) r4.findViewById(R.id.tvTopRightExtra);
        this.i = (RecycleImageView) r4.findViewById(R.id.ivAvatar);
        this.d = (RoundImageView) r4.findViewById(R.id.imBg);
        int r5 = w0.d(40.0f);
        int r0 = (com.yy.hiyo.gamelist.home.ui.k.d() - r5) / 2;
        setLayoutParams(new ViewGroup.LayoutParams(r0, (r0 * 3) / 4));
        FontUtils.d(this.g, FontUtils.b(FontUtils.FontType.HagoNumber));
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.room.t.a
    public void B2(RoomPartyItemData r5) {
        if (r5 == null) goto L5;
        this.f.setText(r5.cName);
        this.g.setText(r5.tName);
        this.h.setText(String.format("%d", new Object[]{Integer.valueOf(r5.cCount)}));
        com.yy.base.imageloader.g.R(this.i, r5.url + x1.s(40), com.yy.appbase.ui.utils.b.b(0));
        com.yy.base.imageloader.g.R(this.d, r5.bgUrl + x1.u(), R.drawable.home_bg_chat);
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
