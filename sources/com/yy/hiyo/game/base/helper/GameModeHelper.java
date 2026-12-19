package com.yy.hiyo.game.base.helper;

import com.yy.hiyo.game.base.bean.GameInfo;

/* JADX INFO: loaded from: classes8.dex */
public class GameModeHelper {
    public GameModeHelper() {
    }

    public static boolean is2V2Mode(GameInfo r1) {
        if (r1 != null) goto L4;
    L6:
        return false;
    L4:
        if (r1.getGameMode() != 7) goto L6;
        return true;
    }

    public static boolean isTeamMode(GameInfo r1) {
        if (r1 != null) goto L4;
    L6:
        return false;
    L4:
        if (r1.getGameMode() != 4) goto L6;
        return true;
    }
}
