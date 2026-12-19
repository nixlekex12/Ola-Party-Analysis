package com.yy.hiyo.channel.component.roompush.notify;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.featurelog.d;
import com.yy.base.utils.p1;
import com.yy.hiyo.channel.component.roompush.bean.c;
import com.yy.hiyo.mvp.base.j;
import com.yy.hiyo.proto.t;
import net.ihago.money.api.broadcast.AllRoomOnlineBroadCast;
import net.ihago.money.api.broadcast.BroadCastMsgType;
import net.ihago.money.api.broadcast.BroadCastPayloadType;
import net.ihago.money.api.broadcast.BroadCastUri;
import net.ihago.money.api.broadcast.MoneyBroadCast;
import net.ihago.money.api.broadcast.RoomIDOnlineBroadCast;
import net.ihago.money.api.broadcast.SvgaBroadCastWithPluginType;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class b implements j.a {
    private com.yy.hiyo.channel.component.roompush.callback.b a;

    public b() {
    }

    private void a(SvgaBroadCastWithPluginType r3) {
        com.yy.hiyo.channel.component.roompush.callback.b r0 = this.a;
        if (r0 == null) goto L7;
        if (r3 == null) goto L8;
        r0.f9(c.p.a(r3));
        return;
    L8:
        return;
    }

    private void b(String r4, String r5) {
        if (p1.E(r4) == false) goto L6;
        d.a("FTVoiceRoomPush", "notify, msg 为空", new Object[0]);
        return;
    L6:
        com.yy.hiyo.channel.component.roompush.bean.b.C1342b r0 = new com.yy.hiyo.channel.component.roompush.bean.b.C1342b();
        if (c(r4, r0) == true) goto L10;
        d.a("FTVoiceRoomPush", "add push something wrong", new Object[0]);
        return;
    L10:
        d(r5, r0);
        com.yy.hiyo.channel.component.roompush.callback.b r6 = this.a;
        if (r6 == null) goto L14;
        r6.f9(r0.D());
        return;
    }

    private boolean c(String r8, com.yy.hiyo.channel.component.roompush.bean.b.C1342b r9) {
        d.b("FTVoiceRoomPush", "notify, msg: %s", new Object[]{r8});
        JSONObject r10 = com.yy.base.utils.json.a.f(r8);     // Catch: JSONException -> L25
        int r3 = r10.optInt("type");     // Catch: JSONException -> L25
        if (r3 != BroadCastMsgType.kBroadCastMsgTxt.getValue()) goto L7;
        r9.V(1);     // Catch: JSONException -> L25
    L20:
        if (r10.has("lang_msg") == false) goto L22;
        JSONObject r11 = r10.optJSONObject("lang_msg");     // Catch: JSONException -> L25
        r9.E(r11.optString(RemoteMessageConst.Notification.COLOR, ""));     // Catch: JSONException -> L25
        r9.A(r11.optString("background_url", ""));     // Catch: JSONException -> L25
        r9.F(r11.optString(RemoteMessageConst.MessageBody.MSG, ""));     // Catch: JSONException -> L25
        r9.L(r11.optString("mirror_url", ""));     // Catch: JSONException -> L25
        r9.z(r11.optString("background_svga", ""));     // Catch: JSONException -> L25
        r9.U(r11.optInt("size", 13));     // Catch: JSONException -> L25
    L22:
        return true;
    L7:
        if (r3 != BroadCastMsgType.kBroadCastMsgUserInfo.getValue()) goto L11;
        r9.V(2);     // Catch: JSONException -> L25
    L9:
        f(r9, r10);     // Catch: JSONException -> L25
        goto L20
    L11:
        if (r3 != BroadCastMsgType.kBroadCastMsgSvga.getValue()) goto L14;
        r9.V(4);     // Catch: JSONException -> L25
        e(r9, r10);     // Catch: JSONException -> L25
        goto L20
    L14:
        if (r3 != BroadCastMsgType.kBroadCastMsgTxtCenter.getValue()) goto L17;
        r9.V(5);     // Catch: JSONException -> L25
        goto L20
    L17:
        if (r3 != BroadCastMsgType.kBroadCastMsgSvgaUserInfo.getValue()) goto L23;
        r9.V(6);     // Catch: JSONException -> L25
        e(r9, r10);     // Catch: JSONException -> L25
        goto L9
    L23:
        d.a("FTVoiceRoomPush", "notify, no match type", new Object[0]);     // Catch: JSONException -> L25
        return false;
    L25:
        d.a("FTVoiceRoomPush", "notify msg 解析错误", new Object[0]);
        return false;
    }

    private void d(String r8, com.yy.hiyo.channel.component.roompush.bean.b.C1342b r9) {
        if (p1.E(r8) == false) goto L20;
        d.a("FTVoiceRoomPush", "notify, payload 为空", new Object[0]);
        return;
    L20:
        JSONObject r10 = com.yy.base.utils.json.a.f(r8);     // Catch: JSONException -> L17
        int r3 = r10.optInt("type", -1);     // Catch: JSONException -> L17
        r9.C(r10.optString("broadcast_source", ""));     // Catch: JSONException -> L17
        r9.N(r3);     // Catch: JSONException -> L17
        if (r3 != BroadCastPayloadType.kBroadCastPayloadWebJump.getValue()) goto L12;
        if (r10.has("web_jump") == false) goto L19;
        r9.K(r10.optJSONObject("web_jump").optString(RemoteMessageConst.Notification.URL, ""));     // Catch: JSONException -> L17
    L19:
        return;
    L12:
        if (r3 != BroadCastPayloadType.kBroadCastPayloadVoiceChatInvite.getValue()) goto L19;
        if (r10.has("voice_chat") == false) goto L19;
        r9.J(r10.optJSONObject("voice_chat").optString("room_id", ""));     // Catch: JSONException -> L17
    L17:
        d.a("FTVoiceRoomPush", "notify payload 解析错误", new Object[0]);
    }

    private void e(com.yy.hiyo.channel.component.roompush.bean.b.C1342b r3, JSONObject r4) {
        if (r4.has("svga_url") == false) goto L6;
        r3.S(r4.optString("svga_url"));
        return;
    }

    private void f(com.yy.hiyo.channel.component.roompush.bean.b.C1342b r3, JSONObject r4) {
        if (r4.has("user_info") == false) goto L6;
        JSONObject r5 = r4.optJSONObject("user_info");
        r3.M(r5.optString("nick", ""));
        r3.y(r5.optString("avatar", ""));
        r3.I(r5.optString("head_frame_id", ""));
        return;
    }

    public void g(com.yy.hiyo.channel.component.roompush.callback.b r1) {
        this.a = r1;
    }

    @Override // com.yy.hiyo.mvp.base.j.a
    public void h0(Object r4) {
        if ((r4 instanceof MoneyBroadCast) == false) goto L19;
        MoneyBroadCast r5 = (MoneyBroadCast) r4;
        d.b("FTVoiceRoomPush", "收到全服广播 uri: %s, %s", new Object[]{Integer.valueOf(r5.getUriValue()), t.h(r5.header)});
        BroadCastUri r0 = r5.uri;
        if (r0 != BroadCastUri.kUriRoomIdOnline) goto L11;
        RoomIDOnlineBroadCast r6 = r5.roomid_online;
        if (r6 == null) goto L20;
        String r1 = r6.msg;
        String r7 = r6.broadcast_payload;
    L9:
        b(r1, r7);
        return;
    L20:
        return;
    L11:
        if (r0 != BroadCastUri.kUriAllRoomOnline) goto L16;
        AllRoomOnlineBroadCast r8 = r5.all_room_online;
        if (r8 == null) goto L22;
        r1 = r8.msg;
        r7 = r8.broadcast_payload;
        goto L9
    L22:
        return;
    L16:
        if (r0 != BroadCastUri.kUriSvgaBroadCastWithPluginType) goto L23;
        a(r5.svga_broadcast_new);
        return;
    L23:
        return;
    }
}
