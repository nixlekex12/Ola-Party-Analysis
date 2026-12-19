package com.yy.hiyo.component.publicscreen.transform;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.p1;
import com.yy.hiyo.channel.base.bean.MsgSection;
import com.yy.hiyo.channel.cbase.publicscreen.msg.OutsideGameInviteMsg;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.game.base.bean.GameInfo;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class j0 extends d {
    public j0() {
    }

    private void g(OutsideGameInviteMsg r11) {
        if (r11.calculateDelay(com.yy.hiyo.component.publicscreen.j.r0()) <= 0) goto L5;
        boolean r0 = true;
    L6:
        List<MsgSection> r1 = r11.getSections();
        if (r1 != null) goto L9;
    L25:
        com.yy.base.logger.m.d("OutsideGameInviteMsgTransform", "section empty!!!", new Object[0]);
    L26:
        r11.setValid(false);
        return;
    L9:
        if (r1.isEmpty() == true) goto L25;
        String r2 = r1.get(0).getContent();
        if (p1.G(r2) == true) goto L28;
        com.yy.base.logger.m.d("OutsideGameInviteMsgTransform", "content empty!!!", new Object[0]);
        goto L26
    L28:
        com.yy.base.logger.m.l("OutsideGameInviteMsgTransform", "invite msgId:%s, content: %s", new Object[]{r11.getMsgId(), r2});     // Catch: Exception -> L23
        JSONObject r6 = com.yy.base.utils.json.a.f(r2);     // Catch: Exception -> L23
        String r7 = r6.optString("game_id");     // Catch: Exception -> L23
        String r8 = r6.optString("invite_id");     // Catch: Exception -> L23
        int r9 = r6.optInt("template");     // Catch: Exception -> L23
        r11.setInviteId(r8);     // Catch: Exception -> L23
        r11.setGid(r7);     // Catch: Exception -> L23
        r11.setTemplate(r9);     // Catch: Exception -> L23
        GameInfo r10 = ((com.yy.hiyo.game.service.i) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r7);     // Catch: Exception -> L23
        r11.setGameInfo(r10);     // Catch: Exception -> L23
        if (r0 == true) goto L16;
    L18:
        boolean r3 = false;
    L19:
        r11.setUseful(r3);     // Catch: Exception -> L23
        if (r10 != null) goto L30;
        com.yy.base.logger.m.d("OutsideGameInviteMsgTransform", "game info:%s null, pkId:%s , pass the msg!!!", new Object[]{r7, r8});     // Catch: Exception -> L23
        r11.setValid(false);     // Catch: Exception -> L23
        return;
    L30:
        return;
    L16:
        if (com.yy.hiyo.channel.utils.a.a.contains(r11.getInviteId()) == true) goto L18;
        r3 = true;
    L23:
        com.yy.base.logger.m.d("OutsideGameInviteMsgTransform", "parse error!!!, msgId:%s, content:%s", new Object[]{r11.getMsgId(), r2});
        goto L26
    L5:
        r0 = false;
        goto L6
    }

    public OutsideGameInviteMsg f(String r1, BaseImMsg r2) {
        OutsideGameInviteMsg r3 = new OutsideGameInviteMsg(r2);
        g(r3);
        return r3;
    }
}
