package com.hgrouter.generated;

import com.hgrouter.HgRouter;
import com.yy.hiyo.cactivity.ConfigService;

/* JADX INFO: loaded from: classes3.dex */
public class t2 implements com.hgrouter.service.e {

    private static class a {
        static final t2 a = null;

        static {
            a = new t2();
        }
    }

    public t2() {
    }

    public static void a() {
        HgRouter.h().u(a.a);
    }

    @Override // com.hgrouter.service.e
    public <T> T create(Class<T> r2) {
        if (com.yy.hiyo.cactivity.base.service.d.class.equals(r2) == false) goto L6;
        return (T) new com.yy.hiyo.cactivity.f();
    L6:
        if (com.yy.hiyo.cactivity.base.service.e.class.equals(r2) == true) goto L11;
        return null;
    L11:
        return (T) new ConfigService();
    }
}
