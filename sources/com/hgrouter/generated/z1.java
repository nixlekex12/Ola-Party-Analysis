package com.hgrouter.generated;

import com.hgrouter.HgRouter;
import com.yy.im.module.room.game.ImGameService;

/* JADX INFO: loaded from: classes3.dex */
public class z1 implements com.hgrouter.service.e {

    private static class a {
        static final z1 a = null;

        static {
            a = new z1();
        }
    }

    public z1() {
    }

    public static void a() {
        HgRouter.h().u(a.a);
    }

    @Override // com.hgrouter.service.e
    public <T> T create(Class<T> r2) {
        if (com.yy.im.module.room.game.b.class.equals(r2) == false) goto L6;
        return (T) new ImGameService();
    L6:
        if (com.yy.hiyo.im.d.class.equals(r2) == true) goto L11;
        return null;
    L11:
        return (T) new com.yy.im.chatpanel.b();
    }
}
