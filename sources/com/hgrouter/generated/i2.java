package com.hgrouter.generated;

import com.hgrouter.HgRouter;
import com.yy.hiyo.bbs.service.BbsService;
import com.yy.hiyo.bbs.service.BbsVisitService;
import com.yy.hiyo.bbs.service.TopicService;
import com.yy.hiyo.bbs.service.discoverpeople.DiscoverNearbyShareService;
import com.yy.hiyo.bbs.service.discoverpeople.DiscoverPeopleService;

/* JADX INFO: loaded from: classes3.dex */
public class i2 implements com.hgrouter.service.e {

    private static class a {
        static final i2 a = null;

        static {
            a = new i2();
        }
    }

    public i2() {
    }

    public static void a() {
        HgRouter.h().u(a.a);
    }

    @Override // com.hgrouter.service.e
    public <T> T create(Class<T> r2) {
        if (com.yy.hiyo.bbs.base.service.i.class.equals(r2) == false) goto L6;
        return (T) new com.yy.hiyo.bbs.bussiness.tag.square.y0();
    L6:
        if (com.yy.hiyo.bbs.base.service.d.class.equals(r2) == false) goto L9;
        return (T) new BbsVisitService();
    L9:
        if (com.yy.hiyo.bbs.base.service.h.class.equals(r2) == false) goto L12;
        return (T) new com.yy.hiyo.bbs.service.g0();
    L12:
        if (com.yy.hiyo.bbs.base.service.j.class.equals(r2) == false) goto L15;
        return (T) new TopicService();
    L15:
        if (com.yy.hiyo.bbs.base.service.f.class.equals(r2) == false) goto L18;
        return (T) new DiscoverPeopleService();
    L18:
        if (com.yy.hiyo.bbs.base.service.e.class.equals(r2) == false) goto L21;
        return (T) new DiscoverNearbyShareService();
    L21:
        if (com.yy.hiyo.bbs.base.service.b.class.equals(r2) == true) goto L31;
        return null;
    L31:
        return (T) new BbsService();
    }
}
