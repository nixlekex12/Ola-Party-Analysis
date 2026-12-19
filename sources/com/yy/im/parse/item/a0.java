package com.yy.im.parse.item;

import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class a0 extends com.yy.im.parse.a {
    private com.yy.im.parse.b a;

    public a0(com.yy.im.parse.b r1) {
        this.a = r1;
    }

    @Override // com.yy.im.parse.a
    @Nullable
    public com.yy.hiyo.im.base.data.f a(com.yy.hiyo.im.base.o r14) {
        JSONObject r0 = (JSONObject) com.yy.hiyo.im.p.c(r14).first;
        com.yy.hiyo.im.base.data.f r1 = com.yy.hiyo.im.base.data.f.F();
        JSONObject r2 = r0.optJSONObject("channel");
        if (r2 == null) goto L24;
        String r3 = r2.optString("text");
        String r4 = r2.optString("layer");
        if (TextUtils.isEmpty(r3) == false) goto L7;
        r3 = com.yy.base.utils.x0.k(R.string.tips_channel_invite_im_content);
    L7:
        r1.k(r3).j(r14.l()).z0(r14.l()).y0(false).D(com.yy.base.utils.p1.P(r14.m())).B0(r14.n()).E(35).K0(r14.b()).t0(r2.optString("roomid")).u0(r2.optString("room_title")).v0(r2.optString("room_token")).w0(r2.optString("room_source")).u(r2.optString("invited_id"));
        String r5 = "10";
        if (com.yy.base.utils.p1.G(r14.h()) == true) goto L25;
    L14:
        com.yy.im.parse.b r6 = this.a;
        if (TextUtils.isEmpty(r14.g()) == false) goto L17;
        String r8 = com.yy.base.utils.x0.k(R.string.tips_channel_invite_toast);
    L18:
        String r10 = "";
        r6.c(r14, r8, "", r5);
        if (com.yy.base.g.t == false) goto L24;
        Message r7 = Message.obtain();
        r7.what = com.yy.framework.core.d.CHANNEL_INVITE_TOAST;
        Bundle r9 = new Bundle();
        r9.putString("roomId", r2.optString("roomid"));
        r9.putLong("fromUid", r14.b());
        if (r2.has("room_token") == false) goto L23;
        r10 = r2.optString("room_token");
    L23:
        r9.putString("roomPwdToken", r10);
        r9.putString(RemoteMessageConst.Notification.CONTENT, r4);
        r9.putString("source", String.valueOf(r0.optInt("source")));
        r9.putString("push_source", r5);
        r7.obj = r9;
        com.yy.framework.core.v.r().v(r7);
        goto L24
    L17:
        r8 = r14.g();
        goto L18
    L25:
        JSONObject r11 = com.yy.base.utils.json.a.f(r14.h());     // Catch: JSONException -> L13
        if (com.yy.base.utils.p1.G(r11.optString("push_source")) == false) goto L14;
        r5 = r11.optString("push_source");     // Catch: JSONException -> L13
    L13:
        com.yy.base.logger.m.d("IImMsgParse", "parse push payload error", new Object[0]);
    L24:
        return r1;
    }
}
