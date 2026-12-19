package com.hgrouter.generated;

import com.hgrouter.HgRouter;

/* JADX INFO: loaded from: classes3.dex */
public class z3 implements com.hgrouter.service.e {

    private static class a {
        static final z3 a = null;

        static {
            a = new z3();
        }
    }

    public z3() {
    }

    public static void a() {
        HgRouter.h().u(a.a);
    }

    @Override // com.hgrouter.service.e
    public <T> T create(Class<T> r2) {
        if (com.yy.hiyo.invitation.code.base.service.a.class.equals(r2) == true) goto L7;
        return null;
    L7:
        return (T) new com.yy.hiyo.invitation.code.servic.a();
    }
}
