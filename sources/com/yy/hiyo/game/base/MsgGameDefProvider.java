package com.yy.hiyo.game.base;

import com.yy.framework.core.u;

/* JADX INFO: loaded from: classes8.dex */
public class MsgGameDefProvider {
    public static final int QUERY_SAMESCREEN_GAMES = 0;
    public static final int SELECT_SAMESCREEN = 0;

    static {
        SELECT_SAMESCREEN = generateID();
        QUERY_SAMESCREEN_GAMES = generateID();
    }

    public MsgGameDefProvider() {
    }

    private static int generateID() {
        return u.generateID();
    }
}
