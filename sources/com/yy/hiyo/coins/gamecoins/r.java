package com.yy.hiyo.coins.gamecoins;

import com.yy.hiyo.game.base.GameNotificationDef;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.GameInfoSource;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class r {
    private com.yy.framework.core.ui.dialog.frame.h a;
    private y b;
    private com.yy.hiyo.game.service.callback.u c;
    private Runnable d;

    class a implements Runnable {
        final /* synthetic */ r a;

        a(r r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.base.featurelog.d.b("FTGameCoins GameCoinsDataManager", "notify COINS_GAME_START_TIME to refresh homeData", new Object[0]);
            com.yy.framework.core.y r0 = com.yy.framework.core.y.a(GameNotificationDef.COINS_GAME_START_TIME);
            com.yy.framework.core.z.i().l(r0);
        }
    }

    public r(com.yy.framework.core.ui.dialog.frame.h r3) {
        this.c = new q(this);
        this.d = new a(this);
        this.a = r3;
        y r0 = new y(r3);
        this.b = r0;
        r0.g();
        com.yy.base.featurelog.d.b("FTGameCoins GameCoinsDataManager", "register gameFilter", new Object[0]);
    }

    public static /* synthetic */ void a(r r0, GameInfoSource r1, List r2) {
        r0.e(r1, r2);
    }

    private long c(List<GameInfo> r13) {
        if (com.yy.base.utils.r.f(r13) == false) goto L5;
        return 0;
    L5:
        Calendar r0 = Calendar.getInstance();
        long r3 = (r0.get(13) + (r0.get(12) * 60)) + ((r0.get(11) * 60) * 60);
        long r6 = 0;
        int r5 = 0;
    L7:
        if (r5 >= r13.size()) goto L18;
        GameInfo r8 = r13.get(r5);
        if (r8 == null) goto L17;
        if (r8.getGoldDayStartTime() <= r3) goto L17;
        long r9 = r8.getGoldDayStartTime() - r3;
        if (r9 >= r6) goto L15;
    L16:
        com.yy.base.featurelog.d.b("FTGameCoins GameCoinsDataManager", "update minCoinsOpenTime time: %s  gid: %s", new Object[]{Long.valueOf(r9), r8.gid});
        r6 = r9;
        goto L17
    L15:
        if (r6 == 0) goto L16;
    L17:
        r5 = r5 + 1;
        goto L7
    L18:
        return r6;
    }

    private void d(List<GameInfo> r10) {
        com.yy.base.taskexecutor.u.Z(this.d);
        if (com.yy.base.utils.r.f(r10) == false) goto L6;
        com.yy.base.featurelog.d.b("FTGameCoins GameCoinsDataManager", "judgeTimerRefreshHomeData data is null", new Object[0]);
        return;
    L6:
        ArrayList r0 = new ArrayList();
        Iterator<GameInfo> r11 = r10.iterator();
    L8:
        if (r11.hasNext() == false) goto L15;
        GameInfo r3 = r11.next();
        if (r3 == null) goto L8;
        if (r3.getGoldDayStartTime() <= 0) goto L8;
        r0.add(r3);
        goto L8
    L15:
        long r6 = c(r0);
        com.yy.base.featurelog.d.b("FTGameCoins GameCoinsDataManager", "judgeTimerRefreshHomeData minStartTime: %s", new Object[]{Long.valueOf(r6)});
        if (r6 <= 0) goto L26;
        com.yy.base.taskexecutor.u.X(this.d, (r6 + 5) * 1000);
        return;
    }

    private /* synthetic */ void e(GameInfoSource r4, List r5) {
        com.yy.base.featurelog.d.b("FTGameCoins GameCoinsDataManager", "OnGameInfoChangedListener type: %s dataSize: %s", new Object[]{r4, Integer.valueOf(com.yy.base.utils.r.t(r5))});
        if (r4 == GameInfoSource.HOME) goto L5;
        return;
    L5:
        d(r5);
    }

    public com.yy.hiyo.game.service.callback.u b() {
        return this.c;
    }
}
