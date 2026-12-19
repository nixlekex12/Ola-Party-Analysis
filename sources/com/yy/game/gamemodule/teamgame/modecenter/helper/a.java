package com.yy.game.gamemodule.teamgame.modecenter.helper;

import com.google.gson.h;
import com.google.gson.m;
import com.yy.game.gamemodule.teamgame.modecenter.b;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.gamemode.GameModeInfo;
import com.yy.yylite.commonbase.hiido.i;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    private static String a(List<com.yy.appbase.kvo.a> r17) {
        h r0 = new h();
        if (r17 == null) goto L50;
        if (r17.isEmpty() == true) goto L50;
        Iterator<com.yy.appbase.kvo.a> r1 = r17.iterator();
        int r3 = 0;
        int r4 = 0;
        int r5 = 0;
        int r6 = 0;
        int r7 = 0;
        int r8 = 0;
        int r9 = 0;
        int r10 = 0;
    L8:
        if (r1.hasNext() == false) goto L30;
        com.yy.appbase.kvo.a r11 = r1.next();
        long r12 = r11.h();
        boolean r13 = r11.m();
        if (r12 == 0) goto L11;
        if (r12 == 1) goto L16;
        if (r12 == 2) goto L21;
        if (r12 != 3) goto L8;
        if (r13 == true) goto L27;
        r9 = r9 + 1;
        goto L8
    L27:
        r10 = r10 + 1;
        goto L8
    L21:
        if (r13 == true) goto L22;
        r8 = r8 + 1;
        goto L8
    L22:
        r7 = r7 + 1;
        goto L8
    L16:
        if (r13 == true) goto L17;
        r6 = r6 + 1;
        goto L8
    L17:
        r5 = r5 + 1;
        goto L8
    L11:
        if (r13 == true) goto L12;
        r4 = r4 + 1;
        goto L8
    L12:
        r3 = r3 + 1;
        goto L8
    L30:
        if (r3 <= 0) goto L32;
        m r15 = new m();
        r15.o("friend_type", "facebook");
        r15.n("friends_num", Integer.valueOf(r3));
        r15.n("online_flag", 1);
        r0.l(r15);
    L32:
        if (r4 <= 0) goto L35;
        m r14 = new m();
        r14.o("friend_type", "facebook");
        r14.n("friends_num", Integer.valueOf(r4));
        r14.n("online_flag", 0);
        r0.l(r14);
    L35:
        if (r5 <= 0) goto L37;
        m r16 = new m();
        r16.o("friend_type", "contact");
        r16.n("friends_num", Integer.valueOf(r5));
        r16.n("online_flag", 1);
        r0.l(r16);
    L37:
        if (r6 <= 0) goto L40;
        m r18 = new m();
        r18.o("friend_type", "contact");
        r18.n("friends_num", Integer.valueOf(r6));
        r18.n("online_flag", 0);
        r0.l(r18);
    L40:
        if (r7 <= 0) goto L42;
        m r19 = new m();
        r19.o("friend_type", "nearby");
        r19.n("friends_num", Integer.valueOf(r7));
        r19.n("online_flag", 1);
        r0.l(r19);
    L42:
        if (r8 <= 0) goto L45;
        m r20 = new m();
        r20.o("friend_type", "nearby");
        r20.n("friends_num", Integer.valueOf(r8));
        r20.n("online_flag", 0);
        r0.l(r20);
    L45:
        if (r10 <= 0) goto L47;
        m r21 = new m();
        r21.o("friend_type", "hago");
        r21.n("friends_num", Integer.valueOf(r10));
        r21.n("online_flag", 1);
        r0.l(r21);
    L47:
        if (r9 <= 0) goto L50;
        m r22 = new m();
        r22.o("friend_type", "hago");
        r22.n("friends_num", Integer.valueOf(r9));
        r22.n("online_flag", 0);
        r0.l(r22);
    L50:
        return r0.toString();
    }

    public static void b(b r4, List<com.yy.appbase.kvo.a> r5) {
        if (r4 != null) goto L4;
        return;
    L4:
        GameInfo r0 = r4.getGameInfo();
        if (r0 != null) goto L7;
        return;
    L7:
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20025731").p("function_id", "creat_team").p("gid", r0.getGid()).p("page_id", "middle_page").p("friend_info", a(r5)).p("page_source", String.valueOf(r4.getFrom().getId())));
    }

    public static void c(b r4, GameModeInfo r5, List<com.yy.appbase.kvo.a> r6) {
        if (r4 != null) goto L4;
        return;
    L4:
        GameInfo r0 = r4.getGameInfo();
        if (r0 != null) goto L7;
        return;
    L7:
        if (r5 != null) goto L9;
        return;
    L9:
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20025731").p("function_id", "mode_click").p("gid", r0.getGid()).p("mid", "" + r5.getId()).p("page_id", "middle_page").p("friend_info", a(r6)).p("page_source", String.valueOf(r4.getFrom().getId())));
    }
}
