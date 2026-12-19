package com.yy.hiyo.channel.plugins.general.innerpresenter;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.p1;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.game.base.bean.GameInfo;

/* JADX INFO: loaded from: classes7.dex */
public final class GameOpenChannelPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> {
    public GameOpenChannelPresenter() {
    }

    public final boolean jf() {
        GameInfo r0 = ((com.yy.hiyo.game.service.f) ServiceManagerProxy.c().U(com.yy.hiyo.game.service.f.class)).qw();
        EnterParam r1 = getChannel().v();
        if (r1 == null) goto L5;
        int r3 = r1.entry;
    L7:
        if (EnterParam.isGameOpenEntry(r3) == true) goto L26;
        if (r0 == null) goto L28;
        if (r1 != null) goto L11;
    L13:
        boolean r2 = false;
    L14:
        if (r2 == false) goto L29;
        String r4 = null;
        if (r1 == null) goto L18;
        com.yy.hiyo.channel.base.bean.create.a r5 = r1.mFromCreateParams;
    L19:
        if (r5 == null) goto L30;
        if (r1 == null) goto L25;
        com.yy.hiyo.channel.base.bean.create.a r6 = r1.mFromCreateParams;
        if (r6 == null) goto L25;
        r4 = r6.v;
    L25:
        if (p1.m(r4, "hago.indiegame") == true) goto L26;
        return false;
    L30:
        return false;
    L18:
        r5 = null;
        goto L19
    L29:
        return false;
    L11:
        if (r1.entry != 23) goto L13;
        r2 = true;
        goto L14
    L28:
        return false;
    L26:
        return true;
    L5:
        r3 = 0;
        goto L7
    }
}
