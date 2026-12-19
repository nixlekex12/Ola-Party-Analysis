package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.push.BuildConfig;
import com.xiaomi.push.bg;
import com.xiaomi.push.cz;
import com.xiaomi.push.df;
import com.xiaomi.push.dj;
import com.xiaomi.push.dl;
import com.xiaomi.push.dt;
import com.xiaomi.push.du;
import com.xiaomi.push.dv;
import com.xiaomi.push.ea;
import com.xiaomi.push.eb;
import com.xiaomi.push.ee;
import com.xiaomi.push.service.aw;
import com.xiaomi.push.service.bj;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class MiPushClient4Hybrid {
    private static Map<String, a.C0702a> dataMap;
    private static MiPushCallback sCallback;
    private static Map<String, Long> sRegisterTimeMap;

    public static class MiPushCallback {
        public MiPushCallback() {
        }

        public void onCommandResult(String r1, MiPushCommandMessage r2) {
        }

        public void onReceiveRegisterResult(String r1, MiPushCommandMessage r2) {
        }

        public void onReceiveUnregisterResult(String r1, MiPushCommandMessage r2) {
        }
    }

    static {
        dataMap = new HashMap();
        sRegisterTimeMap = new HashMap();
    }

    public MiPushClient4Hybrid() {
    }

    private static void addPullNotificationTime(Context r2, String r3) {
        String r4 = "last_pull_notification_" + r3;
        r2.getSharedPreferences("mipush_extra", 0).edit().putLong(r4, System.currentTimeMillis()).commit();
    }

    private static short getDeviceStatus(MiPushMessage r2, boolean r3) {
        if (r2.getExtra() != null) goto L5;
        String r4 = "";
    L6:
        int r0 = 0;
        if (TextUtils.isEmpty(r4) == true) goto L9;
        r0 = Integer.valueOf(r4).intValue();
    L9:
        if (r3 == true) goto L12;
        r0 = (r0 & (-4)) + com.xiaomi.channel.commonutils.android.a.b.c.a();
    L12:
        return (short) r0;
    L5:
        r4 = r2.getExtra().get("__hybrid_device_status");
        goto L6
    }

    public static boolean isRegistered(Context r0, String r1) {
        if (a.m195a(r0).a(r1) == null) goto L5;
        return true;
    L5:
        return false;
    }

    public static void onReceiveRegisterResult(Context r8, dv r9) {
        String r0 = r9.c();
        if (r9.a() != 0) goto L7;
        a.C0702a r1 = dataMap.get(r0);
        if (r1 == null) goto L7;
        r1.a(r9.f489e, r9.f490f);
        a.m195a(r8).a(r0, r1);
    L7:
        ArrayList r10 = null;
        if (TextUtils.isEmpty(r9.f489e) == true) goto L10;
        r10 = new ArrayList();
        r10.add(r9.f489e);
    L10:
        ArrayList r3 = r10;
        MiPushCommandMessage r11 = PushMessageHelper.generateCommandMessage(bg.a.f190a, r3, r9.f479a, r9.f488d, null);
        MiPushCallback r12 = sCallback;
        if (r12 == null) goto L14;
        r12.onReceiveRegisterResult(r0, r11);
        return;
    }

    public static void onReceiveUnregisterResult(Context r6, eb r7) {
        MiPushCommandMessage r8 = PushMessageHelper.generateCommandMessage(bg.b.f190a, null, r7.f555a, r7.f563d, null);
        String r9 = r7.a();
        MiPushCallback r0 = sCallback;
        if (r0 == null) goto L6;
        r0.onReceiveUnregisterResult(r9, r8);
        return;
    }

    public static void registerPush(Context r9, String r10, String r11, String r12) {
        if (a.m195a(r9).m200a(r11, r12, r10) == false) goto L12;
        ArrayList r2 = new ArrayList();
        a.C0702a r13 = a.m195a(r9).a(r10);
        if (r13 == null) goto L10;
        r2.add(r13.c);
        MiPushCommandMessage r14 = PushMessageHelper.generateCommandMessage(bg.a.f190a, r2, 0, null, null);
        MiPushCallback r0 = sCallback;
        if (r0 == null) goto L10;
        r0.onReceiveRegisterResult(r10, r14);
    L10:
        if (shouldPullNotification(r9, r10) == false) goto L25;
        dt r1 = new dt();
        r1.b(r11);
        r1.c(df.j.f298a);
        r1.a(aw.a());
        r1.a(false);
        ag.a(r9).a(r1, cz.i, false, true, null, false, r10, r11);
        com.xiaomi.channel.commonutils.logger.b.b("MiPushClient4Hybrid pull offline pass through message");
        addPullNotificationTime(r9, r10);
        return;
    L25:
        return;
    L12:
        long r3 = System.currentTimeMillis();
        if (sRegisterTimeMap.get(r10) == null) goto L15;
        long r4 = sRegisterTimeMap.get(r10).longValue();
    L17:
        if (Math.abs(r3 - r4) >= 5000) goto L20;
        com.xiaomi.channel.commonutils.logger.b.m189a("MiPushClient4Hybrid  Could not send register message within 5s repeatedly.");
        return;
    L20:
        sRegisterTimeMap.put(r10, Long.valueOf(r3));
        String r5 = com.xiaomi.push.ad.a(6);
        a.C0702a r6 = new a.C0702a(r9);
        r6.c(r11, r12, r5);
        dataMap.put(r10, r6);
        du r7 = new du();
        r7.a(aw.a());
        r7.b(r11);
        r7.e(r12);
        r7.d(r10);
        r7.f(r5);
        r7.c(com.xiaomi.channel.commonutils.android.a.m167a(r9, r9.getPackageName()));
        r7.b(com.xiaomi.channel.commonutils.android.a.a(r9, r9.getPackageName()));
        r7.h(BuildConfig.VERSION_NAME);
        r7.a(BuildConfig.VERSION_CODE);
        r7.a(dj.c);
        int r15 = com.xiaomi.channel.commonutils.android.c.a();
        if (r15 < 0) goto L23;
        r7.c(r15);
    L23:
        dt r16 = new dt();
        r16.c(df.f861J.f298a);
        r16.b(a.m195a(r9).m196a());
        r16.d(r9.getPackageName());
        r16.a(ee.a(r7));
        r16.a(aw.a());
        ag.a(r9).a(r16, cz.i, null);
        return;
    L15:
        r4 = 0;
        goto L17
    }

    public static void removeDuplicateCache(Context r2, MiPushMessage r3) {
        if (r3.getExtra() == null) goto L5;
        String r0 = r3.getExtra().get("jobkey");
    L7:
        if (TextUtils.isEmpty(r0) == false) goto L9;
        r0 = r3.getMessageId();
    L9:
        ae.a(r2, r0);
        return;
    L5:
        r0 = null;
        goto L7
    }

    public static void reportMessageArrived(Context r5, MiPushMessage r6, boolean r7) {
        if (r6 != null) goto L5;
    L19:
        com.xiaomi.channel.commonutils.logger.b.m189a("do not ack message, message is null");
        return;
    L5:
        if (r6.getExtra() == null) goto L19;
        dl r2 = new dl();     // Catch: Throwable -> L12
        r2.b(a.m195a(r5).m196a());     // Catch: Throwable -> L12
        r2.a(r6.getMessageId());     // Catch: Throwable -> L12
        r2.a(Long.valueOf(r6.getExtra().get("__hybrid_message_ts")).longValue());     // Catch: Throwable -> L12
        r2.a(getDeviceStatus(r6, r7));     // Catch: Throwable -> L12
        if (TextUtils.isEmpty(r6.getTopic()) == true) goto L10;
        r2.c(r6.getTopic());     // Catch: Throwable -> L12
    L10:
        ag.a(r5).a(r2, cz.f, false, bj.a(PushMessageHelper.generateMessage(r6)));     // Catch: Throwable -> L12
        com.xiaomi.channel.commonutils.logger.b.b("MiPushClient4Hybrid ack mina message, messageId is " + r6.getMessageId());     // Catch: Throwable -> L12
    L14:
        r6.getExtra().remove("__hybrid_message_ts");
        r6.getExtra().remove("__hybrid_device_status");
        return;
    L12:
        th = move-exception;
        com.xiaomi.channel.commonutils.logger.b.a(th);     // Catch: Throwable -> L16
    L16:
        th = move-exception;
        r6.getExtra().remove("__hybrid_message_ts");
        r6.getExtra().remove("__hybrid_device_status");
        throw th;
    }

    public static void reportMessageClicked(Context r0, MiPushMessage r1) {
        MiPushClient.reportMessageClicked(r0, r1);
    }

    public static void setCallback(MiPushCallback r0) {
        sCallback = r0;
    }

    private static boolean shouldPullNotification(Context r4, String r5) {
        if (Math.abs(System.currentTimeMillis() - r4.getSharedPreferences("mipush_extra", 0).getLong("last_pull_notification_" + r5, -1)) <= 300000) goto L6;
        return true;
    L6:
        return false;
    }

    public static void unregisterPush(Context r4, String r5) {
        sRegisterTimeMap.remove(r5);
        a.C0702a r0 = a.m195a(r4).a(r5);
        if (r0 != null) goto L5;
        return;
    L5:
        ea r1 = new ea();
        r1.a(aw.a());
        r1.d(r5);
        r1.b(r0.f38a);
        r1.c(r0.c);
        r1.e(r0.b);
        dt r2 = new dt();
        r2.c(df.L.f298a);
        r2.b(a.m195a(r4).m196a());
        r2.d(r4.getPackageName());
        r2.a(ee.a(r1));
        r2.a(aw.a());
        ag.a(r4).a(r2, cz.i, null);
        a.m195a(r4).b(r5);
    }

    public static void uploadClearMessageData(Context r0, LinkedList<? extends Object> r1) {
        com.xiaomi.push.service.ag.a(r0, r1);
    }
}
