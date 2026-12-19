package com.hgrouter.generated;

import com.hgrouter.HgRouter;

/* JADX INFO: loaded from: classes3.dex */
public class v1 implements com.hgrouter.service.e {

    private static class a {
        static final v1 a = null;

        static {
            a = new v1();
        }
    }

    public v1() {
    }

    public static void a() {
        HgRouter.h().u(a.a);
    }

    @Override // com.hgrouter.service.e
    public <T> T create(Class<T> r2) {
        if (com.yy.hiyo.match_game.base.service.a.class.equals(r2) == true) goto L7;
        return null;
    L7:
        return (T) new com.yy.hiyo.match_game.m();
    }
}
