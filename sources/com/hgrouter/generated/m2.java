package com.hgrouter.generated;

import com.hgrouter.HgRouter;
import com.yy.report.controller.BannedService;

/* JADX INFO: loaded from: classes3.dex */
public class m2 implements com.hgrouter.service.e {

    private static class a {
        static final m2 a = null;

        static {
            a = new m2();
        }
    }

    public m2() {
    }

    public static void a() {
        HgRouter.h().u(a.a);
    }

    @Override // com.hgrouter.service.e
    public <T> T create(Class<T> r2) {
        if (com.yy.hiyo.report.base.d.class.equals(r2) == false) goto L6;
        return (T) new com.yy.report.e();
    L6:
        if (com.yy.hiyo.report.base.a.class.equals(r2) == true) goto L11;
        return null;
    L11:
        return (T) new BannedService();
    }
}
