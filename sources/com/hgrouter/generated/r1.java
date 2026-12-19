package com.hgrouter.generated;

import com.hgrouter.HgRouter;
import com.yy.hiyo.pk.PkService;

/* JADX INFO: loaded from: classes3.dex */
public class r1 implements com.hgrouter.service.e {

    private static class a {
        static final r1 a = null;

        static {
            a = new r1();
        }
    }

    public r1() {
    }

    public static void a() {
        HgRouter.h().u(a.a);
    }

    @Override // com.hgrouter.service.e
    public <T> T create(Class<T> r2) {
        if (com.yy.hiyo.pk.base.video.a.class.equals(r2) == true) goto L7;
        return null;
    L7:
        return (T) new PkService();
    }
}
