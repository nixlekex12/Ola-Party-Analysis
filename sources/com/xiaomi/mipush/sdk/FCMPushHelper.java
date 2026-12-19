package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import com.xiaomi.push.cz;
import com.xiaomi.push.dq;
import com.xiaomi.push.dx;
import com.xiaomi.push.ee;
import com.xiaomi.push.service.bd;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class FCMPushHelper {
    public FCMPushHelper() {
    }

    private static Map<String, String> a(Context r3) {
        HashMap r0 = new HashMap();
        r0.put("actionType", String.valueOf(cz.f.a()));
        r0.put("deviceStatus", String.valueOf(ee.a(r3, r3.getPackageName())));
        r0.put("isMIUI", String.valueOf(com.xiaomi.channel.commonutils.android.f.m179a()));
        r0.put("mat", Long.toString(System.currentTimeMillis()));
        return r0;
    }

    private static void a(Context r2, dq r3) {
        MiPushMessage r4 = PushMessageHelper.generateMessage((dx) aa.a(r2, r3), r3.m495a(), false);     // Catch: Throwable -> L6
        PushMessageReceiver r0 = g.a(r2);     // Catch: Throwable -> L6
        if (r0 == null) goto L11;
        r0.onNotificationMessageArrived(r2, r4);     // Catch: Throwable -> L6
        return;
    L11:
        return;
    L6:
        th = move-exception;
        com.xiaomi.channel.commonutils.logger.b.a("fcm broadcast notification come error ", th);
    }

    private static void a(Context r7, byte[] r8) {
        boolean r0 = ag.a(r7).m224a();
        boolean r3 = true;
        boolean r1 = !"com.xiaomi.xmsf".equals(r7.getPackageName());
        boolean r4 = m191a(r7);
        boolean r6 = false;
        if (r0 == false) goto L14;
        if (r1 == false) goto L14;
        if (r4 == false) goto L14;
        r8 = com.xiaomi.push.service.m.a(r8, a.m195a(r7).d());
        if (r8 != null) goto L9;
        String r2 = "fcm message encrypt failed";
    L15:
        com.xiaomi.channel.commonutils.logger.b.m189a(r2);
    L16:
        if (r6 == true) goto L19;
        com.xiaomi.channel.commonutils.logger.b.b("fcm message post local");
        com.xiaomi.push.service.ag.m622a(r7, com.xiaomi.push.service.v.a(r8), r8);
        return;
    L19:
        return;
    L9:
        String r5 = Base64.encodeToString(r8, 2);
        if (TextUtils.isEmpty(r5) == false) goto L12;
        com.xiaomi.channel.commonutils.logger.b.m189a("fcm message buf base64 encode failed");
        r3 = false;
    L13:
        r6 = r3;
        goto L16
    L12:
        Intent r9 = new Intent(bd.n);
        r9.setPackage("com.xiaomi.xmsf");
        r9.setClassName("com.xiaomi.xmsf", "com.xiaomi.push.service.XMPushService");
        r9.putExtra("ext_fcm_container_buffer", r5);
        r9.putExtra("mipush_app_package", r7.getPackageName());
        r7.startService(r9);
        com.xiaomi.channel.commonutils.logger.b.m189a("fcm message reroute to xmsf");
    L14:
        r2 = String.format("xmsf can not receive fcm msg - shouldUseMIUIPush=%s;isNotXmsf=%s;xmsfSupport=%s", new Object[]{Boolean.valueOf(r0), Boolean.valueOf(r1), Boolean.valueOf(r4)});
        goto L15
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private static boolean m191a(Context r5) {
        if (com.xiaomi.channel.commonutils.android.f.b(r5) >= 50002000) goto L5;
    L7:
        return false;
    L5:
        if (b(r5) == false) goto L7;
        return true;
    }

    private static boolean b(Context r2) {
        return r2.getSharedPreferences("mipush_extra", 0).getBoolean("is_xmsf_sup_decrypt", false);
    }

    public static void clearToken(Context r1) {
        g.m236a(r1, c.b);
    }

    public static void convertMessage(Intent r0) {
        g.a(r0);
    }

    public static String getSenderId(Context r2) {
        return r2.getSharedPreferences("mipush_extra", 0).getString("fcm_sender_id", "");
    }

    public static boolean isFCMSwitchOpen(Context r1) {
        if (g.m239a(r1, c.b) == true) goto L5;
    L7:
        return false;
    L5:
        if (MiPushClient.getOpenFCMPush(r1) == false) goto L7;
        return true;
    }

    public static void notifyFCMNotificationCome(Context r1, Map<String, String> r2) {
        String r3 = r2.get("pushMsg");
        if (TextUtils.isEmpty(r3) == true) goto L8;
        PushMessageReceiver r0 = g.a(r1);
        if (r0 == null) goto L9;
        r0.onNotificationMessageArrived(r1, g.a(r3));
        return;
    L9:
        return;
    }

    public static Map<String, String> notifyFCMPassThoughMessageCome(Context r2, Map<String, String> r3) {
        String r0 = r3.get("pushMsg");
        if (TextUtils.isEmpty(r0) == true) goto L7;
        PushMessageReceiver r1 = g.a(r2);
        if (r1 == null) goto L7;
        r1.onReceivePassThroughMessage(r2, g.a(r0));
    L7:
        String r4 = r3.get("mipushContainer");
        if (TextUtils.isEmpty(r4) == true) goto L17;
        byte[] r5 = Base64.decode(r4, 2);     // Catch: Throwable -> L12
        a(r2, com.xiaomi.push.service.v.a(r5));     // Catch: Throwable -> L12
        a(r2, r5);     // Catch: Throwable -> L12
    L15:
        return a(r2);
    L12:
        th = move-exception;
        com.xiaomi.channel.commonutils.logger.b.a("fcm notify notification error ", th);
        goto L15
    L17:
        return new HashMap();
    }

    public static void persistIfXmsfSupDecrypt(Context r6) {
        boolean r1 = false;
        SharedPreferences.Editor r0 = r6.getSharedPreferences("mipush_extra", 0).edit();
        if (com.xiaomi.channel.commonutils.android.f.b(r6) < 50002000) goto L5;
        r1 = true;
    L5:
        r0.putBoolean("is_xmsf_sup_decrypt", r1).apply();
    }

    public static void reportFCMMessageDelete() {
    }

    public static void saveSenderId(Context r2, String r3) {
        if (TextUtils.isEmpty(r3) == true) goto L6;
        r2.getSharedPreferences("mipush_extra", 0).edit().putString("fcm_sender_id", r3).apply();
        return;
    }

    public static void uploadToken(Context r1, String r2) {
        g.m237a(r1, c.b, r2);
    }
}
