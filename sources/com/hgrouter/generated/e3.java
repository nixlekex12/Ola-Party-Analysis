package com.hgrouter.generated;

import com.hgrouter.HgRouter;
import com.yy.game.main.moudle.rank.GameRankService;
import com.yy.game.main.moudle.recentplay.RecentPlayService;

/* JADX INFO: loaded from: classes3.dex */
public class e3 implements com.hgrouter.service.e {

    private static class a {
        static final e3 a = null;

        static {
            a = new e3();
        }
    }

    public e3() {
    }

    public static void a() {
        HgRouter.h().u(a.a);
    }

    @Override // com.hgrouter.service.e
    public <T> T create(Class<T> r3) {
        if (com.yy.hiyo.game.service.q.class.equals(r3) == false) goto L6;
        return (T) new com.yy.game.main.moudle.rank.a();
    L6:
        if (com.yy.hiyo.game.service.q.class.equals(r3) == false) goto L9;
        return (T) new GameRankService();
    L9:
        if (com.yy.hiyo.game.service.h.class.equals(r3) == false) goto L12;
        return (T) new com.yy.game.main.moudle.gameicon.e();
    L12:
        if (com.yy.hiyo.game.service.recentplay.a.class.equals(r3) == true) goto L19;
        return null;
    L19:
        return (T) new RecentPlayService();
    }
}
