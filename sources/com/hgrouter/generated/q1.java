package com.hgrouter.generated;

import com.hgrouter.HgRouter;

/* JADX INFO: loaded from: classes3.dex */
public class q1 implements com.hgrouter.service.e {

    private static class a {
        static final q1 a = null;

        static {
            a = new q1();
        }
    }

    public q1() {
    }

    public static void a() {
        HgRouter.h().u(a.a);
    }

    @Override // com.hgrouter.service.e
    public <T> T create(Class<T> r2) {
        if (com.yy.appbase.service.u.class.equals(r2) == true) goto L7;
        return null;
    L7:
        return (T) new com.yy.hiyo.share.invite.b();
    }
}
