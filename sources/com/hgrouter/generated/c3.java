package com.hgrouter.generated;

import com.hgrouter.HgRouter;
import com.yy.hiyo.festival.screen.ScreenService;

/* JADX INFO: loaded from: classes3.dex */
public class c3 implements com.hgrouter.service.e {

    private static class a {
        static final c3 a = null;

        static {
            a = new c3();
        }
    }

    public c3() {
    }

    public static void a() {
        HgRouter.h().u(a.a);
    }

    @Override // com.hgrouter.service.e
    public <T> T create(Class<T> r2) {
        if (com.yy.hiyo.festival.base.a.class.equals(r2) == true) goto L7;
        return null;
    L7:
        return (T) new ScreenService();
    }
}
