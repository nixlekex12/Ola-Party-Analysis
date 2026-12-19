package com.yy.appbase.util;

import android.graphics.drawable.Drawable;
import com.live.party.R;
import com.yy.base.utils.x0;
import net.ihago.online.srv.online.OnlineStatus;

/* JADX INFO: loaded from: classes5.dex */
public class y {
    public static Drawable a(int r1) {
        if (r1 != 2) goto L5;
    L16:
        int r2 = R.drawable.badge_status_online;
    L14:
        return x0.e(r2);
    L5:
        if (r1 == 3) goto L16;
        if (r1 != 4) goto L9;
        r2 = R.drawable.badge_status_chatroom;
        goto L14
    L9:
        if (r1 == 5) goto L12;
        return null;
    L12:
        r2 = R.drawable.badge_status_game;
        goto L14
    }

    public static int b(OnlineStatus r3) {
        if (r3 != null) goto L7;
        com.yy.base.logger.m.d("StatusUtil", "parseStatus failed cause status is null!!!", new Object[0]);
        return 0;
    L7:
        if (r3.online.booleanValue() == true) goto L10;
        return 0;
    L10:
        if (r3.inroom.booleanValue() == false) goto L14;
        return 4;
    L14:
        if (r3.ingame.booleanValue() == false) goto L18;
        return 5;
    L18:
        if ("base".equals(r3.plugin) == false) goto L21;
        return 3;
    L21:
        return 2;
    }
}
