package com.yy.hiyo.im.session.recommend;

import net.ihago.room.api.rrec.ImRecomType;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements d {
    public c() {
    }

    @Override // com.yy.hiyo.im.session.recommend.d
    public boolean a() {
        com.yy.hiyo.im.session.utils.b r0 = com.yy.hiyo.im.session.utils.b.a;
        if (r0.b() == false) goto L5;
    L7:
        return false;
    L5:
        if (r0.c() == false) goto L7;
        return true;
    }

    @Override // com.yy.hiyo.im.session.recommend.d
    public void b() {
        d.a.a(this);
    }

    @Override // com.yy.hiyo.im.session.recommend.d
    public int getType() {
        return ImRecomType.IM_RECOM_TYPE_HOT.getValue();
    }
}
