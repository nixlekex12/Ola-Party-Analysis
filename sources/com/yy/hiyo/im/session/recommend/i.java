package com.yy.hiyo.im.session.recommend;

import net.ihago.room.api.rrec.ImRecomType;

/* JADX INFO: loaded from: classes8.dex */
public final class i implements d {
    public i() {
    }

    @Override // com.yy.hiyo.im.session.recommend.d
    public boolean a() {
        return !c();
    }

    @Override // com.yy.hiyo.im.session.recommend.d
    public void b() {
        d.a.a(this);
    }

    public boolean c() {
        return d.a.b(this);
    }

    @Override // com.yy.hiyo.im.session.recommend.d
    public int getType() {
        return ImRecomType.IM_RECOM_TYPE_SOCIAL.getValue();
    }
}
