package com.yy.hiyo.gamelist.home.route;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.gamelist.home.adapter.item.discovery.DiscoveryItemData;

/* JADX INFO: loaded from: classes8.dex */
public class f extends a {
    public f() {
    }

    @Override // com.yy.hiyo.gamelist.home.route.a
    public boolean a(com.yy.hiyo.gamelist.base.bean.d r1) {
        return r1 instanceof DiscoveryItemData;
    }

    @Override // com.yy.hiyo.gamelist.home.route.a
    public void d(com.yy.hiyo.gamelist.base.bean.d r2) {
        com.yy.hiyo.newhome.v5.d r3 = (com.yy.hiyo.newhome.v5.d) ServiceManagerProxy.getService(com.yy.hiyo.newhome.v5.d.class);
        if (r3 == null) goto L6;
        r3.mJ(null);
        return;
    }
}
