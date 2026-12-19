package com.hgrouter.generated;

import com.duowan.hiyo.dress.innner.business.coupons.DressCouponService;
import com.duowan.hiyo.dress.innner.business.coupons.data.DressCouponDataService;
import com.duowan.hiyo.dress.innner.business.diy.service.DiyDataService;
import com.duowan.hiyo.dress.innner.business.diy.service.DiyService;
import com.duowan.hiyo.dress.innner.business.page.service.DressPageService;
import com.duowan.hiyo.dress.innner.business.paint.service.MakeupService;
import com.duowan.hiyo.dress.innner.service.DressDataService;
import com.duowan.hiyo.virtualmall.resource.VirtualMallResourceService;
import com.hgrouter.HgRouter;

/* JADX INFO: loaded from: classes3.dex */
public class o2 implements com.hgrouter.service.e {

    private static class a {
        static final o2 a = null;

        static {
            a = new o2();
        }
    }

    public o2() {
    }

    public static void a() {
        HgRouter.h().u(a.a);
    }

    @Override // com.hgrouter.service.e
    public <T> T create(Class<T> r2) {
        if (com.duowan.hiyo.dress.innner.service.o.class.equals(r2) == false) goto L6;
        return (T) new DressDataService();
    L6:
        if (com.duowan.hiyo.dress.innner.business.coupons.data.d.class.equals(r2) == false) goto L9;
        return (T) new DressCouponDataService();
    L9:
        if (com.duowan.hiyo.dress.innner.business.coupons.b.class.equals(r2) == false) goto L12;
        return (T) new DressCouponService();
    L12:
        if (com.duowan.hiyo.dress.base.diy.d.class.equals(r2) == false) goto L15;
        return (T) new DiyService();
    L15:
        if (com.duowan.hiyo.dress.base.diy.b.class.equals(r2) == false) goto L18;
        return (T) new DiyDataService();
    L18:
        if (com.duowan.hiyo.dress.innner.service.p.class.equals(r2) == false) goto L21;
        return (T) new MakeupService();
    L21:
        if (com.duowan.hiyo.dress.innner.business.page.moremenu.d.class.equals(r2) == false) goto L24;
        return (T) new com.duowan.hiyo.dress.innner.business.page.moremenu.c();
    L24:
        if (com.duowan.hiyo.dress.innner.business.page.service.c.class.equals(r2) == false) goto L27;
        return (T) new DressPageService();
    L27:
        if (com.duowan.hiyo.virtualmall.resource.b.class.equals(r2) == true) goto L39;
        return null;
    L39:
        return (T) new VirtualMallResourceService();
    }
}
