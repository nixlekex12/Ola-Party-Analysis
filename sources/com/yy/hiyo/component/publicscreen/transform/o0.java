package com.yy.hiyo.component.publicscreen.transform;

import com.yy.hiyo.channel.base.bean.MsgSection;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.RobotAtMsg;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class o0 extends d {
    public o0() {
    }

    private final void g(String r9, RobotAtMsg r10) {
        List<MsgSection> r2 = r10.getSections();
        if (r2 != null) goto L5;
        return;
    L5:
        if ((!r2.isEmpty()) == true) goto L17;
        return;
    L17:
        Iterator<MsgSection> r3 = r2.iterator();     // Catch: JSONException -> L14
    L9:
        if (r3.hasNext() == false) goto L26;
        String r5 = r3.next().getContent();     // Catch: JSONException -> L14
        com.yy.base.logger.m.l("RobotSystemMsgTransform", "hide sys msg content:%s", new Object[]{r5});     // Catch: JSONException -> L14
        JSONObject r6 = com.yy.base.utils.json.a.f(r5).optJSONObject("robotIns");     // Catch: JSONException -> L14
        if (r6 == null) goto L9;
        com.yy.hiyo.channel.base.bean.r r7 = r10.mChannelRobotInfo;     // Catch: JSONException -> L14
        r7.c = r6.optString("Name", "");     // Catch: JSONException -> L14
        r7.g = r6.optString("InsID", "");     // Catch: JSONException -> L14
        r7.b = r6.optString("TType", "");     // Catch: JSONException -> L14
        r7.d = r6.optString("Desc", "");     // Catch: JSONException -> L14
        r7.e = r6.optString("Avatar", "");     // Catch: JSONException -> L14
        r7.h = r6.optString("Owner", "");     // Catch: JSONException -> L14
        r7.k = r6.optInt("Status", 0);     // Catch: JSONException -> L14
        r7.j = r6.optString("Cid", "");     // Catch: JSONException -> L14
        r7.a = r6.optString("Tid", "");     // Catch: JSONException -> L14
        r10.text = r6.optString("Desc", "");     // Catch: JSONException -> L14
        goto L9
    L26:
        return;
    L14:
        e = move-exception;
        e.printStackTrace();
        com.yy.base.logger.m.d("RobotSystemMsgTransform", "parse hide msg exception!!!content", new Object[0]);
    }

    @NotNull
    public BaseImMsg f(@Nullable String r2, @Nullable BaseImMsg r3) {
        RobotAtMsg r0 = new RobotAtMsg(r3);
        g(r2, r0);
        return r0;
    }
}
