package com.hgrouter.generated;

import com.hgrouter.HgRouter;

/* JADX INFO: loaded from: classes3.dex */
public class g2 implements com.hgrouter.service.e {

    private static class a {
        static final g2 a = null;

        static {
            a = new g2();
        }
    }

    public g2() {
    }

    public static void a() {
        HgRouter.h().u(a.a);
    }

    @Override // com.hgrouter.service.e
    public <T> T create(Class<T> r2) {
        if (com.yy.appbase.service.w.class.equals(r2) == true) goto L7;
        return null;
    L7:
        return (T) new com.yy.hiyo.moduleloader.o();
    }
}
