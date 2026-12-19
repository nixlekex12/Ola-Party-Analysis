package com.hgrouter.generated;

import com.hgrouter.HgRouter;
import com.yy.hiyo.wallet.ad.appopen.AppOpenAdService;
import com.yy.hiyo.wallet.ai.AiCimService;
import com.yy.hiyo.wallet.gold.GameGoldService;
import com.yy.hiyo.wallet.moneyreport.MoneyReportService;
import com.yy.hiyo.wallet.prop.common.pannel.expiration.ChangeFaceService;
import com.yy.hiyo.wallet.revenuead.AdRevenueService;

/* JADX INFO: loaded from: classes3.dex */
public class x2 implements com.hgrouter.service.e {

    private static class a {
        static final x2 a = null;

        static {
            a = new x2();
        }
    }

    public x2() {
    }

    public static void a() {
        HgRouter.h().u(a.a);
    }

    @Override // com.hgrouter.service.e
    public <T> T create(Class<T> r2) {
        if (com.yy.hiyo.wallet.activity.f.class.equals(r2) == false) goto L6;
        return (T) new com.yy.hiyo.wallet.activity.a();
    L6:
        if (com.yy.hiyo.wallet.base.q.class.equals(r2) == false) goto L9;
        return (T) new com.yy.hiyo.wallet.redpacket.room.a();
    L9:
        if (com.yy.hiyo.wallet.base.j.class.equals(r2) == false) goto L12;
        return (T) new com.yy.hiyo.wallet.coupon.consume.b();
    L12:
        if (com.yy.hiyo.wallet.base.k.class.equals(r2) == false) goto L15;
        return (T) new com.yy.hiyo.wallet.prop.service.b();
    L15:
        if (com.yy.hiyo.wallet.base.m.class.equals(r2) == false) goto L18;
        return (T) new com.yy.hiyo.wallet.pay.f();
    L18:
        if (com.yy.hiyo.wallet.base.i.class.equals(r2) == false) goto L21;
        return (T) new AppOpenAdService();
    L21:
        if (com.yy.hiyo.wallet.base.revenue.ad.c.class.equals(r2) == false) goto L24;
        return (T) new AdRevenueService();
    L24:
        if (com.yy.hiyo.wallet.base.revenue.moneyreport.a.class.equals(r2) == false) goto L27;
        return (T) new MoneyReportService();
    L27:
        if (com.yy.hiyo.wallet.base.gold.c.class.equals(r2) == false) goto L30;
        return (T) new GameGoldService();
    L30:
        if (com.yy.hiyo.wallet.base.ai.a.class.equals(r2) == false) goto L33;
        return (T) new AiCimService();
    L33:
        if (com.yy.hiyo.wallet.base.t.class.equals(r2) == false) goto L36;
        return (T) new com.yy.hiyo.wallet.vid.d();
    L36:
        if (com.yy.hiyo.wallet.base.expiration.a.class.equals(r2) == true) goto L51;
        return null;
    L51:
        return (T) new ChangeFaceService();
    }
}
