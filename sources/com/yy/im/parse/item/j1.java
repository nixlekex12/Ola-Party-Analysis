package com.yy.im.parse.item;

import android.os.Bundle;
import android.os.Message;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.live.party.R;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class j1 extends com.yy.im.parse.a {
    private com.yy.im.parse.b a;

    public j1(com.yy.im.parse.b r1) {
        this.a = r1;
    }

    @Override // com.yy.im.parse.a
    @Nullable
    public com.yy.hiyo.im.base.data.f a(com.yy.hiyo.im.base.o r15) {
        Pair<JSONObject, JSONObject> r0 = com.yy.hiyo.im.p.c(r15);
        JSONObject r1 = (JSONObject) r0.first;
        JSONObject r2 = (JSONObject) r0.second;
        com.yy.hiyo.im.base.data.f r3 = com.yy.hiyo.im.base.data.f.F();
        JSONObject r4 = r1.optJSONObject("vchat");
        JSONObject r5 = r1.optJSONObject("family");
        if (r4 == null) goto L25;
        String r6 = "10";
        if (com.yy.base.utils.p1.G(r15.h()) == true) goto L26;
    L11:
        com.yy.hiyo.im.base.data.f r7 = r3.k(com.yy.base.utils.x0.k(R.string.tips_channel_invite_im_content)).j(r15.l()).z0(r15.l()).y0(false).D(com.yy.base.utils.p1.P(r15.m())).B0(r15.n()).E(30).K0(r15.b()).t0(r4.optString("roomid")).s(r4.optString("img_url")).f0(r4.optString("packet_id")).u0(r4.optString("room_title")).s0(r4.optString("owner_avatar")).v0(r4.optString("room_token"));
        String r10 = "";
        if (r5 == null) goto L14;
        String r11 = r5.optString("inviteUrl", "");
    L15:
        r7.g0(r11);
        this.a.c(r15, com.yy.base.utils.x0.k(R.string.tips_channel_invite_toast), "", r6);
        if (com.yy.base.g.t == false) goto L25;
        Message r8 = Message.obtain();
        r8.what = com.yy.framework.core.d.VOICE_ROOM_INVITE_TOAST;
        Bundle r12 = new Bundle();
        r12.putString("roomId", r4.optString("roomid"));
        r12.putLong("fromUid", r15.b());
        if (r4.has("room_token") == false) goto L20;
        String r16 = r4.optString("room_token");
    L21:
        r12.putString("roomPwdToken", r16);
        r12.putString("source", String.valueOf(r1.optInt("source")));
        r12.putString("push_source", r6);
        if (r5 == null) goto L24;
        r10 = r5.optString("inviteUrl", "");
    L24:
        r12.putString("inviteUrl", r10);
        r8.obj = r12;
        com.yy.framework.core.v.r().v(r8);
        goto L25
    L20:
        r16 = "";
        goto L21
    L14:
        r11 = "";
        goto L15
    L26:
        JSONObject r9 = com.yy.base.utils.json.a.f(r15.h());     // Catch: JSONException -> L10
        if (com.yy.base.utils.p1.G(r9.optString("push_source")) == false) goto L11;
        r6 = r9.optString("push_source");     // Catch: JSONException -> L10
    L10:
        com.yy.base.logger.m.d("IImMsgParse", "parse push payload error", new Object[0]);
    L25:
        return r3;
    }
}
