package com.yy.hiyo.im.session.chatpanel;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.data.UserOnlineDBBean;
import com.yy.appbase.data.relation.Relation;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.env.l;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.hiyo.channel.base.bean.MyJoinChannelItem;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.im.session.model.ChannelEntranceSession;
import com.yy.hiyo.im.session.model.ChatSession;
import com.yy.hiyo.im.session.model.e;
import com.yy.hiyo.im.session.model.e0;
import com.yy.yylite.commonbase.hiido.i;

/* JADX INFO: loaded from: classes8.dex */
class c {
    private static String a() {
        String r0 = l.l();
        if (p1.E(r0) == true) goto L9;
        com.yy.hiyo.channel.base.l r1 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        if (r1 == null) goto L9;
        j r2 = r1.tm(r0);
        if (r2 == null) goto L9;
        return String.valueOf(r2.t3().d4());
    L9:
        return "";
    }

    public static void b(ChatSession r17) {
        byte r2 = 1;
        String r9 = "";
        String r10 = "1";
        if ((r17 instanceof e0) == false) goto L48;
        e0 r14 = (e0) r17;
        com.yy.hiyo.im.session.report.b.a.p(r17.getUid(), r17.E(), c(r14));
        UserOnlineDBBean r1 = r17.H();
        if (r1 != null) goto L7;
    L20:
        String r3 = "";
    L21:
        com.yy.hiyo.relation.base.a r13 = (com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class);
        if (r13 == null) goto L31;
        Relation r7 = r13.zE(r17.getUid()).getRelation();
        if (r7 != Relation.FOLLOW) goto L27;
        r9 = "2";
        goto L31
    L27:
        if (r7 != Relation.FRIEND) goto L29;
        r9 = "3";
        goto L31
    L29:
        r9 = "1";
    L31:
        if ((r17.q() instanceof ImMessageDBBean) == false) goto L33;
        boolean r8 = !r.f(((ImMessageDBBean) r17.q()).getTags());
    L34:
        com.yy.yylite.commonbase.hiido.a r4 = com.yy.yylite.commonbase.hiido.a.o().d("20023781").p("function_id", "message_show").p(RemoteMessageConst.MSGTYPE, "2");
        if (r17.N() == false) goto L37;
        String r5 = "1";
    L38:
        com.yy.yylite.commonbase.hiido.a r0 = r4.p("match_mark", r5).p("message_uit_amount_unread", String.valueOf(r17.E()));
        if (r14.P0() <= 0) goto L41;
        String r6 = "1";
    L42:
        com.yy.yylite.commonbase.hiido.a r11 = r0.p("is_include_no_action_strategy", r6).p("new_guide_strategy_type", String.valueOf(r14.N0())).p("single_status", r3).p("user_indentity", r9);
        if (r8 == true) goto L46;
        r10 = "2";
    L46:
        i.P(r11.p("match_mark", r10));
        return;
    L41:
        r6 = "0";
        goto L42
    L37:
        r5 = "2";
        goto L38
    L33:
        r8 = false;
        goto L34
    L7:
        if (r1.isOnline() == false) goto L20;
        if (r1.isInRoom() == false) goto L15;
        if ("radio_video".equals(r1.getChannelPlugin()) == false) goto L15;
        r3 = "3";
    L15:
        if (r1.isInRoom() == true) goto L17;
    L19:
        r3 = "1";
        goto L21
    L17:
        if ("radio_video".equals(r1.getChannelPlugin()) == false) goto L19;
        r3 = "2";
        goto L21
    L48:
        if ((r17 instanceof ChannelEntranceSession) == false) goto L89;
        e r12 = (e) r17.q();
        if (r12 == null) goto L90;
        MyJoinChannelItem r15 = r12.a();
        if (r15 != null) goto L54;
        return;
    L54:
        if (r15.source.equals("hago.game") == false) goto L57;
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "game_group_imtab_show").p("gameid", r15.indieGameId));
    L57:
        if (r15.source.equals("hago.channel") == false) goto L92;
        ChannelPluginData r16 = r15.mPluginData;
        if (r16 != null) goto L61;
        return;
    L61:
        if (r16.getPluginId().equals("base") == false) goto L94;
        String r18 = ((ChannelEntranceSession) r17).L0();
        r18.hashCode();
        switch(r18.hashCode()) {
            case -2128349150: goto L77;
            case -595039942: goto L74;
            case 3052376: goto L70;
            case 106437350: goto L66;
            default: goto L64;
        };
    L64:
        r2 = -1;
    L80:
        switch(r2) {
            case 0: goto L85;
            case 1: goto L84;
            case 2: goto L83;
            case 3: goto L82;
            default: goto L86;
        };
    L82:
        r9 = "party";
        goto L86
    L83:
        r9 = "voice chat";
        goto L86
    L84:
        r9 = "draw&guess";
        goto L86
    L85:
        r9 = "ludo";
    L86:
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023781").p("function_id", "message_show").p(RemoteMessageConst.MSGTYPE, "1").p("im_expose_type", r9).p("message_uit_amount_unread", String.valueOf(r17.E())).p("identity", a()));
        return;
    L66:
        if (r18.equals("party") == false) goto L64;
        r2 = 3;
        goto L80
    L70:
        if (r18.equals("chat") == false) goto L64;
        r2 = 2;
        goto L80
    L74:
        if (r18.equals("nihuawocai_yn") == true) goto L80;
    L77:
        if (r18.equals("ludoyuyinfang") == false) goto L64;
        r2 = 0;
        goto L80
    L94:
        return;
    L92:
        return;
    L90:
        return;
    }

    private static int c(e0 r3) {
        int r0 = r3.P0();
        if (r0 > 0) goto L14;
        int r4 = r3.N0();
        if (r4 != 1) goto L7;
        return 4;
    L7:
        if (r4 == 2) goto L11;
        if (r4 != 3) goto L17;
        return 3;
    L17:
        return r0;
    L11:
        return 5;
    L14:
        return r0;
    }

    public static void d(e0 r9) {
        boolean r0 = false;
        r9.W0(0);
        com.yy.hiyo.im.session.report.b.a.o(r9.getUid(), r9.E(), c(r9));
        UserOnlineDBBean r1 = r9.H();
        String r2 = "3";
        String r4 = "1";
        if (r1 != null) goto L5;
    L18:
        String r3 = "";
    L19:
        com.yy.hiyo.relation.base.a r6 = (com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class);
        if (r6 == null) goto L28;
        Relation r5 = r6.zE(r9.getUid()).getRelation();
        if (r5 != Relation.FOLLOW) goto L25;
        r2 = "2";
    L30:
        if ((r9.q() instanceof ImMessageDBBean) == false) goto L32;
        r0 = !r.f(r9.q().getTags());
    L32:
        com.yy.yylite.commonbase.hiido.a r7 = com.yy.yylite.commonbase.hiido.a.o().d("20023781").p("function_id", "message_click").p(RemoteMessageConst.MSGTYPE, "2").p("message_uit_amount_unread", String.valueOf(r9.E()));
        if (r9.P0() <= 0) goto L35;
        String r8 = "1";
    L36:
        com.yy.yylite.commonbase.hiido.a r10 = r7.p("is_include_no_action_strategy", r8).p("new_guide_strategy_type", String.valueOf(r9.N0())).p("single_status", r3).p("user_indentity", r2).p("click_part", "2");
        if (r0 == true) goto L40;
        r4 = "2";
    L40:
        i.P(r10.p("match_mark", r4).p("identity", a()));
        return;
    L35:
        r8 = "0";
        goto L36
    L25:
        if (r5 == Relation.FRIEND) goto L30;
        r2 = "1";
        goto L30
    L28:
        r2 = "";
        goto L30
    L5:
        if (r1.isOnline() == false) goto L18;
        if (r1.isInRoom() == false) goto L13;
        if ("radio_video".equals(r1.getChannelPlugin()) == false) goto L13;
        r3 = "3";
    L13:
        if (r1.isInRoom() == true) goto L15;
    L17:
        r3 = "1";
        goto L19
    L15:
        if ("radio_video".equals(r1.getChannelPlugin()) == false) goto L17;
        r3 = "2";
        goto L19
    }
}
