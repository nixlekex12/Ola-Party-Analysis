package com.hgrouter.generated;

import com.hgrouter.HgRouter;
import com.yy.hiyo.driftbottle.DriftBottleService;

/* JADX INFO: loaded from: classes3.dex */
public class h3 implements com.hgrouter.service.e {

    private static class a {
        static final h3 a = null;

        static {
            a = new h3();
        }
    }

    public h3() {
    }

    public static void a() {
        HgRouter.h().u(a.a);
    }

    @Override // com.hgrouter.service.e
    public <T> T create(Class<T> r2) {
        if (com.yy.hiyo.driftbottlebase.a.class.equals(r2) == true) goto L7;
        return null;
    L7:
        return (T) new DriftBottleService();
    }
}
