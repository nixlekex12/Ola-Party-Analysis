package com.xiaomi.push.service;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.xiaomi.push.di;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class am {
    private static final boolean a = false;

    static {
        a = Log.isLoggable("NCHelper", 3);
    }

    private static int a(NotificationChannel r3) {
        int r0 = 0;
        r0 = ((Integer) com.xiaomi.push.z.b(r3, "getUserLockedFields", new Object[0])).intValue();     // Catch: Exception -> L7
        if (a == false) goto L9;
        a("isUserLockedChannel:" + r0 + " " + r3);     // Catch: Exception -> L7
    L9:
        return r0;
    L7:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.m190a("NCHelper", "is user locked error" + e);
        goto L9
    }

    @TargetApi(AvailableCode.ERROR_NO_ACTIVITY)
    private static NotificationChannel a(String r3, NotificationChannel r4) {
        NotificationChannel r0 = new NotificationChannel(r3, com.google.android.gms.common.a.a(r4), androidx.browser.trusted.e.a(r4));
        i0.a(r0, h0.a(r4));
        k0.a(r0, j0.a(r4));
        m0.a(r0, l0.a(r4));
        a0.a(r0, n0.a(r4), b0.a(r4));
        g0.a(r0, f0.a(r4));
        return r0;
    }

    private static SharedPreferences a(Context r2) {
        return r2.getSharedPreferences("mipush_channel_copy_sp", 0);
    }

    @TargetApi(AvailableCode.ERROR_NO_ACTIVITY)
    public static String a(aq r4, String r5, CharSequence r6, String r7, int r8, int r9, String r10, String r11) {
        String r0 = r4.m643a(r5);
        boolean r1 = a;
        if (r1 == false) goto L5;
        a("createChannel: appChannelId:" + r0 + " serverChannelId:" + r5 + " serverChannelName:" + r6 + " serverChannelDesc:" + r7 + " serverChannelNotifyType:" + r8 + " serverChannelName:" + r6 + " serverChannelImportance:" + r9 + " channelSoundStr:" + r10 + " channelPermissions:" + r11);
    L5:
        NotificationChannel r12 = new NotificationChannel(r0, r6, r9);
        i0.a(r12, r7);
        boolean r13 = false;
        if ((r8 & 2) == 0) goto L8;
        boolean r14 = true;
    L9:
        k0.a(r12, r14);
        if ((r8 & 4) == 0) goto L12;
        r13 = true;
    L12:
        m0.a(r12, r13);
        if ((r8 & 1) != 0) goto L15;
        a0.a(r12, null, null);
    L20:
        if (r1 == false) goto L22;
        a("create channel:" + r12);
    L22:
        a(r4, r12, r11);
        return r0;
    L15:
        if (TextUtils.isEmpty(r10) == true) goto L20;
        if (r10.startsWith("android.resource://" + r4.m642a()) == false) goto L20;
        a0.a(r12, Uri.parse(r10), Notification.AUDIO_ATTRIBUTES_DEFAULT);
        goto L20
    L8:
        r14 = false;
        goto L9
    }

    @SuppressLint({"WrongConstant"})
    @TargetApi(AvailableCode.ERROR_NO_ACTIVITY)
    static void a(Context r4, aq r5, NotificationChannel r6, int r7, String r8) {
        if (r7 > 0) goto L4;
        r5.a(r6);
        return;
    L4:
        if (com.xiaomi.channel.commonutils.android.a.a(r4) < 2) goto L6;
        int r9 = e.a(r4.getPackageName(), r8);
    L7:
        NotificationChannel r10 = a(d0.a(r6), r6);
        if ((r7 & 32) == 0) goto L14;
        if (n0.a(r6) == null) goto L12;
        a0.a(r10, null, null);
        goto L14
    L12:
        a0.a(r10, Settings.System.DEFAULT_NOTIFICATION_URI, Notification.AUDIO_ATTRIBUTES_DEFAULT);
    L14:
        if ((r7 & 16) == 0) goto L20;
        if (j0.a(r6) == false) goto L18;
        k0.a(r10, false);
        goto L20
    L18:
        k0.a(r10, true);
    L20:
        if ((r7 & 8) == 0) goto L26;
        if (l0.a(r6) == false) goto L24;
        m0.a(r10, false);
        goto L26
    L24:
        m0.a(r10, true);
    L26:
        if ((r7 & 4) == 0) goto L32;
        int r0 = androidx.browser.trusted.e.a(r6) - 1;
        if (r0 > 0) goto L30;
        r0 = 2;
    L30:
        c0.a(r10, r0);
    L32:
        if ((r7 & 2) == 0) goto L34;
        g0.a(r10, f0.a(r6) - 1);
    L34:
        r5.a(r10);
        r5.a(r6, true);
        e.a(r5.m642a(), d0.a(r6), r9, 0);
        return;
    L6:
        r9 = 0;
        goto L7
    }

    public static void a(Context r1, String r2) {
        if (com.xiaomi.channel.commonutils.android.f.m180a(r1) == true) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r2) == true) goto L9;
        c(r1, r2);
        e.a(r1, r2);
        return;
    }

    private static void a(Context r2, List<String> r3) {
        if (a == false) goto L6;
        a("deleteCopiedChannelRecord:" + r3);
    L6:
        if (r3.isEmpty() == true) goto L14;
        SharedPreferences.Editor r4 = a(r2).edit();
        Iterator<String> r5 = r3.iterator();
    L9:
        if (r5.hasNext() == false) goto L11;
        r4.remove(r5.next());
        goto L9
    L11:
        r4.apply();
        return;
    }

    static void a(di r3) {
        if (r3 == null) goto L9;
        Map<String, String> r0 = r3.f333a;
        if (r0 != null) goto L6;
        return;
    L6:
        if (r0.containsKey("REMOVE_CHANNEL_MARK") == false) goto L11;
        r3.f329a = 0;
        r3.f333a.remove("channel_id");
        r3.f333a.remove("channel_importance");
        r3.f333a.remove("channel_name");
        r3.f333a.remove("channel_description");
        r3.f333a.remove("channel_perm");
        com.xiaomi.channel.commonutils.logger.b.m189a("delete channel info by:" + r3.f333a.get("REMOVE_CHANNEL_MARK"));
        r3.f333a.remove("REMOVE_CHANNEL_MARK");
        return;
    L11:
        return;
    }

    @TargetApi(AvailableCode.ERROR_NO_ACTIVITY)
    private static void a(aq r13, NotificationChannel r14, String r15) {
        Context r0 = r13.m641a();
        String r3 = d0.a(r14);
        String r1 = aq.a(r3, r13.m642a());
        boolean r2 = a;
        if (r2 == false) goto L6;
        a("appChannelId:" + r3 + " oldChannelId:" + r1);
    L6:
        if (com.xiaomi.channel.commonutils.android.f.m180a(r0) == true) goto L8;
    L41:
        NotificationChannel r4 = r13.m640a(r3);
        if (r2 == false) goto L44;
        a("elseLogic getNotificationChannel:" + r4);
    L44:
        if (r4 != null) goto L46;
        r13.a(r14);
    L46:
        int r5 = 0;
        char r9 = 0;
    L47:
        if (r9 == 1) goto L52;
        if (r9 == 4) goto L52;
        if (r9 == 3) goto L52;
        boolean r6 = false;
    L53:
        e.a(r13.m641a(), r13.m642a(), r3, androidx.browser.trusted.e.a(r14), r15, r6, r5);
        return;
    L52:
        r6 = true;
        goto L53
    L8:
        if (TextUtils.equals(r3, r1) == true) goto L41;
        NotificationManager r7 = (NotificationManager) r0.getSystemService(RemoteMessageConst.NOTIFICATION);
        NotificationChannel r10 = androidx.browser.trusted.d.a(r7, r1);
        NotificationChannel r11 = r13.m640a(r3);
        if (r2 == false) goto L12;
        a("xmsfChannel:" + r10);
        a("appChannel:" + r11);
    L12:
        if (r10 == null) goto L24;
        NotificationChannel r12 = a(r3, r10);
        if (r2 == false) goto L16;
        a("copyXmsf copyXmsfChannel:" + r12);
    L16:
        if (r11 == null) goto L22;
        int r8 = a(r11);
        if (r8 != 0) goto L20;
        boolean r16 = true;
    L21:
        r13.a(r12, r16);
        r9 = 3;
    L23:
        b(r0, r3);
        e0.a(r7, r1);
    L40:
        r5 = r8;
        goto L47
    L20:
        r16 = false;
        goto L21
    L22:
        r8 = a(r10);
        a(r0, r13, r12, r8, d0.a(r10));
        r9 = 4;
        goto L23
    L24:
        if (r11 != null) goto L26;
        if (r2 == false) goto L39;
        a("appHack createNotificationChannel:" + r14);
    L39:
        r13.a(r14);
        r8 = 0;
        r9 = 1;
        goto L40
    L26:
        if (m632a(r0, r3) == false) goto L28;
    L36:
        r8 = 0;
        r9 = 0;
        goto L40
    L28:
        if (a(r14, r11) == false) goto L36;
        if (r2 == false) goto L31;
        a("appHack updateNotificationChannel:" + r14);
    L31:
        r8 = a(r11);
        if (r8 != 0) goto L34;
        boolean r17 = true;
    L35:
        r13.a(r14, r17);
        r9 = 2;
        goto L40
    L34:
        r17 = false;
        goto L35
    }

    private static void a(String r1) {
        com.xiaomi.channel.commonutils.logger.b.m190a("NCHelper", r1);
    }

    @TargetApi(AvailableCode.ERROR_NO_ACTIVITY)
    private static boolean a(NotificationChannel r5, NotificationChannel r6) {
        boolean r0 = false;
        if (r5 == null) goto L54;
        if (r6 == null) goto L54;
        boolean r2 = true;
        if (TextUtils.equals(com.google.android.gms.common.a.a(r5), com.google.android.gms.common.a.a(r6)) == false) goto L9;
        boolean r1 = false;
    L14:
        if (TextUtils.equals(h0.a(r5), h0.a(r6)) == true) goto L20;
        if (a == false) goto L18;
        a("appHack channelConfigLowerCompare:getDescription");
    L18:
        r1 = true;
    L20:
        if (androidx.browser.trusted.e.a(r5) == androidx.browser.trusted.e.a(r6)) goto L26;
        c0.a(r5, Math.min(androidx.browser.trusted.e.a(r5), androidx.browser.trusted.e.a(r6)));
        if (a == false) goto L24;
        a("appHack channelConfigLowerCompare:getImportance  " + androidx.browser.trusted.e.a(r5) + " " + androidx.browser.trusted.e.a(r6));
    L24:
        r1 = true;
    L26:
        if (j0.a(r5) == j0.a(r6)) goto L32;
        k0.a(r5, false);
        if (a == false) goto L30;
        a("appHack channelConfigLowerCompare:enableVibration");
    L30:
        r1 = true;
    L32:
        if (l0.a(r5) == l0.a(r6)) goto L38;
        m0.a(r5, false);
        if (a == false) goto L36;
        a("appHack channelConfigLowerCompare:enableLights");
    L36:
        r1 = true;
    L38:
        if (n0.a(r5) != null) goto L40;
        boolean r3 = false;
    L42:
        if (n0.a(r6) == null) goto L45;
        r0 = true;
    L45:
        if (r3 == r0) goto L49;
        a0.a(r5, null, null);
        if (a == false) goto L51;
        a("appHack channelConfigLowerCompare:setSound");
    L51:
        if (a == false) goto L53;
        a("appHack channelConfigLowerCompare:isDifferent:" + r2);
    L53:
        return r2;
    L49:
        r2 = r1;
        goto L51
    L40:
        r3 = true;
        goto L42
    L9:
        if (a == false) goto L11;
        a("appHack channelConfigLowerCompare:getName");
    L11:
        r1 = true;
    L54:
        return false;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private static boolean m632a(Context r3, String r4) {
        if (a == false) goto L6;
        a("checkCopeidChannel:newFullChannelId:" + r4 + "  " + a(r3).getBoolean(r4, false));
    L6:
        return a(r3).getBoolean(r4, false);
    }

    private static void b(Context r2, String r3) {
        if (a == false) goto L5;
        a("recordCopiedChannel:" + r3);
    L5:
        a(r2).edit().putBoolean(r3, true).apply();
    }

    private static void c(Context r5, String r6) {
        aq r7 = aq.a(r5, r6);     // Catch: Exception -> L12
        Set<String> r0 = a(r5).getAll().keySet();     // Catch: Exception -> L12
        ArrayList r1 = new ArrayList();     // Catch: Exception -> L12
        Iterator<String> r2 = r0.iterator();     // Catch: Exception -> L12
    L4:
        if (r2.hasNext() == false) goto L10;
        String r3 = r2.next();     // Catch: Exception -> L12
        if (r7.m645a(r3) == false) goto L4;
        r1.add(r3);     // Catch: Exception -> L12
        if (a == false) goto L4;
        a("delete channel copy record:" + r3);     // Catch: Exception -> L12
        goto L4
    L10:
        a(r5, r1);     // Catch: Exception -> L12
        return;
    }
}
