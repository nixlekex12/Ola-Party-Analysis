package com.yy.hiyo.gamelist.home.presenter;

import com.yy.base.utils.d1;
import com.yy.framework.core.ui.AbstractWindow;

/* JADX INFO: loaded from: classes8.dex */
public class e {
    public static void a(AbstractWindow r1, int r2) {
        if (r1 != null) goto L4;
    L8:
        com.yy.hiyo.login.base.utils.a.e(r2);
        if (r2 != 1) goto L13;
        d1.w("play_game_count", 0);
        long r3 = System.currentTimeMillis();
        String r0 = "play_game_time";
    L11:
        d1.x(r0, r3);
        return;
    L13:
        if (r2 != 2) goto L16;
        r3 = System.currentTimeMillis();
        r0 = "guest_chat_session_time";
        goto L11
    L16:
        return;
    L4:
        if ("HomePageNew".equals(r1.getWindowName()) == true) goto L8;
        if (r2 == 6) goto L8;
    }

    public static void b(AbstractWindow r8) {
        if (com.yy.appbase.account.b.r() == false) goto L14;
        long r0 = d1.m("play_game_time");
        if (r0 > 0) goto L10;
        if (d1.k("play_game_count") < 3) goto L15;
    L8:
        a(r8, 1);
        return;
    L15:
        return;
    L10:
        if ((System.currentTimeMillis() - r0) > 86400000) goto L12;
        return;
    L12:
        if (d1.k("play_game_count") >= 3) goto L8;
        return;
    }
}
