package com.yy.hiyo.channel.statistics;

import com.yy.appbase.thirdreport.ThirdTrackEvent;
import com.yy.appbase.thirdreport.h;
import com.yy.base.utils.d1;
import com.yy.base.utils.s1;
import java.util.Calendar;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    public static final a a = null;
    private static long b;
    private static long c;

    static {
        a = new a();
    }

    private a() {
    }

    private final boolean a() {
        if (c > 0) goto L6;
        c = d1.n("appsflyer_new_user_start_time", 0);
    L6:
        if (c <= 0) goto L8;
        return true;
    L8:
        return false;
    }

    private final void b() {
        String r0 = c("af_report_live_room_stay_duration_5min", c);
        if (d1.g(r0, false) == true) goto L6;
        f("newuser_stay5min_liveroom");
        d1.u(r0, true);
        return;
    }

    private final String c(String r2, long r3) {
        return r2 + '-' + r3;
    }

    private final void f(String r3) {
        h.a.f(new ThirdTrackEvent().a(r3));
    }

    public final void d() {
        if (a() == true) goto L5;
        return;
    L5:
        b = System.currentTimeMillis();
        if (s1.r(System.currentTimeMillis(), c) == false) goto L20;
        String r0 = c("af_enter_live_room_count", c);
        int r2 = d1.l(r0, 0);
        if (r2 != 0) goto L10;
        String r3 = "newuser_enter_liveroom";
    L17:
        f(r3);
    L18:
        d1.w(r0, r2 + 1);
        return;
    L10:
        if (r2 != 2) goto L12;
        r3 = "newuser_click3time_livepic";
        goto L17
    L12:
        if (r2 != 4) goto L18;
        r3 = "newuser_click5time_livepic";
        goto L17
    L20:
        if (s1.v(Calendar.getInstance(Calendar.getInstance().getTimeZone()), c) == false) goto L26;
        String r1 = c("af_report_next_day_enter_live_room", c);
        if (d1.g(r1, false) == true) goto L27;
        d1.u(r1, true);
        f("newuser_day2back_liveroom");
        return;
    L27:
        return;
    }

    public final void e() {
        if (a() == true) goto L6;
        return;
    L6:
        if (s1.r(System.currentTimeMillis(), c) == true) goto L9;
        return;
    L9:
        if (b <= 0) goto L18;
        String r0 = c("af_live_room_stay_duration", c);
        long r4 = d1.n(r0, 0) + (System.currentTimeMillis() - b);
        d1.x(r0, r4);
        long r5 = r4 / ((long) 60000);
        if (r5 <= 10) goto L16;
        String r1 = c("af_report_live_room_stay_duration_10min", c);
        if (d1.g(r1, false) == true) goto L17;
        f("newuser_stay10min_liveroom");
        d1.u(r1, true);
    L17:
        b();
        goto L18
    L16:
        if (r5 > 5) goto L17;
    L18:
        b = 0;
    }

    public final void g() {
        if (a() == true) goto L6;
        return;
    L6:
        if (s1.r(System.currentTimeMillis(), c) == true) goto L8;
        return;
    L8:
        String r0 = c("af_new_device_follow_user_count", c);
        int r1 = d1.l(r0, 0);
        if (r1 != 1) goto L11;
        String r3 = "newuser_follow2ppl_liveroom";
    L15:
        f(r3);
    L16:
        d1.w(r0, r1 + 1);
        return;
    L11:
        if (r1 != 4) goto L16;
        r3 = "newuser_follow5ppl_liveroom";
        goto L15
    }

    public final void h() {
        if (a() == true) goto L6;
        return;
    L6:
        if (s1.r(System.currentTimeMillis(), c) == true) goto L8;
        return;
    L8:
        String r0 = c("af_live_room_send_msg_count", c);
        int r1 = d1.l(r0, 0);
        if (r1 != 4) goto L11;
        String r2 = "newuser_send5mes_liveroom";
    L15:
        f(r2);
    L16:
        d1.w(r0, r1 + 1);
        return;
    L11:
        if (r1 != 9) goto L16;
        r2 = "newuser_send10mes_liveroom";
        goto L15
    }
}
