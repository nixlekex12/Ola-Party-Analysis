package com.yy.hiyo.component.publicscreen.transform;

import com.yy.base.utils.p1;
import com.yy.hiyo.channel.base.bean.MsgSection;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.JoinChannelInviteMsg;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class c0 extends d {
    public c0() {
    }

    private void g(JoinChannelInviteMsg r4) {
        List<MsgSection> r0 = r4.getSections();
        if (com.yy.base.utils.r.f(r0) == false) goto L14;
        return;
    L14:
        JSONObject r1 = com.yy.base.utils.json.a.f(r0.get(0).getContent());     // Catch: JSONException -> L10
        String r2 = r1.optString("apply_id");     // Catch: JSONException -> L10
        if (p1.G(r2) == false) goto L8;
        com.yy.hiyo.channel.base.bean.n0 r3 = new com.yy.hiyo.channel.base.bean.n0();     // Catch: JSONException -> L10
        r3.a = r2;     // Catch: JSONException -> L10
        r3.c = r1.optString("reason");     // Catch: JSONException -> L10
        r4.setJoinApprove(r3);     // Catch: JSONException -> L10
    L13:
        return;
    L8:
        int r5 = r1.optInt("role");     // Catch: JSONException -> L10
        String r6 = r1.optString("set_id");     // Catch: JSONException -> L10
        r4.setRole(r5);     // Catch: JSONException -> L10
        r4.setSetId(r6);     // Catch: JSONException -> L10
    L10:
        e = move-exception;
        e.printStackTrace();
    }

    public BaseImMsg f(String r1, BaseImMsg r2) {
        JoinChannelInviteMsg r3 = new JoinChannelInviteMsg(r2);
        g(r3);
        return r3;
    }
}
