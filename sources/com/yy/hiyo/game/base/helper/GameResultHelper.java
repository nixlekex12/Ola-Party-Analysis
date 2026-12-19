package com.yy.hiyo.game.base.helper;

import com.yy.hiyo.game.base.GameResultBean;

/* JADX INFO: loaded from: classes8.dex */
public class GameResultHelper {
    public GameResultHelper() {
    }

    public static boolean imDraw(GameResultBean r0) {
        if (r0 != null) goto L4;
    L6:
        return false;
    L4:
        if (r0.isDraw() == false) goto L6;
        return true;
    }

    public static boolean imLose(GameResultBean r1) {
        if (imDraw(r1) == false) goto L5;
    L7:
        return false;
    L5:
        if (imWin(r1) == true) goto L7;
        return true;
    }

    public static boolean imWin(GameResultBean r2) {
        if (r2 != null) goto L4;
    L8:
        return false;
    L4:
        if (r2.getWinners() == null) goto L8;
        if (r2.getWinners().contains(String.valueOf(com.yy.appbase.account.b.n())) == false) goto L8;
        return true;
    }
}
