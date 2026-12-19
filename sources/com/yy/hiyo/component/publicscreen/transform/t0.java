package com.yy.hiyo.component.publicscreen.transform;

import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import biz.IMSecType;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.p1;
import com.yy.hiyo.channel.base.bean.MsgSection;
import com.yy.hiyo.channel.cbase.publicscreen.msg.PureTextMsg;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.game.base.bean.GameInfo;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class t0 extends d {
    public t0() {
    }

    private String f(String r3, int r4) {
        if (ServiceManagerProxy.d().U(com.yy.hiyo.game.service.i.class) == null) goto L5;
        GameInfo r0 = ((com.yy.hiyo.game.service.i) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r3);
    L6:
        if (r0 == null) goto L9;
        return r0.getGname();
    L9:
        if (r3.startsWith("P_") == true) goto L13;
        if (r4 == 10) goto L13;
        return r3;
    L13:
        return com.yy.base.utils.x0.k(R.string.title_voice_mode);
    L5:
        r0 = null;
        goto L6
    }

    private final void h(PureTextMsg r13) {
        if (com.yy.base.utils.r.f(r13.getSections()) == true) goto L5;
        MsgSection r0 = r13.getSections().get(0);
    L6:
        if (r0 == null) goto L37;
        int r2 = r0.getType();
        String r1 = r0.getContent();
        com.yy.base.logger.m.l("RoomPluginMsgTransform", "type:%d, content:%s", new Object[]{Integer.valueOf(r2), r1});
        if (p1.G(r1) == true) goto L35;
        com.yy.base.logger.m.d("RoomPluginMsgTransform", "session empty!!!", new Object[0]);
        return;
    L35:
        JSONObject r3 = com.yy.base.utils.json.a.f(r1);     // Catch: JSONException -> L31
        String r6 = "";
        IMSecType r7 = IMSecType.IST_OPEN_VOICE_CHAT;     // Catch: JSONException -> L31
        if (r2 != r7.getValue()) goto L14;
        boolean r4 = r3.optBoolean("open");     // Catch: JSONException -> L31
        r6 = com.yy.base.utils.x0.k(R.string.title_voice_call);     // Catch: JSONException -> L31
    L20:
        if (r4 == false) goto L22;
        int r8 = R.string.tips_turn_on;
    L23:
        CharSequence r9 = com.yy.base.utils.x0.l(r8, new Object[]{r6});     // Catch: JSONException -> L31
        if (r4 == true) goto L26;
    L28:
        r13.setSessionTips(r9);     // Catch: JSONException -> L31
    L29:
        SpannableString r5 = new SpannableString(r9);     // Catch: JSONException -> L31
        r5.setSpan(new ForegroundColorSpan(com.yy.hiyo.component.publicscreen.e0.a.a()), 0, r5.length(), 17);     // Catch: JSONException -> L31
        r13.setMsgText(r5);     // Catch: JSONException -> L31
        return;
    L26:
        if (r2 == r7.getValue()) goto L28;
        SpannableString r10 = new SpannableString("[" + r6 + "]");     // Catch: JSONException -> L31
        r10.setSpan(new ForegroundColorSpan(com.yy.base.utils.i.e("#EA7F07")), 0, r10.length(), 17);     // Catch: JSONException -> L31
        r13.setSessionTips(r10);     // Catch: JSONException -> L31
        goto L29
    L22:
        r8 = R.string.tips_turn_off;
        goto L23
    L14:
        if (r2 != IMSecType.IST_OPEN_VOICE_GAME.getValue()) goto L17;
        r6 = f(r3.optString("pid"), r3.optInt("type", -1));     // Catch: JSONException -> L31
        r4 = true;
        goto L20
    L17:
        if (r2 != IMSecType.IST_CLOSE_VOICE_GAME.getValue()) goto L19;
        r6 = f(r3.optString("pid"), r3.optInt("type", -1));     // Catch: JSONException -> L31
    L19:
        r4 = false;
    L31:
        e = move-exception;
        e.printStackTrace();
        com.yy.base.logger.m.d("RoomPluginMsgTransform", "ESTOpenVoiceChat session parse error:%s", new Object[]{r1});
        return;
    L37:
        return;
    L5:
        r0 = null;
        goto L6
    }

    public BaseImMsg g(String r1, BaseImMsg r2) {
        PureTextMsg r3 = new PureTextMsg(r2);
        h(r3);
        return r3;
    }
}
