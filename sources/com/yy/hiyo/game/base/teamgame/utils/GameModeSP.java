package com.yy.hiyo.game.base.teamgame.utils;

import android.content.SharedPreferences;
import com.yy.appbase.account.b;
import com.yy.base.g;
import com.yy.base.utils.g1;

/* JADX INFO: loaded from: classes8.dex */
public class GameModeSP {
    private static SharedPreferences mSharedPreferences;

    public GameModeSP() {
    }

    private static String genSelectedModeKey(String r3) {
        return String.format("SELECTED_MODE_%d_%s", new Object[]{Long.valueOf(b.n()), r3});
    }

    public static int getGameSelectedMode(String r2) {
        return getSP().getInt(genSelectedModeKey(r2), -1);
    }

    private static SharedPreferences getSP() {
        if (mSharedPreferences != null) goto L6;
        mSharedPreferences = g1.a.e(g.b, "game_selected_mode", 0);
    L6:
        return mSharedPreferences;
    }

    public static void setGameSelectedMode(String r1, int r2) {
        getSP().edit().putInt(genSelectedModeKey(r1), r2).apply();
    }
}
