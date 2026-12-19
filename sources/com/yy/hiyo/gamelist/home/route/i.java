package com.yy.hiyo.gamelist.home.route;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.d0;
import com.yy.hiyo.gamelist.home.adapter.item.socialmedia.SocialMediaItemData;

/* JADX INFO: loaded from: classes8.dex */
public class i extends a {
    public i() {
    }

    @Override // com.yy.hiyo.gamelist.home.route.a
    public boolean a(com.yy.hiyo.gamelist.base.bean.d r2) {
        if (r2.getItemType() != 20017) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.yy.hiyo.gamelist.home.route.a
    public void d(com.yy.hiyo.gamelist.base.bean.d r3) {
        if ((r3 instanceof SocialMediaItemData) == false) goto L6;
        ((d0) ServiceManagerProxy.d().U(d0.class)).q9(((SocialMediaItemData) r3).getInfo());
        return;
    }
}
