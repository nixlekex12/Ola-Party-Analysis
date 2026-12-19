package com.yy.game.gamemodule.simplegame;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.yylite.commonbase.hiido.i;

/* JADX INFO: loaded from: classes5.dex */
public final class d {
    public static void a(String r3, int r4) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023773").p("is_exit", "1").p("game_type", String.valueOf(r4)).p("gid", r3));
    }

    public static void b(String r3, int r4) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023773").p("function_id", "load").p("gid", r3).p("game_type", String.valueOf(r4)));
    }

    public static void c(String r3) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023773").p("function_id", "load_fail").p("gid", r3));
    }

    public static void d(String r3) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023773").p("function_id", "load_success").p("gid", r3));
    }

    public static void e(String r3) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023777").p("function_id", "show").p("act_uid", "0").p("roomid", "0").p("gid", r3));
    }

    public static void f(String r2, long r3) {
        String r4 = String.valueOf(System.currentTimeMillis() - r3);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20024421").p("gid", r2).p("game_time", r4).p("function_id", "finish_game"));
    }

    public static void g(String r3) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20024421").p("function_id", "finish_game").p("gid", r3));
    }

    public static void h(String r2, long r3) {
        String r4 = String.valueOf(System.currentTimeMillis() - r3);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20025735").p("gid", r2).p("game_time", r4));
    }

    public static void i(String r2, long r3) {
        com.yy.yylite.commonbase.hiido.a r4 = com.yy.yylite.commonbase.hiido.a.o().d("20024337").p("gid", r2).p("game_time", String.valueOf(Math.abs(System.currentTimeMillis() - r3)));
        if (ServiceManagerProxy.d() != null) goto L5;
        String r5 = null;
    L6:
        i.O(r4.p("token", r5));
        return;
    L5:
        r5 = ((com.yy.hiyo.game.service.i) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.i.class)).getAlgorithmTokenUrlencode();
        goto L6
    }

    public static void j(String r2, String r3, String r4, long r5) {
        String r6 = String.valueOf(System.currentTimeMillis() - r5);
        com.yy.yylite.commonbase.hiido.a r7 = com.yy.yylite.commonbase.hiido.a.o().d("20024337").p("room_id", r4).p("game_time", r6).p("function_id", "game_finish").p("gid", r2).p("page_id", "2");
        if (ServiceManagerProxy.d() != null) goto L5;
        String r8 = null;
    L6:
        i.O(r7.p("token", r8));
        return;
    L5:
        r8 = ((com.yy.hiyo.game.service.i) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.i.class)).getAlgorithmTokenUrlencode();
        goto L6
    }

    public static void k(String r3, String r4) {
        com.yy.yylite.commonbase.hiido.a r5 = com.yy.yylite.commonbase.hiido.a.o().d("20024337").p("function_id", "game_start").p("gid", r3).p("room_id", r4);
        if (ServiceManagerProxy.d() != null) goto L5;
        String r6 = null;
    L6:
        i.O(r5.p("token", r6));
        return;
    L5:
        r6 = ((com.yy.hiyo.game.service.i) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.i.class)).getAlgorithmTokenUrlencode();
        goto L6
    }

    public static void l(String r2) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20025783").p("gid", r2).p("game_type", "2"));
    }
}
