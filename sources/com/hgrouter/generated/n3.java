package com.hgrouter.generated;

import com.hgrouter.HgRouter;
import com.yy.hiyo.teamup.list.TeamUpListService;
import com.yy.hiyo.teamup.list.player.TeamUpPlayerService;
import com.yy.hiyo.teamup.list.player.TeamUpPlayerService2;

/* JADX INFO: loaded from: classes3.dex */
public class n3 implements com.hgrouter.service.e {

    private static class a {
        static final n3 a = null;

        static {
            a = new n3();
        }
    }

    public n3() {
    }

    public static void a() {
        HgRouter.h().u(a.a);
    }

    @Override // com.hgrouter.service.e
    public <T> T create(Class<T> r2) {
        if (com.yy.hiyo.teamup.list.base.c.class.equals(r2) == false) goto L6;
        return (T) new TeamUpPlayerService2();
    L6:
        if (com.yy.hiyo.teamup.list.base.d.class.equals(r2) == false) goto L9;
        return (T) new TeamUpPlayerService();
    L9:
        if (com.yy.hiyo.teamup.list.base.b.class.equals(r2) == false) goto L12;
        return (T) new TeamUpListService();
    L12:
        if (com.yy.hiyo.teamup.list.base.a.class.equals(r2) == true) goto L19;
        return null;
    L19:
        return (T) new com.yy.hiyo.teamup.list.g();
    }
}
