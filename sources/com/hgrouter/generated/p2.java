package com.hgrouter.generated;

import com.hgrouter.HgRouter;

/* JADX INFO: loaded from: classes3.dex */
public class p2 implements com.hgrouter.service.e {

    private static class a {
        static final p2 a = null;

        static {
            a = new p2();
        }
    }

    public p2() {
    }

    public static void a() {
        HgRouter.h().u(a.a);
    }

    @Override // com.hgrouter.service.e
    public <T> T create(Class<T> r2) {
        if (com.yy.framework.service.g.class.equals(r2) == false) goto L6;
        return (T) new com.yy.framework.service.c();
    L6:
        if (com.yy.framework.service.e.class.equals(r2) == false) goto L9;
        return (T) new com.yy.framework.service.b();
    L9:
        if (com.yy.framework.service.d.class.equals(r2) == false) goto L12;
        return (T) new com.yy.framework.service.a();
    L12:
        if (com.hgrouter.yyuri.compat.a.class.equals(r2) == true) goto L19;
        return null;
    L19:
        return (T) new com.hgrouter.yyuri.compat.b();
    }
}
