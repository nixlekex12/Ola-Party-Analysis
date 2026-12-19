package com.yy.hiyo.app;

import com.yy.appbase.thirdreport.ThirdTrackEvent;
import com.yy.base.utils.d1;
import com.yy.base.utils.s1;
import java.util.Calendar;

/* JADX INFO: loaded from: classes5.dex */
public final class v {

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            long r0 = d1.m("appsflyer_new_user_start_time");
            if (r0 > 0) goto L5;
            return;
        L5:
            String r2 = "new_user_start_next_day";
            if (d1.g("new_user_start_next_day", false) == false) goto L8;
        L11:
            r2 = "new_user_start_third_day";
            if (d1.g("new_user_start_third_day", false) == false) goto L14;
        L16:
            r2 = "new_user_start_seventh_day";
            if (d1.g("new_user_start_seventh_day", false) == false) goto L19;
            return;
        L19:
            if (s1.q(Calendar.getInstance(Calendar.getInstance().getTimeZone()), r0, 6) == false) goto L23;
            com.yy.appbase.thirdreport.h r1 = com.yy.appbase.thirdreport.h.a;
            ThirdTrackEvent r3 = new ThirdTrackEvent();
            String r4 = "seventh_day";
        L10:
            r1.f(r3.a(r4));
            d1.u(r2, true);
            return;
        L23:
            return;
        L14:
            if (s1.w(Calendar.getInstance(Calendar.getInstance().getTimeZone()), r0) == false) goto L16;
            r1 = com.yy.appbase.thirdreport.h.a;
            r3 = new ThirdTrackEvent();
            r4 = "third_day";
            goto L10
        L8:
            if (s1.v(Calendar.getInstance(Calendar.getInstance().getTimeZone()), r0) == false) goto L11;
            r1 = com.yy.appbase.thirdreport.h.a;
            r3 = new ThirdTrackEvent();
            r4 = ThirdTrackEvent.x;
            goto L10
        }
    }

    public static void a() {
        com.yy.base.taskexecutor.u.q(new a());
    }
}
