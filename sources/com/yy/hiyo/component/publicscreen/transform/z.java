package com.yy.hiyo.component.publicscreen.transform;

import biz.IMSecType;
import com.yy.base.utils.p1;
import com.yy.hiyo.channel.base.bean.MsgSection;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.channel.publicscreen.HideMsg;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class z extends d {
    public z() {
    }

    private void g(String r10, HideMsg r11) {
        if (com.yy.hiyo.channel.component.textgroup.a.a(r11.getFlags(), 2) == false) goto L24;
        List<MsgSection> r12 = r11.getSections();
        if (r12 != null) goto L7;
        return;
    L7:
        if (r12.isEmpty() == true) goto L37;
        Iterator<MsgSection> r13 = r12.iterator();
    L10:
        if (r13.hasNext() == false) goto L38;
        MsgSection r0 = r13.next();
        if (r0.getType() != IMSecType.IST_WITHDRAW.getValue()) goto L13;
        String r1 = r0.getContent();
        com.yy.base.logger.m.l("HideMsgTransform", "hide sys msg content:%s", new Object[]{r1});
        JSONObject r2 = com.yy.base.utils.json.a.f(r1);     // Catch: JSONException -> L22
        String r5 = r2.optString("sid");     // Catch: JSONException -> L22
        String r6 = r2.optString("msgid");     // Catch: JSONException -> L22
        int r3 = r2.optInt("wtype", 0);     // Catch: JSONException -> L22
        if (p1.G(r5) == false) goto L10;
        if (p1.G(r6) == false) goto L10;
        r11.getHideMsgConfigs().add(new com.yy.hiyo.channel.publicscreen.a(r5, r6, r3));     // Catch: JSONException -> L22
    L22:
        e = move-exception;
        e.printStackTrace();
        com.yy.base.logger.m.d("HideMsgTransform", "parse hide msg exception!!!content:%s", new Object[]{r1});
        goto L10
    L13:
        com.yy.base.logger.m.l("HideMsgTransform", "type is not withdraw!!!", new Object[0]);
        return;
    L38:
        return;
    L37:
        return;
    }

    public HideMsg f(String r2, BaseImMsg r3) {
        HideMsg r0 = new HideMsg(r3);
        g(r2, r0);
        return r0;
    }
}
