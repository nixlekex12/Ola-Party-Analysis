package com.hgrouter.generated;

import com.hago.android.discover.DiscoverService;
import com.hgrouter.HgRouter;

/* JADX INFO: loaded from: classes3.dex */
public class p1 implements com.hgrouter.service.e {

    private static class a {
        static final p1 a = null;

        static {
            a = new p1();
        }
    }

    public p1() {
    }

    public static void a() {
        HgRouter.h().u(a.a);
    }

    @Override // com.hgrouter.service.e
    public <T> T create(Class<T> r2) {
        if (com.hago.android.discover.q.class.equals(r2) == true) goto L7;
        return null;
    L7:
        return (T) new DiscoverService();
    }
}
