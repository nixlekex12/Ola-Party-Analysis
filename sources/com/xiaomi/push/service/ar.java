package com.xiaomi.push.service;

import android.app.Notification;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.provider.Settings;
import android.text.TextUtils;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class ar {
    public static final a<String, String, String> a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static String f693a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final String[] f694a = null;
    public static final a<String, String, String> b = null;
    public static final a<String, String, String> c = null;
    public static final a<String, String, String> d = null;
    public static final a<String, String, String> e = null;

    public static class a<F, S, T> {
        F a;
        S b;
        T c;

        private a(F r1, S r2, T r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        /* synthetic */ a(Object r1, Object r2, Object r3, as r4) {
            this(r1, r2, r3);
        }
    }

    static {
        f694a = new String[]{"com.mi.globalbrowser", "com.android.browser"};
        String r2 = "canSound";
        as r3 = null;
        a = new a("setSound", r2, r2, r3);
        String r4 = "canVibrate";
        b = new a("setVibrate", r4, r4, r3);
        String r5 = "canLights";
        c = new a("setLights", r5, r5, r3);
        String r6 = "canShowOnKeyguard";
        d = new a("setShowOnKeyguard", r6, r6, r3);
        e = new a("setFloat", "canFloat", "canShowFloat", r3);
    }

    public static int a(ContentResolver r3) {
        return Settings.Global.getInt(r3, "user_aggregate", 0);
    L5:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.m189a("get user aggregate failed, " + e);
        return 0;
    }

    static int a(Context r0, String r1) {
        return com.xiaomi.channel.commonutils.android.a.b(r0, r1);
    }

    public static int a(Context r2, String r3, String r4, a<String, String, String> r5) {
        if (r5 != null) goto L12;
        return -1;
    L12:
        Bundle r6 = a(r2, r5.b, r3, r4, null);     // Catch: Exception -> L11
        if (r6 != null) goto L6;
        return -1;
    L6:
        if (r6.containsKey(r5.c) == false) goto L15;
        return r6.getBoolean(r5.c) ? 1 : 0;
    L15:
        return -1;
    L16:
        return -1;
    }

    private static Bundle a(Context r2, String r3, String r4, String r5, Bundle r6) {
        if (r2 == null) goto L15;
        if (TextUtils.isEmpty(r3) == true) goto L15;
        if (TextUtils.isEmpty(r4) == true) goto L15;
        Bundle r0 = new Bundle();
        r0.putString("package", r4);
        if (TextUtils.isEmpty(r5) == true) goto L10;
        r0.putString("channel_id", r5);
    L10:
        if (r6 == null) goto L13;
        r0.putAll(r6);
    L13:
        return r2.getContentResolver().call(Uri.parse("content://statusbar.notification"), r3, null, r0);
    L15:
        throw new IllegalArgumentException("call notification provider failed!");
    }

    public static <T> T a(Notification r0, String r1) {
        Bundle r2 = r0.extras;
        if (r2 != null) goto L9;
        return null;
    L9:
        return (T) r2.get(r1);
    L11:
        return null;
    }

    public static <T> T a(Object r2, String r3, T r4) {
        Object r0 = null;
    L15:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.m189a("get value error " + e);
    L17:
        if (r0 != null) goto L20;
        return r4;
    L20:
        return (T) r0;
    L4:
        if ((r2 instanceof Notification) == false) goto L8;
        Object r5 = a((Notification) r2, r3);     // Catch: Exception -> L15
    L6:
        r0 = r5;
        goto L17
    L8:
        if ((r2 instanceof Map) == false) goto L11;
        r5 = ((Map) r2).get(r3);     // Catch: Exception -> L15
        goto L6
    L11:
        if ((r2 instanceof Bundle) == false) goto L13;
        r5 = ((Bundle) r2).get(r3);     // Catch: Exception -> L15
        goto L6
    L13:
        com.xiaomi.channel.commonutils.logger.b.m189a("not support get value from classType:" + r2);     // Catch: Exception -> L15
        goto L17
    }

    public static String a(Notification r2) {
        Bundle r0 = r2.extras;
        if (r0 == null) goto L10;
        CharSequence r1 = r0.getCharSequence("android.title");
        if (TextUtils.isEmpty(r1) == false) goto L8;
        r1 = r2.extras.getCharSequence("android.title.big");
    L8:
        if (TextUtils.isEmpty(r1) == false) goto L11;
        r1 = r2.extras.getCharSequence("mipush.customTitle");
    L11:
        if (r1 != null) goto L15;
        return "";
    L15:
        return r1.toString();
    L10:
        r1 = null;
        goto L11
    }

    public static String a(Object r2) {
        return (String) a(r2, "msg_busi_type", "");
    }

    static void a(Notification r3, int r4) {
        Bundle r0 = r3.extras;     // Catch: Exception -> L9
        if (r0 == null) goto L5;
        r0.putInt("miui.messageCount", r4);     // Catch: Exception -> L9
    L5:
        Object r5 = com.xiaomi.push.z.a(r3, "extraNotification");     // Catch: Exception -> L9
        if (r5 == null) goto L12;
        com.xiaomi.push.z.a(r5, "setMessageCount", new Object[]{Integer.valueOf(r4)});     // Catch: Exception -> L9
        return;
    L12:
        return;
    }

    static void a(Notification r2, int r3, int r4) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.extras != null) goto L6;
        r2.extras = new Bundle();
    L6:
        r2.extras.putInt("is_priority", r3);
        r2.extras.putInt("mipush_class", r4);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    static void m647a(Notification r3, String r4) {
        Bundle r0 = r3.extras;     // Catch: Exception -> L9
        if (r0 == null) goto L5;
        r0.putString(HiAnalyticsConstant.BI_KEY_TARGET_PACKAGE, r4);     // Catch: Exception -> L9
    L5:
        Object r5 = com.xiaomi.push.z.a(r3, "extraNotification");     // Catch: Exception -> L9
        if (r5 == null) goto L12;
        com.xiaomi.push.z.a(r5, "setTargetPkg", new Object[]{r4});     // Catch: Exception -> L9
        return;
    L12:
        return;
    }

    static void a(Notification r3, boolean r4) {
        Bundle r0 = r3.extras;     // Catch: Exception -> L9
        if (r0 == null) goto L5;
        r0.putBoolean("miui.enableFloat", r4);     // Catch: Exception -> L9
    L5:
        Object r5 = com.xiaomi.push.z.a(r3, "extraNotification");     // Catch: Exception -> L9
        if (r5 == null) goto L12;
        com.xiaomi.push.z.a(r5, "setEnableFloat", new Object[]{Boolean.valueOf(r4)});     // Catch: Exception -> L9
        return;
    L12:
        return;
    }

    static void a(Context r4, Intent r5) {
        int r0 = -1;
    L3:
        if (r0 >= 0) goto L5;
        String r1 = f693a;
    L7:
        if (TextUtils.isEmpty(r1) == true) goto L14;
        r5.setPackage(r1);
        if (r4.getPackageManager().resolveActivity(r5, 65536) == null) goto L14;
    L17:
        r5.setPackage(r1);
        f693a = r1;
        return;
    L12:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.m189a("not found xm browser:" + e);
    L14:
        r0 = r0 + 1;
        if (r0 < f694a.length) goto L3;
        r1 = null;
        goto L17
    L5:
        r1 = f694a[r0];
        goto L7
    }

    public static void a(Map<String, String> r1, Bundle r2, String r3) {
        if (r1 == null) goto L12;
        if (r2 == null) goto L12;
        if (TextUtils.isEmpty(r3) == true) goto L12;
        if (TextUtils.isEmpty(r1.get(r3)) == false) goto L10;
        r2.remove(r3);
        return;
    L10:
        r2.putString(r3, r1.get(r3));
        return;
    L12:
        com.xiaomi.channel.commonutils.logger.b.m189a("cp map to b fail:" + r3);
    }

    public static boolean a(Notification.Builder r2, boolean r3) {
        if (Build.VERSION.SDK_INT >= 26) goto L5;
        com.xiaomi.channel.commonutils.logger.b.b("not support setGroupAlertBehavior");
        return false;
    L5:
        if (r3 == false) goto L7;
        int r4 = 2;
    L8:
        androidx.core.app.o0.a(r2, r4);
        return true;
    L7:
        r4 = 1;
        goto L8
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m648a(ContentResolver r2) {
        int r3 = a(r2);
        if (r3 != 1) goto L5;
        return true;
    L5:
        if (r3 == 2) goto L10;
        return false;
    L10:
        return true;
    }

    public static boolean a(Context r2, String r3, String r4, a<String, String, String> r5, boolean r6) {
        if (r5 != null) goto L8;
    L5:
        return false;
    L8:
        Bundle r0 = new Bundle();     // Catch: Exception -> L7
        r0.putBoolean(r5.c, r6);     // Catch: Exception -> L7
        a(r2, r5.a, r3, r4, r0);     // Catch: Exception -> L7
        return true;
    }

    public static boolean a(Map<String, String> r2) {
        return Boolean.parseBoolean((String) a(r2, "not_suppress", "true"));
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static Notification.Action[] m649a(Notification r2) {
        Notification.Action[] r0 = r2.actions;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Bundle r3 = r2.extras;
        if (r3 == null) goto L11;
        Parcelable[] r4 = r3.getParcelableArray("mipush.customActions");
        if (r4 != null) goto L10;
        return null;
    L10:
        return (Notification.Action[]) Arrays.copyOf(r4, r4.length, Notification.Action[].class);
    L11:
        return null;
    }

    public static String b(Notification r2) {
        Bundle r0 = r2.extras;
        if (r0 == null) goto L10;
        CharSequence r1 = r0.getCharSequence("android.text");
        if (TextUtils.isEmpty(r1) == false) goto L8;
        r1 = r2.extras.getCharSequence("android.bigText");
    L8:
        if (TextUtils.isEmpty(r1) == false) goto L11;
        r1 = r2.extras.getCharSequence("mipush.customContent");
    L11:
        if (r1 != null) goto L15;
        return "";
    L15:
        return r1.toString();
    L10:
        r1 = null;
        goto L11
    }

    public static void b(Notification r3, boolean r4) {
        Bundle r0 = r3.extras;     // Catch: Exception -> L9
        if (r0 == null) goto L5;
        r0.putBoolean("miui.enableKeyguard", r4);     // Catch: Exception -> L9
    L5:
        Object r5 = com.xiaomi.push.z.a(r3, "extraNotification");     // Catch: Exception -> L9
        if (r5 == null) goto L12;
        com.xiaomi.push.z.a(r5, "setEnableKeyguard", new Object[]{Boolean.valueOf(r4)});     // Catch: Exception -> L9
        return;
    L12:
        return;
    }

    public static String c(Notification r3) {
        String r0 = null;
        Bundle r1 = r3.extras;     // Catch: Exception -> L13
        if (r1 == null) goto L7;
        r0 = r1.getString(HiAnalyticsConstant.BI_KEY_TARGET_PACKAGE);     // Catch: Exception -> L13
    L7:
        if (TextUtils.isEmpty(r0) == false) goto L16;
        Object r4 = com.xiaomi.push.z.a(r3, "extraNotification");     // Catch: Exception -> L13
        if (r4 == null) goto L17;
        return (String) com.xiaomi.push.z.a(r4, "getTargetPkg", new Object[0]);
    L17:
        return r0;
    L16:
        return r0;
    L18:
        return r0;
    }
}
