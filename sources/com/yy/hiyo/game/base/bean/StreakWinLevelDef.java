package com.yy.hiyo.game.base.bean;

/* JADX INFO: loaded from: classes8.dex */
public class StreakWinLevelDef {
    public StreakWinLevelDef() {
    }

    public static int getStreakWinLevel(int r1) {
        if (r1 < 20) goto L6;
        return 20;
    L6:
        if (r1 < 10) goto L9;
        return 10;
    L9:
        if (r1 < 5) goto L12;
        return 5;
    L12:
        if (r1 < 3) goto L14;
        return 3;
    L14:
        return 0;
    }
}
