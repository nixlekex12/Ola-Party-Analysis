package com.yy.hiyo.game.base.teamgame;

import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.gamemode.GameModeInfo;
import com.yy.hiyo.game.base.gamemode.MultiModeInfo;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class TeamModeHelper {
    public TeamModeHelper() {
    }

    public static String getModeInfoById(GameInfo r3, int r4) {
        if (isMultiMode(r3) == true) goto L5;
        return null;
    L5:
        List<GameModeInfo> r5 = r3.getMultiModeInfo().getModeList();
        if (r5 == null) goto L16;
        Iterator<GameModeInfo> r6 = r5.iterator();
    L9:
        if (r6.hasNext() == false) goto L16;
        GameModeInfo r0 = r6.next();
        if (r0 == null) goto L9;
        if (r0.getId() != r4) goto L9;
        return r0.getName();
    L16:
        return null;
    }

    public static boolean hasModeid(GameInfo r1) {
        if (r1 != null) goto L6;
        return false;
    L6:
        if (r1.getMultiModeInfo() == null) goto L9;
        return true;
    L9:
        return false;
    }

    public static boolean isMultiMode(GameInfo r2) {
        if (r2 != null) goto L5;
        return false;
    L5:
        MultiModeInfo r3 = r2.getMultiModeInfo();
        if (r3 != null) goto L9;
        return false;
    L9:
        if (r3.getModeList() != null) goto L11;
    L14:
        return false;
    L11:
        if (r3.getModeList().size() <= 0) goto L14;
        return true;
    }
}
