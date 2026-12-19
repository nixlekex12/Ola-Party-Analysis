package com.hgrouter.generated;

import com.hgrouter.HgRouter;
import com.yy.hiyo.mixmodule.degraded.SceneDegradedService;
import com.yy.hiyo.mixmodule.feedback.FeedbackService;

/* JADX INFO: loaded from: classes3.dex */
public class x1 implements com.hgrouter.service.e {

    private static class a {
        static final x1 a = null;

        static {
            a = new x1();
        }
    }

    public x1() {
    }

    public static void a() {
        HgRouter.h().u(a.a);
    }

    @Override // com.hgrouter.service.e
    public <T> T create(Class<T> r2) {
        if (com.yy.appbase.service.y.class.equals(r2) == false) goto L6;
        return (T) new com.yy.hiyo.mixmodule.oss.i();
    L6:
        if (com.yy.appbase.service.z.class.equals(r2) == false) goto L9;
        return (T) new com.yy.hiyo.mixmodule.oss.preuploadmanager.e();
    L9:
        if (com.yy.hiyo.channel.module.recommend.base.o.class.equals(r2) == false) goto L12;
        return (T) new com.yy.hiyo.mixmodule.discover.c();
    L12:
        if (com.yy.appbase.degrade.a.class.equals(r2) == false) goto L15;
        return (T) new SceneDegradedService();
    L15:
        if (com.yy.appbase.service.r.class.equals(r2) == true) goto L23;
        return null;
    L23:
        return (T) new FeedbackService();
    }
}
