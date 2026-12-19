package com.hgrouter.generated;

import com.hgrouter.HgRouter;
import com.yy.hiyo.push.PushService;

/* JADX INFO: loaded from: classes3.dex */
public class f3 implements com.hgrouter.service.e {

    private static class a {
        static final f3 a = null;

        static {
            a = new f3();
        }
    }

    public f3() {
    }

    public static void a() {
        HgRouter.h().u(a.a);
    }

    @Override // com.hgrouter.service.e
    public <T> T create(Class<T> r2) {
        if (com.yy.hiyo.push.base.c.class.equals(r2) == true) goto L7;
        return null;
    L7:
        return (T) new PushService();
    }
}
