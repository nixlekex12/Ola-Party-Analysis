package com.hgrouter.generated;

import com.hgrouter.HgRouter;
import com.yy.hiyo.linkmic.LinkMicService;

/* JADX INFO: loaded from: classes3.dex */
public class c2 implements com.hgrouter.service.e {

    private static class a {
        static final c2 a = null;

        static {
            a = new c2();
        }
    }

    public c2() {
    }

    public static void a() {
        HgRouter.h().u(a.a);
    }

    @Override // com.hgrouter.service.e
    public <T> T create(Class<T> r2) {
        if (com.yy.hiyo.linkmic.base.d.class.equals(r2) == true) goto L7;
        return null;
    L7:
        return (T) new LinkMicService();
    }
}
