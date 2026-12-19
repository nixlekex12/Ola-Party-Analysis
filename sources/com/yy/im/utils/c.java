package com.yy.im.utils;

import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.yylite.commonbase.hiido.i;

/* JADX INFO: loaded from: classes9.dex */
public class c {
    public static void a(GameInfo r2, String r3, long r4, String r6) {
        com.yy.yylite.commonbase.hiido.a r5 = com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", r3).p("act_uid", String.valueOf(r4));
        if (r2 == null) goto L5;
        r5.p("gid", r2.getGid());
    L5:
        if (r6 == null) goto L7;
        r5.p("room_id", r6);
    L7:
        i.O(r5);
    }
}
