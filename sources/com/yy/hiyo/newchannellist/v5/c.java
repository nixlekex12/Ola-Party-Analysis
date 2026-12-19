package com.yy.hiyo.newchannellist.v5;

import biz.PluginType;
import com.yy.hiyo.channel.module.recommend.base.bean.y0;
import com.yy.hiyo.newchannellist.l;
import com.yy.hiyo.newchannellist.m;
import com.yy.hiyo.newchannellist.n;

/* JADX INFO: loaded from: classes8.dex */
public final class c {
    public static final /* synthetic */ com.yy.appbase.recommend.bean.c a(l r0) {
        return b(r0);
    }

    private static final com.yy.appbase.recommend.bean.c b(l r3) {
        if ((r3 instanceof m) == false) goto L6;
        y0 r0 = new y0(((m) r3).G());
        r0.setTabCatId(r3.f());
        r0.setToken(r3.z());
        r0.setVideo(true);
        r0.setPluginType(PluginType.PT_RADIO.getValue());
        m r1 = (m) r3;
        r0.n(r1.H());
        r0.setMiddlewareInfo(r1.J());
        r0.setRadioRtc(r1.M());
        r0.setOwnerUid(r1.K());
        r0.setOwnerNick(r3.s());
        r0.setOwnerAvatar(r3.t());
        return r0;
    L6:
        if ((r3 instanceof n) == false) goto L8;
        com.yy.appbase.recommend.bean.l r2 = new com.yy.appbase.recommend.bean.l(((n) r3).H());
        r2.setTabCatId(r3.f());
        r2.setToken(r3.z());
        r2.setPluginType(PluginType.PT_MULTIVIDEO.getValue());
        return r2;
    L8:
        return null;
    }
}
