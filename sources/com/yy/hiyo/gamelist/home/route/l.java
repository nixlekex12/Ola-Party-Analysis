package com.yy.hiyo.gamelist.home.route;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.base.t;
import com.yy.hiyo.gamelist.home.adapter.item.room.RoomItemData;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;

/* JADX INFO: loaded from: classes8.dex */
public class l extends a {
    public l() {
    }

    @Override // com.yy.hiyo.gamelist.home.route.a
    public boolean a(com.yy.hiyo.gamelist.base.bean.d r3) {
        if (r3.getItemType() != 20002) goto L5;
    L8:
        return true;
    L5:
        if ((r3 instanceof RoomItemData) == true) goto L8;
        return false;
    }

    @Override // com.yy.hiyo.gamelist.home.route.a
    public void d(com.yy.hiyo.gamelist.base.bean.d r6) {
        if ((r6 instanceof RoomItemData) == false) goto L13;
        RoomItemData r7 = (RoomItemData) r6;
        EnterParam.b r0 = EnterParam.of(r7.roomId).Z(r7.getRoomEntry());
        FirstEntType r2 = FirstEntType.GAME_TAB;
        AModuleData r3 = r7.moduleData;
        if (r3 == null) goto L7;
        long r4 = r3.tabId;
    L8:
        EnterParam r1 = r0.a0(new EntryInfo(r2, String.valueOf(r4), "-1")).e0(r7.isBackToList()).V();
        int r8 = (int) r7.pluginType;
        r1.setExtra("pluginType", Integer.valueOf(r8));
        if (r8 != 14) goto L11;
        r1.setExtra("is_live", Boolean.TRUE);
    L11:
        ((t) ServiceManagerProxy.getService(t.class)).zd(r1);
        return;
    L7:
        r4 = -1;
        goto L8
    }
}
