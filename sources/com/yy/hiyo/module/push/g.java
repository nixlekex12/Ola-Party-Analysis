package com.yy.hiyo.module.push;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.google.firebase.messaging.FirebaseMessaging;
import com.yy.appbase.push.NotificationManager;
import com.yy.appbase.push.NotificationTrack;
import com.yy.appbase.push.PushNotificationData;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.pushsvc.IMsgArriveCallback;
import ikxd.msg.MsgInnerType;
import ikxd.msg.PushPayloadType;
import ikxd.msg.PushSourceType;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class g implements IMsgArriveCallback {
    private long a;

    class a implements Runnable {
        final /* synthetic */ g a;

        a(g r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            ToastUtils.q(com.yy.base.g.b, "绑定谷歌推送成功", 0);
        }
    }

    class b implements d {
        final /* synthetic */ int a;
        final /* synthetic */ g b;

        b(g r1, int r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.module.push.g.d
        public void a(PushNotificationData r2) {
            r2.T(false);
            NotificationTrack.z(this.a, r2);
        }
    }

    class c implements Runnable {
        final /* synthetic */ byte[] a;
        final /* synthetic */ String b;
        final /* synthetic */ boolean c;
        final /* synthetic */ d d;
        final /* synthetic */ g f;

        c(g r1, byte[] r2, String r3, boolean r4, d r5) {
            this.f = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @Override // java.lang.Runnable
        public void run() {
            byte[] r0 = this.a;
            String r1 = "";
            PushNotificationData r5 = null;
            if (r0 != null) goto L5;
        L17:
            m.w("HagoPushArrive", "third push message body null", new Object[0]);
            if (this.c == true) goto L15;
        L16:
            NotificationTrack.s(r1, "1");
        L20:
            if (r5 == null) goto L24;
            d r2 = this.d;
            if (r2 == null) goto L30;
            r2.a(r5);
            return;
        L30:
            return;
        L24:
            m.w("HagoPushArrive", "third push message parse error", new Object[0]);
            return;
        L15:
            NotificationTrack.l(r1, "1");
            goto L20
        L5:
            if (r0.length <= 0) goto L17;
            String r6 = new String(r0, StandardCharsets.UTF_8);     // Catch: Exception -> L12
            r1 = r6.replace("\"skiptype\":\"IM\"", "\"skiptype\":-1");     // Catch: Exception -> L10
            m.l("HagoPushArrive", "third push message parse body = " + r1, new Object[0]);     // Catch: Exception -> L12
            r5 = new PushNotificationData(this.b, r1);     // Catch: Exception -> L12
        L10:
            e = e;
            r1 = r6;
        L13:
            m.d("HagoPushArrive", "third push message parse error:" + e, new Object[0]);
            if (this.c == false) goto L16;
        L12:
            e = e;
            goto L13
        }
    }

    interface d {
        void a(PushNotificationData r1);
    }

    private static final class e {
        private static final g a = null;

        static {
            a = new g(null);
        }

        static /* synthetic */ g a() {
            return a;
        }
    }

    private g() {
        this.a = System.currentTimeMillis();
    }

    /* synthetic */ g(a r1) {
        this();
    }

    public static /* synthetic */ void a(g r0, Long r1, Context r2, PushNotificationData r3) {
        r0.n(r1, r2, r3);
    }

    public static /* synthetic */ void b(Context r0, String r1, PushNotificationData r2) {
        k(r0, r1, r2);
    }

    public static /* synthetic */ void c(PushNotificationData r0) {
        p(r0);
    }

    public static /* synthetic */ void d(g r0, Context r1, Long r2, String r3, String r4) {
        r0.o(r1, r2, r3, r4);
    }

    public static /* synthetic */ void e(g r0, int r1, PushNotificationData r2) {
        r0.l(r1, r2);
    }

    public static /* synthetic */ void f(g r0, long r1, Context r3, PushNotificationData r4) {
        r0.m(r1, r3, r4);
    }

    private String g(String r2) {
        if (r2.equals(FirebaseMessaging.INSTANCE_ID_SCOPE) == false) goto L7;
        return "128";
    L7:
        if (r2.equals("HUAWEI") == false) goto L11;
        return "2";
    L11:
        if (r2.equals("Xiaomi") == false) goto L14;
        return "1";
    L14:
        return r2;
    }

    public static g h() {
        return e.a();
    }

    private void i(byte[] r2, String r3, d r4) {
        j(r2, r3, false, r4);
    }

    private void j(byte[] r8, String r9, boolean r10, d r11) {
        u.q(new c(this, r8, r9, r10, r11));
    }

    private static /* synthetic */ void k(Context r2, String r3, PushNotificationData r4) {
        r4.T(false);
        Intent r0 = new Intent(r2, com.yy.hiyo.push.base.g.c());
        boolean r5 = TextUtils.equals(r3, FirebaseMessaging.INSTANCE_ID_SCOPE);
        r0.putExtra("payload", r4.x());
        r0.setAction("yylitepushinfo");
        r0.putExtra("is_fcm_type", r5);
        r0.putExtra("is_push_sdk_style", r5);
        r0.addFlags(268435456);
        r2.startActivity(r0);
    }

    private /* synthetic */ void l(int r2, PushNotificationData r3) {
        w(r3);
        r3.T(false);
        NotificationTrack.A(r2, r3);
    }

    private /* synthetic */ void m(long r1, Context r3, PushNotificationData r4) {
        r4.V(r1);
        t(r3, r4, true, false);
    }

    private /* synthetic */ void n(Long r3, Context r4, PushNotificationData r5) {
        r5.V(r3.longValue());
        t(r4, r5, true, true);
    }

    private /* synthetic */ void o(Context r1, Long r2, String r3, String r4) {
        u(r1, r2, r3.getBytes(), g(r4));
    }

    private static /* synthetic */ void p(PushNotificationData r1) {
        JSONObject r2 = r1.v();
        com.yy.hiyo.push.base.e r0 = com.yy.hiyo.push.base.g.d().getUnReadHandler();
        if (r0 == null) goto L6;
        r0.a(r2);
        return;
    }

    private void t(Context r1, PushNotificationData r2, boolean r3, boolean r4) {
        r2.d0(r3, r4);
        v(r1, r2);
    }

    private void u(final Context r2, final Long r3, byte[] r4, String r5) {
        x();
        i(r4, r5, new com.yy.hiyo.module.push.e(this, r3, r2));
    }

    private void v(Context r9, PushNotificationData r10) {
        PushSourceType r0 = PushSourceType.UNRECOGNIZED;
        if (r10.B() == r0) goto L6;
        r0 = r10.B();
    L5:
        PushSourceType r5 = r0;
        NotificationManager.Instance.showNotification(r9, new PushNotificationData(r10.z(), r10.j(), r5, r10.w()).d0(r10.h(), r10.N()).f0(r10.m()));
        return;
    L6:
        int r1 = r10.y();
        if (r1 != PushPayloadType.kPushPayloadFriend.getValue()) goto L10;
        r0 = PushSourceType.kPushSourceFriend;
        goto L5
    L10:
        if (r1 == PushPayloadType.kPushPayloadIm.getValue()) goto L5;
        if (r1 != MsgInnerType.kMsgInnerAgreeFriend.getValue()) goto L15;
    L53:
        r0 = PushSourceType.kPushSourceOther;
        goto L5
    L15:
        if (r1 == MsgInnerType.kMsgInnerTxtPic.getValue()) goto L53;
        if (r1 == MsgInnerType.kMsgInnerIMTxtPic.getValue()) goto L53;
        if (r1 == MsgInnerType.kMsgInnerTxt.getValue()) goto L53;
        if (r1 == MsgInnerType.kMsgInnerReport.getValue()) goto L53;
        if (r1 == MsgInnerType.kMsgInnerRoomRedPacket.getValue()) goto L53;
        if (r1 == MsgInnerType.kMsgInnerPic.getValue()) goto L53;
        if (r1 == MsgInnerType.kMsgInnerNewFriend.getValue()) goto L53;
        if (r1 == MsgInnerType.kMsgInnerLike.getValue()) goto L53;
        if (r1 == MsgInnerType.kMsgInnerIMJump.getValue()) goto L53;
        if (r1 == MsgInnerType.kMsgInnerGameTxtPic.getValue()) goto L53;
        if (r1 == MsgInnerType.kMsgInnerEmojiLike.getValue()) goto L53;
        if (r1 == MsgInnerType.kMsgInnerEm.getValue()) goto L53;
        if (r1 == MsgInnerType.kMsgInnerVoiceChatInvite.getValue()) goto L53;
        if (r1 == MsgInnerType.kMsgInnerChannelInvite.getValue()) goto L53;
        if (r1 == MsgInnerType.kMsgInnerCustomerServiceNotify.getValue()) goto L5;
        if (r1 != MsgInnerType.kMsgInnerDressupInvite.getValue()) goto L49;
    L52:
        r0 = PushSourceType.kPushSourceAddrlistQuiz;
        goto L5
    L49:
        if (r1 == MsgInnerType.kMsgInnerContactsQuizRegisterNotify.getValue()) goto L52;
        if (r1 != MsgInnerType.kMsgInnerContactsQuizOfficialWelcome.getValue()) goto L5;
        goto L5
    }

    private void w(final PushNotificationData r2) {
        Runnable r0 = new f(r2);
        if (u.O() == false) goto L5;
        u.q(r0);
        return;
    L5:
        r0.run();
    }

    private void x() {
        com.yy.hiyo.push.base.e r0 = com.yy.hiyo.push.base.g.d().getUnReadHandler();
        if (r0 == null) goto L6;
        r0.init();
        return;
    }

    @Override // com.yy.pushsvc.IMsgArriveCallback
    public void onAppBindRes(int r5, String r6, Context r7) {
        m.l("HagoPushArrive", "onAppBindRes", new Object[0]);
        if (com.yy.base.g.f == false) goto L5;
        u.W(new a(this));
    L5:
        HashMap r8 = new HashMap(1);
        r8.put("res_code", "" + r5);
        if (r5 != 200) goto L8;
        r5 = 0;
    L10:
        NotificationTrack.q(r5, System.currentTimeMillis() - this.a, r8);
        return;
    L8:
        if (r5 != 0) goto L10;
        r5 = -1;
        goto L10
    }

    @Override // com.yy.pushsvc.IMsgArriveCallback
    public void onAppUnbindRes(int r1, String r2, Context r3) {
        m.l("HagoPushArrive", "onAppUnbindRes", new Object[0]);
    }

    @Override // com.yy.pushsvc.IMsgArriveCallback
    public void onDelTagRes(int r1, Context r2) {
    }

    @Override // com.yy.pushsvc.IMsgArriveCallback
    public void onNotificationArrived(long r15, byte[] r17, String r18, Context r19) {
        q(r15, r17, r18, r19, 0);
        s(r15, r17, r18, r19, 0);
    }

    @Override // com.yy.pushsvc.IMsgArriveCallback
    public void onNotificationClicked(long r8, byte[] r10, String r11, Context r12) {
        r(r8, r10, r11, r12, 0);
    }

    @Override // com.yy.pushsvc.IMsgArriveCallback
    public void onPushMessageReceived(final long r4, byte[] r6, String r7, final Context r8, Map<String, String> r9) {
        m.l("HagoPushArrive", "onPushMessageReceived, msgId: %d, channelType：%s", new Object[]{Long.valueOf(r4), r7});
        if (com.yy.base.g.f == false) goto L5;
        ToastUtils.q(com.yy.base.g.b, "Push透传消息到达，channel is " + r7, 1);
    L5:
        x();
        i(r6, g(r7), new com.yy.hiyo.module.push.d(this, r4, r8));
    }

    @Override // com.yy.pushsvc.IMsgArriveCallback
    public void onPushSDKNotificationArrived(long r8, byte[] r10, String r11, Context r12) {
        q(r8, r10, r11, r12, 1);
    }

    @Override // com.yy.pushsvc.IMsgArriveCallback
    public void onPushSDKNotificationReShow(long r8, byte[] r10, String r11, Context r12) {
        s(r8, r10, r11, r12, 4);
    }

    @Override // com.yy.pushsvc.IMsgArriveCallback
    public void onPushSDKNotificationShow(long r8, byte[] r10, String r11, int r12, Context r13) {
        s(r8, r10, r11, r13, 1);
    }

    @Override // com.yy.pushsvc.IMsgArriveCallback
    public void onPushUnreadMsgReceived(final Context r11, final String r12, JSONArray r13) {
        int r2 = 0;
        if (com.yy.base.g.f == false) goto L9;
        if (r13 == null) goto L6;
        int r0 = r13.length();
    L7:
        ToastUtils.q(com.yy.base.g.b, "Push离线消息到达，channel is " + r12 + " 消息数量 " + r0, 1);
        goto L9
    L6:
        r0 = 0;
    L9:
        if (r13 != null) goto L12;
        m.l("HagoPushArrive", "onPushUnreadMsgReceived channelType: %s, msgJsonArray is null", new Object[]{r12});
        return;
    L12:
        m.l("HagoPushArrive", "onPushUnreadMsgReceived, channelType: %s, msgJsonArray: %s", new Object[]{r12, r13.toString()});
    L23:
    L20:
        e = move-exception;
        m.e("HagoPushArrive", e);
        return;
    L14:
        if (r2 >= r13.length()) goto L28;
        if (r2 >= 3) goto L27;
        JSONObject r1 = (JSONObject) r13.get(r2);     // Catch: Exception -> L20
        final String r8 = r1.optString("payload");     // Catch: Exception -> L20
        final Long r7 = Long.valueOf(r1.optLong("msgid", 0));     // Catch: Exception -> L20
        u.r(new com.yy.hiyo.module.push.c(this, r11, r7, r8, r12), 60000 * r2);     // Catch: Exception -> L20
        r2 = r2 + 1;
        goto L23
    L27:
        return;
    }

    @Override // com.yy.pushsvc.IMsgArriveCallback
    public void onSetTagRes(int r1, Context r2) {
    }

    @Override // com.yy.pushsvc.IMsgArriveCallback
    public void onTokenReceived(String r1, byte[] r2, boolean r3, Context r4) {
        m.l("HagoPushArrive", "onTokenReceived " + new String(r2), new Object[0]);
    }

    public void q(long r1, byte[] r3, String r4, Context r5, int r6) {
        m.l("HagoPushArrive", "onNotificationArrived msg: %d, channelType: %s, notificationType: %d", new Object[]{Long.valueOf(r1), r4, Integer.valueOf(r6)});
        x();
        i(r3, g(r4), new b(this, r6));
    }

    public void r(long r2, byte[] r4, final String r5, final Context r6, int r7) {
        m.l("HagoPushArrive", "onNotificationClicked, channelType: %s, msgId: %s", new Object[]{r5, Long.valueOf(r2)});
        j(r4, g(r5), true, new com.yy.hiyo.module.push.b(r6, r5));
    }

    public void s(long r1, byte[] r3, String r4, Context r5, final int r6) {
        m.l("HagoPushArrive", "onNotificationShowed msg: %d, channelType: %s, notificationType: %d", new Object[]{Long.valueOf(r1), r4, Integer.valueOf(r6)});
        i(r3, g(r4), new com.yy.hiyo.module.push.a(this, r6));
    }
}
