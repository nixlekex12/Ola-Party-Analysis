package com.yy.hiyo.component.publicscreen.transform;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.p1;
import com.yy.hiyo.channel.base.bean.MsgSection;
import com.yy.hiyo.channel.cbase.publicscreen.msg.GameInviteMsg;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.game.base.bean.GameInfo;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class t extends d {
    public t() {
    }

    private void g(GameInviteMsg r14) {
        long r0 = r14.getTs();
        long r2 = (com.yy.hiyo.component.publicscreen.j.r0() / 1000) - r0;
        boolean r1 = true;
        com.yy.base.logger.m.l("InviteMsgTransform", "game invite msg, msgId:%s, ts:%d, distance:%d", new Object[]{r14.getMsgId(), Long.valueOf(r0), Long.valueOf(r2)});
        if (r2 < 30) goto L5;
        r14.getGameInviteState().setState(4);
        boolean r3 = true;
    L6:
        List<MsgSection> r4 = r14.getSections();
        if (r4 != null) goto L9;
    L29:
        com.yy.base.logger.m.d("InviteMsgTransform", "section empty!!!", new Object[0]);
    L30:
        r14.setValid(false);
    L31:
        if (r3 == true) goto L35;
        r14.getGameInviteState().setState(4);
        return;
    L35:
        return;
    L9:
        if (r4.isEmpty() == true) goto L29;
        String r5 = r4.get(0).getContent();
        if (p1.G(r5) == true) goto L34;
        com.yy.base.logger.m.d("InviteMsgTransform", "content empty!!!", new Object[0]);
        goto L30
    L34:
        com.yy.base.logger.m.l("InviteMsgTransform", "invite msgId:%s, msg:%s", new Object[]{r14.getMsgId(), r14});     // Catch: Exception -> L27
        JSONObject r8 = com.yy.base.utils.json.a.f(r5);     // Catch: Exception -> L27
        String r9 = r8.optString("game_id");     // Catch: Exception -> L27
        String r10 = r8.optString("invite_id");     // Catch: Exception -> L27
        r14.setPkId(r10);     // Catch: Exception -> L27
        r14.getGameInviteState().setGameId(r9);     // Catch: Exception -> L27
        GameInfo r11 = ((com.yy.hiyo.game.service.i) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r9);     // Catch: Exception -> L27
        if (r11 != null) goto L15;
        com.yy.base.logger.m.d("InviteMsgTransform", "game info:%s null, pkId:%s , pass the msg!!!", new Object[]{r9, r10});     // Catch: Exception -> L27
        r14.setValid(false);     // Catch: Exception -> L27
    L15:
        r14.getGameInviteState().setGameInfo(r11);     // Catch: Exception -> L27
        if (r3 == false) goto L18;
        r1 = r3;
    L26:
        r3 = r1;
        goto L31
    L18:
        if (r14.getFrom() != com.yy.appbase.account.b.n()) goto L20;
        boolean r12 = true;
    L21:
        if (r12 == false) goto L23;
        r14.getGameInviteState().setState(3);     // Catch: Exception -> L27
        goto L26
    L23:
        r14.getGameInviteState().setState(1);     // Catch: Exception -> L27
        goto L26
    L20:
        r12 = false;
    L27:
        com.yy.base.logger.m.d("InviteMsgTransform", "parse error!!!, msgId:%s, content:%s", new Object[]{r14.getMsgId(), r5});
        goto L30
    L5:
        r14.getGameInviteState().setCountDown(30 - ((int) r2));
        r3 = false;
        goto L6
    }

    public GameInviteMsg f(String r1, BaseImMsg r2) {
        GameInviteMsg r3 = new GameInviteMsg(r2);
        g(r3);
        return r3;
    }
}
