package com.yy.hiyo.share;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.bb;
import com.yy.appbase.unifyconfig.config.ed;
import com.yy.base.utils.e0;
import com.yy.base.utils.r;
import com.yy.hiyo.share.base.ShareChannelIdDef;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class d {
    private com.yy.hiyo.share.channelconfig.d a;

    public d() {
    }

    private com.yy.hiyo.share.channelconfig.d a() {
        if (this.a != null) goto L10;
        com.yy.hiyo.share.channelconfig.d r0 = c();
        if (r0 != null) goto L8;
        r0 = d();
    L8:
        this.a = r0;
    L10:
        return this.a;
    }

    private com.yy.hiyo.share.channelconfig.d c() {
        bb r0 = (bb) UnifyConfig.INSTANCE.getConfigData(BssCode.SHARE_CHANNEL_CONFIG);
        if (r0 != null) goto L5;
        return null;
    L5:
        return new com.yy.hiyo.share.channelconfig.b(r0.a());
    }

    private com.yy.hiyo.share.channelconfig.d d() {
        if (e0.j() == false) goto L7;
        return new com.yy.hiyo.share.channelconfig.e();
    L7:
        if (e0.k() == false) goto L11;
        return new com.yy.hiyo.share.channelconfig.f();
    L11:
        return new com.yy.hiyo.share.channelconfig.c();
    }

    public List<com.yy.hiyo.share.base.a> b(com.yy.hiyo.share.base.f r5) {
        if (r5 != null) goto L5;
        com.yy.base.logger.m.l("ShareChannelManager", "getChannelsByPage, sharePage = null", new Object[0]);
    L7:
        return a().r0(r5);
    L5:
        com.yy.base.logger.m.l("ShareChannelManager", "getChannelsByPage, name = " + r5.cE(), new Object[0]);
        goto L7
    }

    public List<com.yy.hiyo.share.base.a> e() {
        ed r0 = (ed) UnifyConfig.INSTANCE.getConfigData(BssCode.VIETNAM_INVITE_FRIEND);
        if (r0 != null) goto L5;
        return null;
    L5:
        if (r.f(r0.b()) == true) goto L18;
        ArrayList r1 = new ArrayList(r0.b().size());
        int r2 = r0.b().size();
        int r3 = 0;
    L7:
        if (r3 >= r2) goto L12;
        int r4 = ShareChannelIdDef.a(r0.b().get(r3));
        if (r4 == (-1)) goto L11;
        r1.add(c.f(r4));
    L11:
        r3 = r3 + 1;
        goto L7
    L12:
        return r1;
    L18:
        return null;
    }
}
