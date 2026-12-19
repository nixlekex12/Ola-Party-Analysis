package com.yy.hiyo.gamelist.home.route;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.i0;
import com.yy.hiyo.gamelist.home.adapter.item.friend.FriendItemData;

/* JADX INFO: loaded from: classes8.dex */
public class b extends a {
    public b() {
    }

    @Override // com.yy.hiyo.gamelist.home.route.a
    public boolean a(com.yy.hiyo.gamelist.base.bean.d r2) {
        if (r2.getItemType() != 20001) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.yy.hiyo.gamelist.home.route.a
    public void d(com.yy.hiyo.gamelist.base.bean.d r4) {
        ((i0) ServiceManagerProxy.c().U(i0.class)).nO("hago://im/chat/single?otherUid=" + ((FriendItemData) r4).uid);
    }
}
