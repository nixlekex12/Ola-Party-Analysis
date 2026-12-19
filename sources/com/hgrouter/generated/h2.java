package com.hgrouter.generated;

import com.duowan.hago.virtualscene.list.module.VirtualSceneListDataService;
import com.hgrouter.HgRouter;

/* JADX INFO: loaded from: classes3.dex */
public class h2 implements com.hgrouter.service.e {

    private static class a {
        static final h2 a = null;

        static {
            a = new h2();
        }
    }

    public h2() {
    }

    public static void a() {
        HgRouter.h().u(a.a);
    }

    @Override // com.hgrouter.service.e
    public <T> T create(Class<T> r2) {
        if (com.duowan.hago.virtualscenelist.base.c.class.equals(r2) == true) goto L7;
        return null;
    L7:
        return (T) new VirtualSceneListDataService();
    }
}
