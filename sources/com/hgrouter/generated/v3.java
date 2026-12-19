package com.hgrouter.generated;

import com.hgrouter.HgRouter;
import com.yy.hiyo.me.drawer.DrawerItemDataService;

/* JADX INFO: loaded from: classes3.dex */
public class v3 implements com.hgrouter.service.e {

    private static class a {
        static final v3 a = null;

        static {
            a = new v3();
        }
    }

    public v3() {
    }

    public static void a() {
        HgRouter.h().u(a.a);
    }

    @Override // com.hgrouter.service.e
    public <T> T create(Class<T> r2) {
        if (com.yy.hiyo.me.base.ola.a.class.equals(r2) == true) goto L7;
        return null;
    L7:
        return (T) new DrawerItemDataService();
    }
}
