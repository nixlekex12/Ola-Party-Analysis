package com.yy.hiyo.coins.base;

import android.content.SharedPreferences;
import com.yy.base.utils.g1;

/* JADX INFO: loaded from: classes5.dex */
public class c {
    private static SharedPreferences a;

    public c() {
    }

    public static long a() {
        long r0 = c().getLong("key_guest_register_coin_reward_test_uid", 0);
        com.yy.base.featurelog.d.b("FTGameCoins", "GameCoinsFlags getCoinRewardGuestUid: %d", new Object[]{Long.valueOf(r0)});
        return r0;
    }

    public static boolean b() {
        return c().getBoolean("key_tip_play_game_coins", false);
    }

    private static SharedPreferences c() {
        if (a != null) goto L15;
        monitor-enter(c.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (a != null) goto L9;
        a = g1.a.e(com.yy.base.g.b, "GameCoinsData", 0);     // Catch: Throwable -> L11
    L9:
        monitor-exit(c.class);     // Catch: Throwable -> L11
    L15:
        return a;
    }

    public static boolean d() {
        return c().getBoolean("key_tip_game_coins_wallet", false);
    }

    public static boolean e(long r4) {
        boolean r0 = c().contains("key_tips_has_play_coins_game_" + r4);
        com.yy.base.featurelog.d.b("FTGameCoins", "GameCoinsFlags hasContainsKeyPlayCoinsGame: %s uid: %s", new Object[]{Boolean.valueOf(r0), Long.valueOf(r4)});
        return r0;
    }

    public static void f(long r3) {
        com.yy.base.featurelog.d.b("FTGameCoins", "GameCoinsFlags setCoinRewardGuestUid: %d", new Object[]{Long.valueOf(r3)});
        c().edit().putLong("key_guest_register_coin_reward_test_uid", r3).apply();
    }

    public static void g(boolean r3, long r4) {
        com.yy.base.featurelog.d.b("FTGameCoins", "GameCoinsFlags setPlayCoinsGameValue: %s  uid: %s", new Object[]{Boolean.valueOf(r3), Long.valueOf(r4)});
        c().edit().putBoolean("key_tips_has_play_coins_game_" + r4, r3).apply();
    }

    public static void h() {
        com.yy.base.featurelog.d.b("FTGameCoins", "GameCoinsFlags updateGameCoinsPlayTipValue", new Object[0]);
        c().edit().putBoolean("key_tip_play_game_coins", true).apply();
    }

    public static void i() {
        com.yy.base.featurelog.d.b("FTGameCoins", "GameCoinsFlags updateGameCoinsWalletTipValue", new Object[0]);
        c().edit().putBoolean("key_tip_game_coins_wallet", true).apply();
    }
}
