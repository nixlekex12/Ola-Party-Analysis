package com.yy.hiyo.game.framework.utils;

import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.w1;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.bean.j;
import java.io.File;

/* JADX INFO: loaded from: classes8.dex */
public class d {
    public static /* synthetic */ void a(GameInfo r0) {
        d(r0);
    }

    public static void b(j r1) {
        if (r1 == null) goto L11;
        final GameInfo r2 = r1.getGameInfo();
        if (r2 == null) goto L13;
        Runnable r0 = new c(r2);
        if (u.O() == false) goto L9;
        u.q(r0);
        return;
    L9:
        r0.run();
        return;
    L13:
        return;
    }

    public static String c(long r4, long r6) {
        StringBuilder r0 = new StringBuilder("s_");
        if (r4 < r6) goto L5;
        long r2 = r6;
    L6:
        if (r4 > r6) goto L8;
        r4 = r6;
    L8:
        r0.append(r2);
        r0.append("_");
        r0.append(r4);
        return r0.toString();
    L5:
        r2 = r4;
        goto L6
    }

    private static /* synthetic */ void d(GameInfo r5) {
        String r0 = com.yy.hiyo.game.framework.download.j.h(r5);
        if (w1.j(new File(r0), r5.getModulerMd5(), 0) == true) goto L5;
        com.yy.hiyo.game.framework.download.j.d(r5);
        m.l("cocosLua", "delete game!!!,info:%s, path:%s", new Object[]{r5, r0});
        return;
    L5:
        m.l("cocosLua", "game is valid,do not delete it, path:%s", new Object[]{r0});
    }
}
