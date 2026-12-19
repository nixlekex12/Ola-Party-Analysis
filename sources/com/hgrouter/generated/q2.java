package com.hgrouter.generated;

import com.hgrouter.HgRouter;
import com.yy.hiyo.gamelist.gamegrowth.GameGrowthServiceImp;
import com.yy.hiyo.gamelist.home.adapter.module.mygame.MyGameService;
import com.yy.hiyo.gamelist.home.gamelisttop.GameListTopUserInfoService;
import com.yy.hiyo.gamelist.main.GameTabMainService;

/* JADX INFO: loaded from: classes3.dex */
public class q2 implements com.hgrouter.service.e {

    private static class a {
        static final q2 a = null;

        static {
            a = new q2();
        }
    }

    public q2() {
    }

    public static void a() {
        HgRouter.h().u(a.a);
    }

    @Override // com.hgrouter.service.e
    public <T> T create(Class<T> r2) {
        if (com.yy.hiyo.gamelist.base.service.mygame.a.class.equals(r2) == false) goto L6;
        return (T) new MyGameService();
    L6:
        if (com.yy.hiyo.newhome.v5.a.class.equals(r2) == false) goto L9;
        return (T) new GameListTopUserInfoService();
    L9:
        if (com.yy.hiyo.gamelist.base.service.gamegrowth.b.class.equals(r2) == false) goto L12;
        return (T) new GameGrowthServiceImp();
    L12:
        if (com.yy.hiyo.gamelist.base.service.b.class.equals(r2) == true) goto L19;
        return null;
    L19:
        return (T) new GameTabMainService();
    }
}
