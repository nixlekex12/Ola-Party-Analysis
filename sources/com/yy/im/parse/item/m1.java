package com.yy.im.parse.item;

import android.os.Bundle;
import android.os.Message;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.huawei.hms.push.constant.RemoteMessageConst;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class m1 extends com.yy.im.parse.a {
    private com.yy.im.parse.b a;

    public m1(com.yy.im.parse.b r1) {
        this.a = r1;
    }

    @Override // com.yy.im.parse.a
    @Nullable
    public com.yy.hiyo.im.base.data.f a(com.yy.hiyo.im.base.o r24) {
        Pair<JSONObject, JSONObject> r0 = com.yy.hiyo.im.p.c(r24);
        JSONObject r4 = (JSONObject) r0.first;
        JSONObject r5 = (JSONObject) r0.second;
        com.yy.hiyo.im.base.data.f r6 = com.yy.hiyo.im.base.data.f.F();
        if (r4 == null) goto L30;
        JSONObject r8 = r4.optJSONObject("share");
        String r1 = com.yy.base.utils.json.a.f(r4.optString("payload")).optString("invitationCode");     // Catch: Exception -> L7
    L9:
        if (r8 == null) goto L30;
        String r2 = r8.optString(RemoteMessageConst.Notification.URL);
        String r10 = r8.optString("id");
        String r11 = r8.optString("type");
        String r12 = r8.optString("jump_url");
        String r13 = r8.optString("title");
        String r14 = r8.optString("subtitle");
        String r15 = r8.optString(RemoteMessageConst.Notification.CONTENT);
        String r9 = r8.optString("smallUrl");
        JSONObject r16 = r5;
        int r3 = r8.optInt("source", 0);
        boolean r7 = r8.optBoolean("is_circle");
        String r17 = r8.optString("plugin_id", "");
        boolean r18 = r8.optBoolean("is_multi_video");
        if (r18 == false) goto L13;
        int r19 = 63;
    L15:
        if (r18 == false) goto L17;
        boolean r20 = false;
    L18:
        com.yy.base.logger.m.l("IImMsgParse", "IImMsgParse isMultiVideo:" + r18, new Object[0]);
        r6.k(r15).r(r10).s(r2).y(r12).f0(r13).g0(r14).h0(r11).i0(r17).n0(r9).w(r20).t(r1).q(r3).j(r24.l()).z0(r24.l()).y0(false).D(com.yy.base.utils.p1.P(r24.m())).B0(r24.n()).l(1).K0(r24.b()).E(r19);
        int r21 = r8.optInt("pluginMode", -1);
        if (com.yy.base.g.t == true) goto L21;
    L31:
        if (r16 == null) goto L35;
        JSONObject r22 = r16;
        if (r22.has("set_id") == false) goto L35;
        r6.C0(r22.optString("set_id"));
    L35:
        this.a.a(r24, "1017", false);
        return r6;
    L21:
        if (r21 != 19) goto L31;
        String r23 = "10";
        if (com.yy.base.utils.p1.G(r24.h()) == true) goto L39;
    L29:
        String r25 = r8.optString("roomPwdToken");
        Message r26 = Message.obtain();
        r26.what = com.yy.framework.core.d.VOICE_ROOM_INVITE_TOAST;
        Bundle r110 = new Bundle();
        r110.putString("roomId", r10);
        r110.putLong("fromUid", r24.b());
        r110.putString("roomPwdToken", r25);
        r110.putString("source", String.valueOf(r4.optInt("source")));
        r110.putString("push_source", r23);
        r110.putString("room_source", "");
        r110.putString("inviteUrl", "");
        r110.putString("pluginId", r17);
        r110.putInt("pluginMode", r21);
        r110.putString("invitationCode", r1);
        r26.obj = r110;
        com.yy.framework.core.v.r().v(r26);
        goto L31
    L39:
        JSONObject r27 = com.yy.base.utils.json.a.f(r24.h());     // Catch: JSONException -> L28
        if (com.yy.base.utils.p1.G(r27.optString("push_source")) == false) goto L29;
        r23 = r27.optString("push_source");     // Catch: JSONException -> L28
    L28:
        com.yy.base.logger.m.d("IImMsgParse", "parse push payload error", new Object[0]);
        goto L29
    L17:
        r20 = r7;
        goto L18
    L13:
        r19 = 54;
    L7:
        e = move-exception;
        com.yy.base.logger.m.c("MsgInnerSmallShare", "get code: %s", e, new Object[]{r4.optString("payload")});
        r1 = "";
    L30:
        r16 = r5;
        goto L31
    }
}
