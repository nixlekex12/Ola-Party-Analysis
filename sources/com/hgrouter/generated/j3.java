package com.hgrouter.generated;

import com.hgrouter.HgRouter;
import com.yy.game.gamemodule.pkgame.tools.PkGameToolsService;
import com.yy.game.gamemodule.pkgame.tools.PkGameToolsUiService;

/* JADX INFO: loaded from: classes3.dex */
public class j3 implements com.hgrouter.service.e {

    private static class a {
        static final j3 a = null;

        static {
            a = new j3();
        }
    }

    public j3() {
    }

    public static void a() {
        HgRouter.h().u(a.a);
    }

    @Override // com.hgrouter.service.e
    public <T> T create(Class<T> r2) {
        if (com.yy.hiyo.game.service.v.class.equals(r2) == false) goto L6;
        return (T) new com.yy.game.module.matchgame.service.d();
    L6:
        if (com.yy.hiyo.game.service.a0.class.equals(r2) == false) goto L9;
        return (T) new com.yy.game.gameservice.b();
    L9:
        if (com.yy.hiyo.game.service.t.class.equals(r2) == false) goto L12;
        return (T) new com.yy.game.gameservice.a();
    L12:
        if (com.yy.game.gamemodule.pkgame.tools.c.class.equals(r2) == false) goto L15;
        return (T) new PkGameToolsService();
    L15:
        if (com.yy.game.gamemodule.pkgame.tools.b.class.equals(r2) == true) goto L23;
        return null;
    L23:
        return (T) new PkGameToolsUiService();
    }
}
