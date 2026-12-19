package com.yy.hiyo.component.publicscreen.transform;

import com.yy.base.utils.p1;
import com.yy.hiyo.channel.base.bean.MsgSection;
import com.yy.hiyo.channel.cbase.publicscreen.msg.GameInviteCancelMsg;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class s extends d {
    public s() {
    }

    private void g(GameInviteCancelMsg r8) {
        List<MsgSection> r0 = r8.getSections();
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isEmpty() == true) goto L18;
        MsgSection r1 = r0.get(0);
        if (r1 == null) goto L19;
        String r2 = r1.getContent();
        com.yy.base.logger.m.l("GameInviteCancelMsgTran", "invite cancel msg content:%s", new Object[]{r2});
        if (p1.G(r2) == false) goto L20;
        JSONObject r3 = com.yy.base.utils.json.a.f(r2);     // Catch: JSONException -> L12
        String r5 = r3.optString("invite_id");     // Catch: JSONException -> L12
        r8.setCancelType(r3.optInt("type", 0));     // Catch: JSONException -> L12
        r8.setPkId(r5);     // Catch: JSONException -> L12
        return;
    L12:
        e = move-exception;
        e.printStackTrace();
        com.yy.base.logger.m.d("GameInviteCancelMsgTran", "invite cancel msg parse error!!!content:%s", new Object[]{r2});
        return;
    L20:
        return;
    L19:
        return;
    }

    public GameInviteCancelMsg f(String r1, BaseImMsg r2) {
        GameInviteCancelMsg r3 = new GameInviteCancelMsg(r2);
        g(r3);
        return r3;
    }
}
