package com.yy.game.gamemodule.pkgame.gameresult.pkevent;

import net.ihago.ymicro.api.pkgameactivity.GetGameResultRes;

/* JADX INFO: loaded from: classes5.dex */
public final class s {
    public static final /* synthetic */ String a(GetGameResultRes r0) {
        return b(r0);
    }

    private static final String b(GetGameResultRes r3) {
        return "GetGameResultRes(errcode = " + r3.result.errcode + ", use_prop{ " + r3.use_prop.content + ", " + r3.use_prop.icon + "},is_win: " + r3.is_win + ",dan_diff: " + r3.dan_diff + ",dan:{" + r3.dan.value + ", " + r3.dan.name + ", " + r3.dan.icon + "}win_streak: " + r3.win_streak + ",current_integral: " + r3.current_integral + ",this_game_integral: " + r3.this_game_integral + ",current_integral: " + r3.current_integral + ",next_dan_integral: " + r3.next_dan_integral + ",win_rate: " + r3.win_rate + ",)";
    }
}
