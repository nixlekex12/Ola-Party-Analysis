package com.yy.hiyo.component.publicscreen.transform;

import biz.IMSecType;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.utils.p1;
import com.yy.hiyo.channel.base.bean.MsgSection;
import com.yy.hiyo.channel.cbase.publicscreen.msg.ImageMsg;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class a0 extends d {
    public a0() {
    }

    private void g(String r6, ImageMsg r7) {
        List<MsgSection> r8 = r7.getSections();
        if (r8 != null) goto L5;
        return;
    L5:
        if (r8.isEmpty() == false) goto L21;
        return;
    L21:
        Iterator<MsgSection> r9 = r8.iterator();     // Catch: Exception -> L18
    L9:
        if (r9.hasNext() == false) goto L29;
        MsgSection r1 = r9.next();     // Catch: Exception -> L18
        if (r1.getType() != IMSecType.IST_IMAGE.getValue()) goto L9;
        r7.setImageUrl(r1.getContent());     // Catch: Exception -> L18
        String r10 = r1.getExtention();     // Catch: Exception -> L18
        if (p1.G(r10) == false) goto L16;
        JSONObject r11 = com.yy.base.utils.json.a.f(r10);     // Catch: Exception -> L18
        int r2 = r11.optInt("width");     // Catch: Exception -> L18
        int r3 = r11.optInt("high");     // Catch: Exception -> L18
        int r4 = r11.optInt(RemoteMessageConst.FROM);     // Catch: Exception -> L18
        String r5 = r11.optString("nanoUrl");     // Catch: Exception -> L18
        r7.setWidth(r2);     // Catch: Exception -> L18
        r7.setHigh(r3);     // Catch: Exception -> L18
        r7.setUrlFrom(r4);     // Catch: Exception -> L18
        r7.setNanoUrl(r5);     // Catch: Exception -> L18
        r7.setScale(com.yy.hiyo.component.publicscreen.j.q0(r2, r3));     // Catch: Exception -> L18
        r7.setEmojiType(r11.optInt("emoji_type", 0));     // Catch: Exception -> L18
        Object r12 = new Object();     // Catch: Exception -> L18
    L15:
        r7.setDataChange(r12);     // Catch: Exception -> L18
        return;
    L16:
        r12 = new Object();     // Catch: Exception -> L18
        goto L15
    L29:
        return;
    L18:
        e = move-exception;
        com.yy.base.logger.m.d("ImageMsgTransform", "ImageMsgTransform !!!" + e, new Object[0]);
        r7.setDataChange(new Object());
    }

    public ImageMsg f(String r2, BaseImMsg r3) {
        ImageMsg r0 = new ImageMsg(r3);
        g(r2, r0);
        return r0;
    }
}
