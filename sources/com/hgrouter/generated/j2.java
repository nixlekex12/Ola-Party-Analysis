package com.hgrouter.generated;

import com.hgrouter.HgRouter;
import com.yy.hiyo.tools.revenue.actweb.ActWebService;
import com.yy.hiyo.tools.revenue.actweb.actrecharge.ActRevenueService;
import com.yy.hiyo.tools.revenue.adremove.AdRemoveService;
import com.yy.hiyo.tools.revenue.cp.GiftPanelActService;

/* JADX INFO: loaded from: classes3.dex */
public class j2 implements com.hgrouter.service.e {

    private static class a {
        static final j2 a = null;

        static {
            a = new j2();
        }
    }

    public j2() {
    }

    public static void a() {
        HgRouter.h().u(a.a);
    }

    @Override // com.hgrouter.service.e
    public <T> T create(Class<T> r2) {
        if (com.yy.hiyo.wallet.base.g.class.equals(r2) == false) goto L6;
        return (T) new AdRemoveService();
    L6:
        if (com.yy.hiyo.wallet.base.b.class.equals(r2) == false) goto L9;
        return (T) new ActRevenueService();
    L9:
        if (com.yy.hiyo.channel.cbase.tools.actweb.a.class.equals(r2) == false) goto L12;
        return (T) new ActWebService();
    L12:
        if (com.yy.hiyo.channel.cbase.tools.g.class.equals(r2) == false) goto L15;
        return (T) new com.yy.hiyo.tools.revenue.i();
    L15:
        if (com.yy.hiyo.channel.gift.b.class.equals(r2) == true) goto L23;
        return null;
    L23:
        return (T) new GiftPanelActService();
    }
}
