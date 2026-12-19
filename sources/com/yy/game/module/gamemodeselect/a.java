package com.yy.game.module.gamemodeselect;

import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.gamemode.GameModeInfo;
import com.yy.yylite.commonbase.hiido.i;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    public static void a(GameInfo r3, int r4) {
        if (r3 != null) goto L4;
        return;
    L4:
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028011").p("function_id", "click_close").p("gid", r3.getGid()).p("referer", d(r4)));
    }

    public static void b(GameInfo r3, GameModeInfo r4, int r5) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r4 != null) goto L6;
        return;
    L6:
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028011").p("function_id", "click_mode").p("gid", r3.getGid()).p("referer", d(r5)).p("mid", "" + r4.getId()));
    }

    public static void c(GameInfo r3, int r4) {
        if (r3 != null) goto L4;
        return;
    L4:
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028011").p("function_id", "show").p("gid", r3.getGid()).p("referer", d(r4)));
    }

    private static String d(int r1) {
        if (r1 != 1) goto L7;
        return "homepage";
    L7:
        if (r1 != 2) goto L11;
        return "mid_page";
    L11:
        if (r1 != 3) goto L14;
        return "im";
    L14:
        return null;
    }
}
