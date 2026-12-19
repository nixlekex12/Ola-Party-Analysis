package com.yy.hiyo.gamelist.home.adapter.item.room;

import android.view.View;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.item.room.j;

/* JADX INFO: loaded from: classes8.dex */
public class s<T extends View & j> extends com.yy.hiyo.gamelist.home.adapter.item.b<RoomItemData> {
    private T f;

    public s(T r1) {
        super(r1);
        this.f = r1;
        com.yy.weight.press.d.c(r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void A(AItemData r1) {
        I((RoomItemData) r1);
    }

    public void I(RoomItemData r3) {
        super.A(r3);
        this.f.N2(getAdapterPosition(), r3);
    }
}
