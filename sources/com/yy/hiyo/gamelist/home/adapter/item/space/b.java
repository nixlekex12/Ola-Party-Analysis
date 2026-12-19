package com.yy.hiyo.gamelist.home.adapter.item.space;

import android.view.View;
import android.view.ViewGroup;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;

/* JADX INFO: loaded from: classes8.dex */
class b extends com.yy.hiyo.gamelist.home.adapter.item.b<SpaceItemData> {
    b(View r1) {
        super(r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void A(AItemData r1) {
        I((SpaceItemData) r1);
    }

    public void I(SpaceItemData r3) {
        super.A(r3);
        ViewGroup.LayoutParams r0 = this.itemView.getLayoutParams();
        r0.width = r3.width;
        r0.height = r3.height;
        this.itemView.setLayoutParams(r0);
    }
}
