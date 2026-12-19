package com.yy.im.parse.item;

import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.yy.base.utils.ToastUtils;
import com.yy.hiyo.voice.base.offlinevoice.VoiceChatInfo;
import ikxd.msg.MsgTag;
import ikxd.msg.PushSourceType;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class r1 extends com.yy.im.parse.a {
    private final com.yy.im.parse.b a;

    public r1(com.yy.im.parse.b r1) {
        this.a = r1;
    }

    private boolean b(com.yy.hiyo.im.base.o r2) {
        if (com.yy.base.utils.r.f(r2.o()) == false) goto L5;
    L7:
        return false;
    L5:
        if (r2.o().contains(Integer.valueOf(MsgTag.kMsgTagMessageBottleServer.getValue())) == false) goto L7;
        return true;
    }

    @Override // com.yy.im.parse.a
    @Nullable
    public com.yy.hiyo.im.base.data.f a(com.yy.hiyo.im.base.o r13) {
        Pair<JSONObject, JSONObject> r1 = com.yy.hiyo.im.p.c(r13);
        JSONObject r2 = (JSONObject) r1.first;
        JSONObject r3 = (JSONObject) r1.second;
        com.yy.hiyo.im.base.data.f r4 = com.yy.hiyo.im.base.data.f.F();
        if (h.a.a(r13, r2, r4) == false) goto L6;
        return r4;
    L6:
        if (r2 == null) goto L11;
        if (r2.optJSONObject("txt") == null) goto L11;
        String r7 = r2.optJSONObject("txt").optString("txt");
        String r6 = r2.optJSONObject("txt").optString("audio_url");
    L14:
        if (r2 == null) goto L16;
        int r8 = r2.optInt("ai_chat_feedback");
        int r9 = r2.optInt("is_chat_ai_msg");
    L17:
        if (r2 != null) goto L19;
    L21:
        com.yy.hiyo.im.base.data.f r5 = r4.k(r7).j(r13.l()).z0(r13.l()).D(com.yy.base.utils.p1.P(r13.m())).B0(r13.n()).l(1).K0(r13.b());
        if (r8 <= 0) goto L24;
        int r10 = 1;
    L25:
        r5.f(r10).x(r8).o0(r9).k0(r6).z(r13.c());
        if (b(r13) == true) goto L28;
        r4.y0(false);
    L34:
        if (TextUtils.isEmpty(r6) == true) goto L37;
        r4.m(new VoiceChatInfo(r6, 0));
    L37:
        if (TextUtils.isEmpty(r13.q()) == false) goto L39;
    L41:
        if (r3 == null) goto L49;
        String r11 = r3.optString("source");
        if (com.yy.base.utils.p1.m("hago_act_api_lowactive_d:social", r11) == false) goto L46;
        r4.F0(2);
    L46:
        if (com.yy.base.utils.p1.k("hago_act_api_lowactive_d:ai_test", r11) == false) goto L48;
        Bundle r12 = new Bundle();
        r12.putLong("ai_uid", r13.b());
        r12.putBoolean("wait_response", true);
        Message r14 = new Message();
        r14.setData(r12);
        r14.what = com.yy.appbase.growth.l.b0;
        com.yy.framework.core.v.r().v(r14);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "ai_msg_show").p("strategy_source", "4"));
    L48:
        r4.G(r3.optInt("group"));
    L49:
        String r15 = String.valueOf(PushSourceType.kPushSourceUserChat.getValue());
        if (com.yy.base.utils.p1.G(r13.h()) == true) goto L58;
    L56:
        this.a.c(r13, r13.g(), "", r15);
        return r4;
    L58:
        JSONObject r16 = com.yy.base.utils.json.a.f(r13.h());     // Catch: JSONException -> L55
        if (com.yy.base.utils.p1.G(r16.optString("push_source")) == false) goto L56;
        r15 = r16.optString("push_source");     // Catch: JSONException -> L55
    L55:
        com.yy.base.logger.m.d("IImMsgParse", "parse push payload error", new Object[0]);
        goto L56
    L39:
        if (com.yy.hiyo.im.n.a.k(r13.b()) == false) goto L41;
        com.yy.base.logger.m.l("IImMsgParse", "MsgInnerTxt parse  add notifyExtensions", new Object[0]);
        r4.g0(r13.q());
        goto L41
    L28:
        if (r13.b() != com.yy.appbase.account.b.n()) goto L30;
        boolean r17 = true;
    L31:
        r4.y0(r17);
        r4.E(94);
        goto L34
    L30:
        r17 = false;
        goto L31
    L24:
        r10 = 0;
        goto L25
    L19:
        if (com.yy.base.utils.r.e(r2.optString("post")) == true) goto L21;
        com.yy.im.parse.e.a(r4, r2.optString("post"));
        goto L21
    L16:
        r8 = 0;
        r9 = 0;
    L11:
        if (com.yy.base.g.f == false) goto L13;
        ToastUtils.q(com.yy.base.g.b, "服务器错误,json字符串格式错误", 0);
    L13:
        r6 = "";
        r7 = r6;
        goto L14
    }
}
