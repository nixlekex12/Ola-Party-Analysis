package com.yy.hiyo.game.framework.msg.gamemsgproxy.gamedataservice;

import com.yy.framework.core.m;
import com.yy.hiyo.game.framework.msg.gamemsgproxy.b;
import com.yy.hiyo.game.framework.net.proxy.GameProxyModel;
import java.util.HashMap;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public class a extends com.yy.hiyo.game.framework.msg.gamemsgproxy.proxy.a {
    public a(m r1, b r2) {
        super(r1, r2);
    }

    public void uO(String r3, long r4, int r6) {
        HashMap r0 = new HashMap();
        r0.put("context", r3);
        r0.put("seqId", Long.valueOf(r4));
        r0.put("state", Integer.valueOf(r6));
        tO().c("appChannelStateChanged", r0, 0);
    }

    public void vO(String r3, byte[] r4, byte[] r5) {
        HashMap r0 = new HashMap();
        r0.put("context", r3);
        r0.put("header", r4);
        r0.put("body", r5);
        tO().c("appReceiveData", r0, 0);
    }

    public void wO(String r2, byte[] r3, byte[] r4, String r5) {
        GameProxyModel.instance.proxySend(r2, r3, r4, r5);
    }

    public void xO() {
        GameProxyModel.instance.registerGameProxyNotify();
    }

    public void yO(com.yy.hiyo.game.framework.net.moitor.a r2) {
        GameProxyModel.instance.setNetMetricsMonitor(r2);
    }
}
