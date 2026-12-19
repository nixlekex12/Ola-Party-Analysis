package com.yy.hiyo.gamelist.home.adapter.item.room;

import android.view.View;
import androidx.annotation.NonNull;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.item.room.t.a;
import com.yy.hiyo.newchannellist.TabType;
import net.ihago.room.api.rrec.ECategory;

/* JADX INFO: loaded from: classes8.dex */
public class t<T extends View & a> extends com.yy.hiyo.gamelist.home.adapter.item.b<RoomPartyItemData> {
    private T f;

    interface a {
        void B2(RoomPartyItemData r1);
    }

    public t(@NonNull T r1) {
        super(r1);
        this.f = r1;
        com.yy.weight.press.d.c(r1);
    }

    private void K(RoomPartyItemData r4) {
        com.yy.hiyo.newhome.v5.d r0 = (com.yy.hiyo.newhome.v5.d) ServiceManagerProxy.getService(com.yy.hiyo.newhome.v5.d.class);
        if (r0 != null) goto L5;
        return;
    L5:
        if (L(r4.chanTagId) != 5) goto L7;
        TabType r5 = TabType.LIVE;
    L8:
        r0.m5(r5, null);
        return;
    L7:
        r5 = TabType.HOT;
        goto L8
    }

    private int L(int r2) {
        if (r2 != ECategory.EMyOwnChannel.getValue()) goto L7;
        return 3;
    L7:
        if (r2 != ECategory.ERecommend.getValue()) goto L11;
        return 1;
    L11:
        if (r2 != ECategory.EGame.getValue()) goto L15;
        return 2;
    L15:
        if (r2 != ECategory.EBBSTopic.getValue()) goto L19;
        return 4;
    L19:
        if (r2 != ECategory.ERadio.getValue()) goto L23;
        return 5;
    L23:
        if (r2 != ECategory.EChat.getValue()) goto L27;
        return 8;
    L27:
        if (r2 != ECategory.EKTV.getValue()) goto L31;
        return 10;
    L31:
        if (r2 != ECategory.EPickMe.getValue()) goto L35;
        return 9;
    L35:
        if (r2 != ECategory.EMultiVideo.getValue()) goto L38;
        return 12;
    L38:
        return 0;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    protected /* bridge */ /* synthetic */ void A(@NonNull AItemData r1) {
        I((RoomPartyItemData) r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    protected /* bridge */ /* synthetic */ void C(@NonNull AItemData r1) {
        J((RoomPartyItemData) r1);
    }

    protected void I(@NonNull RoomPartyItemData r2) {
        super.A(r2);
        this.f.B2(r2);
    }

    protected void J(@NonNull RoomPartyItemData r1) {
        super.C(r1);
        K(r1);
    }
}
