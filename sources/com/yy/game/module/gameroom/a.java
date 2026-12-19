package com.yy.game.module.gameroom;

import android.text.TextUtils;
import com.yy.appbase.account.b;
import com.yy.base.logger.m;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.hiyo.game.base.GameResultBean;
import com.yy.hiyo.game.framework.bean.GameDataModel;
import ikxd.gameresult.PKWinStreakPush;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    private long[] a;

    public a() {
    }

    private boolean a() {
        if (this.a != null) goto L5;
        c();
    L5:
        long r0 = System.currentTimeMillis();
        long[] r2 = this.a;
        long r4 = r0 - r2[0];
        long r1 = r0 - r2[1];
        if (r4 >= 86400000) goto L8;
        return false;
    L8:
        if (r1 >= 86400000) goto L11;
        return false;
    L11:
        if (r4 < 604800000) goto L13;
    L14:
        return true;
    L13:
        if (r1 >= 604800000) goto L14;
        return false;
    }

    private void c() {
        this.a = new long[]{0, 0};
        String r1 = d1.o("winning_streak_interrupted_time");
        if (TextUtils.isEmpty(r1) == false) goto L5;
        return;
    L5:
        String[] r2 = r1.split(";");
        if (r2 != null) goto L8;
        return;
    L8:
        int r3 = 0;
    L10:
        if (r3 >= r2.length) goto L13;
        if (r3 >= 2) goto L16;
        this.a[r3] = p1.P(r2[r3]);
        r3 = r3 + 1;
        goto L10
    L16:
        return;
    }

    public boolean b(GameResultBean r7) {
        PKWinStreakPush r0 = GameDataModel.instance.getWinStreakData();
        if (r0 != null) goto L6;
        return false;
    L6:
        if (r0.win_streak_count.longValue() >= 5) goto L8;
        return false;
    L8:
        if (r7 != null) goto L10;
        return false;
    L10:
        List<String> r8 = r7.getWinners();
        if (r8 != null) goto L14;
        return false;
    L14:
        if (r8.contains(String.valueOf(b.n())) == false) goto L17;
        return false;
    L17:
        return a();
    }

    public void d() {
        if (this.a != null) goto L5;
        return;
    L5:
        long r0 = System.currentTimeMillis();
        long[] r2 = this.a;
        if (r2[0] >= r2[1]) goto L8;
        r2[0] = r0;
    L9:
        String r1 = "" + this.a[0] + ";" + this.a[1];
        d1.y("winning_streak_interrupted_time", r1);
        m.l("StreakWinInterruptedHelper", "saveNotifyTime :" + r1, new Object[0]);
        return;
    L8:
        r2[1] = r0;
        goto L9
    }
}
