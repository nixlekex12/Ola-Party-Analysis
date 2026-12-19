package com.yy.game.main.model;

import com.yy.appbase.thirdreport.ThirdTrackEvent;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.s1;

/* JADX INFO: loaded from: classes5.dex */
public final class d {

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            long r0 = d1.m("appsflyer_new_user_start_time");
            if (r0 > 0) goto L5;
            return;
        L5:
            int r3 = d1.k("new_user_start_game_counts");
            if (r3 != 10) goto L9;
            return;
        L9:
            if (s1.r(r0, System.currentTimeMillis()) == false) goto L14;
            int r4 = r3 + 1;
            d1.w("new_user_start_game_counts", r4);
            if (r4 != 10) goto L15;
            com.yy.appbase.thirdreport.h.a.f(new ThirdTrackEvent().a(ThirdTrackEvent.w));
            return;
        L15:
            return;
        }
    }

    public static void a() {
        u.q(new a());
    }
}
