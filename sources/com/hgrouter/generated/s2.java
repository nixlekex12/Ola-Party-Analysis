package com.hgrouter.generated;

import com.hgrouter.HgRouter;

/* JADX INFO: loaded from: classes3.dex */
public class s2 implements com.hgrouter.service.e {

    private static class a {
        static final s2 a = null;

        static {
            a = new s2();
        }
    }

    public s2() {
    }

    public static void a() {
        HgRouter.h().u(a.a);
    }

    @Override // com.hgrouter.service.e
    public <T> T create(Class<T> r2) {
        if (com.yy.hiyo.game.service.y.class.equals(r2) == false) goto L6;
        return (T) new com.yy.game.moduleloader.fakeloader.e();
    L6:
        if (com.yy.hiyo.game.service.r.class.equals(r2) == true) goto L11;
        return null;
    L11:
        return (T) new com.yy.game.moduleloader.fakeloader.a();
    }
}
