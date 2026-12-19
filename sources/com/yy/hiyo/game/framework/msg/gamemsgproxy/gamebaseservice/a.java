package com.yy.hiyo.game.framework.msg.gamemsgproxy.gamebaseservice;

import com.yy.base.utils.p1;
import com.yy.framework.core.m;
import com.yy.hiyo.game.framework.msg.gamemsgproxy.b;
import com.yy.hiyo.game.framework.msg.gamemsgproxy.i;
import java.util.HashMap;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public class a extends com.yy.hiyo.game.framework.msg.gamemsgproxy.proxy.a {
    public a(m r1, b r2) {
        super(r1, r2);
    }

    public void uO(String r4) {
        HashMap r0 = new HashMap();
        r0.put("context", r4);
        r0.put("seqId", Long.valueOf(com.yy.hiyo.game.framework.msg.gamemsgproxy.a.wO().Fc()));
        tO().c("appGameExit", r0, i.a);
    }

    public void vO(String r4, String r5) {
        HashMap r0 = new HashMap();
        if (p1.k(r5, "hg.pkExit.notify") == true) goto L5;
        r0.put("context", r4);
        r0.put("seqId", Long.valueOf(com.yy.hiyo.game.framework.msg.gamemsgproxy.a.wO().Fc()));
    L5:
        tO().c(r5, r0, i.a);
    }

    public void wO(String r4) {
        HashMap r0 = new HashMap();
        r0.put("context", r4);
        r0.put("seqId", Long.valueOf(com.yy.hiyo.game.framework.msg.gamemsgproxy.a.wO().Fc()));
        tO().c("appGameReady", r0, i.a);
    }

    public void xO(String r3, int r4, int r5) {
        com.yy.yylite.commonbase.hiido.i.S(r3, r4, String.valueOf(r5));
    }
}
