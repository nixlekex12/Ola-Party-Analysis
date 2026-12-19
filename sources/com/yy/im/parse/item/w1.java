package com.yy.im.parse.item;

import android.os.Bundle;
import android.os.Message;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class w1 extends com.yy.im.parse.a {
    private com.yy.im.parse.b a;

    class a implements com.yy.hiyo.channel.base.service.y.d {
        final /* synthetic */ com.yy.hiyo.im.base.o a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ w1 d;

        /* JADX INFO: renamed from: com.yy.im.parse.item.w1$a$a, reason: collision with other inner class name */
        class RunnableC2625a implements Runnable {
            final /* synthetic */ ChannelInfo a;
            final /* synthetic */ a b;

            RunnableC2625a(a r1, ChannelInfo r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                a r0 = this.b;
                w1.b(r0.d, r0.a, this.a.name, r0.b);
            }
        }

        class b implements Runnable {
            final /* synthetic */ a a;

            b(a r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                a r0 = this.a;
                w1.b(r0.d, r0.a, r0.c, r0.b);
            }
        }

        a(w1 r1, com.yy.hiyo.im.base.o r2, String r3, String r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // com.yy.hiyo.channel.base.service.y.d
        public void a(String r1, int r2, String r3, Exception r4) {
            com.yy.base.taskexecutor.u.W(new b(this));
        }

        @Override // com.yy.hiyo.channel.base.service.y.d
        public void b(String r1, ChannelInfo r2) {
            com.yy.base.taskexecutor.u.W(new RunnableC2625a(this, r2));
        }
    }

    public w1(com.yy.im.parse.b r1) {
        this.a = r1;
    }

    static /* synthetic */ void b(w1 r0, com.yy.hiyo.im.base.o r1, String r2, String r3) {
        r0.c(r1, r2, r3);
    }

    private void c(com.yy.hiyo.im.base.o r5, String r6, String r7) {
        this.a.c(r5, String.format(com.yy.base.utils.x0.k(R.string.tips_channel_invite_push_content), new Object[]{r6}), "", r7);
    }

    @Override // com.yy.im.parse.a
    @Nullable
    public com.yy.hiyo.im.base.data.f a(com.yy.hiyo.im.base.o r19) {
        Pair<JSONObject, JSONObject> r2 = com.yy.hiyo.im.p.c(r19);
        JSONObject r3 = (JSONObject) r2.first;
        JSONObject r4 = (JSONObject) r2.second;
        com.yy.hiyo.im.base.data.f r5 = com.yy.hiyo.im.base.data.f.F();
        JSONObject r6 = r3.optJSONObject("vchat");
        JSONObject r7 = r3.optJSONObject("family");
        if (r6 == null) goto L39;
        com.yy.hiyo.im.base.data.f r8 = r5.k(r6.optString(RemoteMessageConst.Notification.CONTENT, com.yy.base.utils.x0.k(R.string.tips_channel_invite_im_content))).j(r19.l()).z0(r19.l()).y0(false).D(com.yy.base.utils.p1.P(r19.m())).B0(r19.n()).E(23).K0(r19.b()).t0(r6.optString("roomid")).u0(r6.optString("room_title")).s(r6.optString("roomCover")).s0(r6.optString("owner_avatar")).v0(r6.optString("room_token")).u(r6.optString("invited_id")).w(r6.optBoolean("same_city")).x0(r6.optString("same_city_latlng"));
        String r13 = "";
        if (r7 == null) goto L7;
        String r14 = r7.optString("inviteUrl", "");
    L8:
        r8.g0(r14).h0(r6.optString("gid", "")).i0("isPaidLive=" + r6.optBoolean("isPaidLive"));
        String r9 = "10";
        com.yy.base.utils.g1.d().edit().putString(r6.optString("game_trans_key", ""), r6.optString("game_trans_value", "")).apply();
        if (com.yy.base.utils.p1.G(r19.h()) == true) goto L41;
    L20:
        String r10 = "";
    L21:
        String r11 = r6.optString("roomid");
        String r12 = r6.optString("room_title");
        if (com.yy.base.utils.p1.G(r11) == false) goto L26;
        com.yy.hiyo.im.base.data.f r16 = r5;
        String r17 = "inviteUrl";
        com.yy.hiyo.channel.base.l r15 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.d().U(com.yy.hiyo.channel.base.l.class);
        if (r15 == null) goto L27;
        r15.tm(r11).x().qa(new a(this, r19, r9, r12));
    L29:
        if (com.yy.base.g.t == false) goto L45;
        Message r18 = Message.obtain();
        r18.what = com.yy.framework.core.d.VOICE_ROOM_INVITE_TOAST;
        Bundle r20 = new Bundle();
        r20.putString("roomId", r6.optString("roomid"));
        r20.putLong("fromUid", r19.b());
        if (r6.has("room_token") == false) goto L33;
        String r1 = r6.optString("room_token");
    L34:
        r20.putString("roomPwdToken", r1);
        r20.putString("source", String.valueOf(r3.optInt("source")));
        r20.putString("push_source", r9);
        r20.putString("room_source", r10);
        r20.putInt("pluginMode", r6.optInt("pluginMode"));
        String r21 = r17;
        if (r7 == null) goto L37;
        r13 = r7.optString(r21, "");
    L37:
        r20.putString(r21, r13);
        r18.obj = r20;
        com.yy.framework.core.v.r().v(r18);
        return r16;
    L33:
        r1 = "";
        goto L34
    L45:
        return r16;
    L27:
        c(r19, r12, r9);
        goto L29
    L26:
        r16 = r5;
        r17 = "inviteUrl";
        goto L27
    L41:
        JSONObject r22 = com.yy.base.utils.json.a.f(r19.h());     // Catch: JSONException -> L18
        if (com.yy.base.utils.p1.G(r22.optString("push_source")) == false) goto L14;
        r9 = r22.optString("push_source");     // Catch: JSONException -> L18
    L14:
        if (r22.optJSONObject("vchat") == null) goto L20;
        r10 = r22.optJSONObject("vchat").optString("room_source");     // Catch: JSONException -> L18
        r5.w0(r10);     // Catch: JSONException -> L40
    L19:
        com.yy.base.logger.m.d("IImMsgParse", "parse push payload error", new Object[0]);
        r10 = r10;
        r9 = r9;
    L18:
        r10 = "";
        goto L19
    L7:
        r14 = "";
        goto L8
    L39:
        return r5;
    }
}
