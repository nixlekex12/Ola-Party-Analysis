package com.yy.hiyo.game.base.teamgame;

import android.content.Context;
import com.live.party.R;
import com.yy.appbase.ui.dialog.f0;
import com.yy.base.g;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.hiyo.game.base.bean.GameInfo;

/* JADX INFO: loaded from: classes8.dex */
public class TeamInviteResCodeHelper {
    public TeamInviteResCodeHelper() {
    }

    private static String getStringByCode(long r1) {
        int r2 = new Long(r1).intValue();
        if (r2 == 2010) goto L15;
        switch(r2) {
            case 2000: goto L14;
            case 2001: goto L13;
            case 2002: goto L12;
            case 2003: goto L11;
            case 2004: goto L10;
            case 2005: goto L7;
            default: goto L5;
        };
    L5:
        return "";
    L7:
        int r3 = R.string.error_team_game_in_team;
    L9:
        return x0.k(r3);
    L10:
        r3 = R.string.team_invalid;
        goto L9
    L11:
        r3 = R.string.error_team_game_user_gaming;
        goto L9
    L12:
        r3 = R.string.error_team_game_has_begun;
        goto L9
    L13:
        r3 = R.string.error_team_game_invalid;
        goto L9
    L14:
        r3 = R.string.error_team_game_full;
        goto L9
    L15:
        r3 = R.string.team_in_matching;
        goto L9
    }

    public static void handleResCode(long r6, Context r8, final GameInfo r9) {
        if (r6 != 2003) goto L5;
        new h(r8).x(new f0(x0.k(R.string.team_game_game_in_team), x0.k(R.string.contact_dialog_ok), x0.k(R.string.contact_dialog_cancel), true, new AnonymousClass1(r9)));
        return;
    L5:
        showToast(r6);
    }

    public static void showToast(long r1) {
        String r2 = getStringByCode(r1);
        if (p1.E(r2) == true) goto L6;
        ToastUtils.q(g.b, r2, 1);
        return;
    }
}
