package com.yy.hiyo.component.publicscreen.transform;

import com.live.party.R;
import com.yy.hiyo.channel.base.bean.MsgSection;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.RobotMentionAllMsg;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class p0 extends d {
    public p0() {
    }

    private final void g(String r8, RobotMentionAllMsg r9) {
        List<MsgSection> r1 = r9.getSections();
        if (r1 != null) goto L5;
        return;
    L5:
        if ((!r1.isEmpty()) == true) goto L17;
        return;
    L17:
        Iterator<MsgSection> r2 = r1.iterator();     // Catch: JSONException -> L14
    L9:
        if (r2.hasNext() == false) goto L26;
        String r4 = r2.next().getContent();     // Catch: JSONException -> L14
        com.yy.base.logger.m.l("RobotMentionAllMsgTransform", "hide sys msg content:%s", new Object[]{r4});     // Catch: JSONException -> L14
        JSONObject r5 = com.yy.base.utils.json.a.f(r4);     // Catch: JSONException -> L14
        r9.text = r5.optString("text", "");     // Catch: JSONException -> L14
        r9.photoURL = r5.optString("photoURL", "");     // Catch: JSONException -> L14
        r9.insId = r5.optString("insId", "");     // Catch: JSONException -> L14
        r9.setAtMeMsg(true);     // Catch: JSONException -> L14
        r9.mentionNickName = com.yy.base.utils.x0.k(R.string.summary_channel_voice_chat_free);     // Catch: JSONException -> L14
        JSONObject r6 = r5.optJSONObject("robotIns");     // Catch: JSONException -> L14
        if (r6 == null) goto L9;
        com.yy.hiyo.channel.base.bean.r r7 = r9.mChannelRobotInfo;     // Catch: JSONException -> L14
        r7.c = r6.optString("Name", "");     // Catch: JSONException -> L14
        r7.g = r6.optString("InsID", "");     // Catch: JSONException -> L14
        r7.b = r6.optString("TType", "");     // Catch: JSONException -> L14
        r7.d = r6.optString("Desc", "");     // Catch: JSONException -> L14
        r7.e = r6.optString("Avatar", "");     // Catch: JSONException -> L14
        r7.h = r6.optString("Owner", "");     // Catch: JSONException -> L14
        r7.k = r6.optInt("Status", 0);     // Catch: JSONException -> L14
        r7.j = r6.optString("Cid", "");     // Catch: JSONException -> L14
        r7.a = r6.optString("Tid", "");     // Catch: JSONException -> L14
        goto L9
    L26:
        return;
    L14:
        e = move-exception;
        e.printStackTrace();
        com.yy.base.logger.m.d("RobotMentionAllMsgTransform", "parse hide msg exception!!!content", new Object[0]);
    }

    @NotNull
    public BaseImMsg f(@Nullable String r2, @Nullable BaseImMsg r3) {
        RobotMentionAllMsg r0 = new RobotMentionAllMsg(r3);
        g(r2, r0);
        return r0;
    }
}
