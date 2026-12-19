package com.yy.game.gamemodule.teamgame;

import com.yy.yylite.commonbase.hiido.i;

/* JADX INFO: loaded from: classes5.dex */
public class h {
    public static void a(com.yy.hiyo.game.service.bean.teamgame.a r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023773").p("is_exit", "1").p("game_type", "4").p("gid", r3.getGameInfo().getGid()));
    }

    public static void b(com.yy.hiyo.game.service.bean.teamgame.a r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023773").p("function_id", "load").p("gid", r3.getGameInfo().getGid()).p("game_type", "" + r3.getGameInfo().getGameMode()));
    }

    public static void c(com.yy.hiyo.game.service.bean.teamgame.a r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023777").p("function_id", "show").p("roomid", r3.getPlayerSessionId()).p("gid", r3.getGameInfo().getGid()));
    }

    public static void d(com.yy.hiyo.game.service.bean.teamgame.a r3, long r4) {
        if (r3 != null) goto L4;
        return;
    L4:
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023773").p("function_id", "load_fail").p("match_time", String.valueOf(System.currentTimeMillis() - r4)).p("gid", r3.getGameInfo().getGid()).p("game_type", String.valueOf(r3.getGameInfo().getGameMode())));
    }

    public static void e(com.yy.hiyo.game.service.bean.teamgame.a r3, long r4) {
        if (r3 != null) goto L4;
        return;
    L4:
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023773").p("function_id", "load_success").p("match_time", String.valueOf(System.currentTimeMillis() - r4)).p("gid", r3.getGameInfo().getGid()).p("game_type", String.valueOf(r3.getGameInfo().getGameMode())));
    }

    public static void f(com.yy.hiyo.game.service.bean.teamgame.a r2, boolean r3, boolean r4) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r3 == false) goto L8;
        if (r4 == false) goto L7;
        int r5 = 1;
    L11:
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028013").p("mike_statu", "" + r5).p("gid", r2.getGameInfo().getGid()).p("mid", "" + r2.a()));
        return;
    L7:
        r5 = 2;
        goto L11
    L8:
        if (r4 == false) goto L10;
        r5 = 3;
        goto L11
    L10:
        r5 = 4;
        goto L11
    }
}
