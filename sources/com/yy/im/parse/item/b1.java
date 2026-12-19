package com.yy.im.parse.item;

import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.huawei.hms.push.constant.RemoteMessageConst;
import ikxd.msg.PushSourceType;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class b1 extends com.yy.im.parse.a {
    private com.yy.im.parse.b a;

    public b1(com.yy.im.parse.b r1) {
        this.a = r1;
    }

    @Override // com.yy.im.parse.a
    @Nullable
    public com.yy.hiyo.im.base.data.f a(com.yy.hiyo.im.base.o r15) {
        Pair<JSONObject, JSONObject> r2 = com.yy.hiyo.im.p.c(r15);
        Object r3 = r2.first;
        if (r3 == null) goto L5;
        JSONObject r4 = (JSONObject) r3;
    L6:
        JSONObject r5 = (JSONObject) r2.second;
        com.yy.hiyo.im.base.data.f r6 = com.yy.hiyo.im.base.data.f.F();
        JSONObject r7 = com.yy.base.utils.json.a.f(r4.optString("pic"));     // Catch: JSONException -> L29
        String r8 = r7.optString(RemoteMessageConst.Notification.URL);     // Catch: JSONException -> L29
        int r9 = r7.optInt("emoji_type", 0);     // Catch: JSONException -> L29
        if (r5 != null) goto L11;
        r6.k(r8).j(r15.l()).z0(r15.l()).y0(false).D(com.yy.base.utils.p1.P(r15.m())).B0(r15.n()).C(r9).l(2).o0(0).K0(r15.b());
    L13:
        if (TextUtils.isEmpty(r15.q()) == true) goto L18;
        if (com.yy.hiyo.im.n.a.k(r15.b()) == false) goto L18;
        com.yy.base.logger.m.l("IImMsgParse", "MsgInnerPic parse  add notifyExtensions", new Object[0]);
        r6.g0(r15.q());
    L18:
        if (com.yy.base.utils.r.e(r4.optString("post")) == true) goto L20;
        com.yy.im.parse.e.a(r6, r4.optString("post"));
    L20:
        String r10 = String.valueOf(PushSourceType.kPushSourceUserChat.getValue());
        if (com.yy.base.utils.p1.G(r15.h()) == true) goto L32;
    L27:
        this.a.c(r15, r15.g(), "", r10);
        return r6;
    L32:
        JSONObject r11 = com.yy.base.utils.json.a.f(r15.h());     // Catch: JSONException -> L26
        if (com.yy.base.utils.p1.G(r11.optString("push_source")) == false) goto L27;
        r10 = r11.optString("push_source");     // Catch: JSONException -> L26
    L26:
        com.yy.base.logger.m.d("IImMsgParse", "parse push payload error", new Object[0]);
        goto L27
    L11:
        String r12 = r5.optString("image_size");
        int r13 = r5.optInt(RemoteMessageConst.FROM);
        String r14 = r5.optString("tinyGif");
        int r16 = r5.optInt("form_type", 0);
        r6.k(r8).j(r15.l()).z0(r15.l()).y0(false).D(com.yy.base.utils.p1.P(r15.m())).B0(r15.n()).C(r9).l(2).n0(r14).o0(r13).q(r16).K0(r15.b()).f0(r12);
    L29:
        e = move-exception;
        com.yy.base.logger.m.e("IImMsgParse", e);
        return r6;
    L5:
        r4 = new JSONObject();
        goto L6
    }
}
