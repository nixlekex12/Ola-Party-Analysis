package com.hgrouter.generated;

import com.hgrouter.HgRouter;

/* JADX INFO: loaded from: classes3.dex */
public class e2 implements com.hgrouter.service.e {

    private static class a {
        static final e2 a = null;

        static {
            a = new e2();
        }
    }

    public e2() {
    }

    public static void a() {
        HgRouter.h().u(a.a);
    }

    @Override // com.hgrouter.service.e
    public <T> T create(Class<T> r2) {
        if (com.yy.hiyo.amongus.base.d.class.equals(r2) == true) goto L7;
        return null;
    L7:
        return (T) new com.yy.hiyo.amongus.g();
    }
}
