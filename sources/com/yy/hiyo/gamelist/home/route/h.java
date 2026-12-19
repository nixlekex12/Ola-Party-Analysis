package com.yy.hiyo.gamelist.home.route;

import com.yy.framework.core.v;
import com.yy.hiyo.gamelist.home.adapter.item.pwf.PwfItemData;

/* JADX INFO: loaded from: classes8.dex */
public class h extends a {
    public h() {
    }

    @Override // com.yy.hiyo.gamelist.home.route.a
    public boolean a(com.yy.hiyo.gamelist.base.bean.d r1) {
        return r1 instanceof PwfItemData;
    }

    @Override // com.yy.hiyo.gamelist.home.route.a
    public void d(com.yy.hiyo.gamelist.base.bean.d r2) {
        v.r().i(com.yy.hiyo.im.m.k);
    }
}
