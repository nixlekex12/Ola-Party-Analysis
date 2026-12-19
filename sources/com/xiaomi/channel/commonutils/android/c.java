package com.xiaomi.channel.commonutils.android;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.PowerManager;
import android.provider.Settings;
import android.text.TextUtils;
import com.xiaomi.push.ad;
import com.xiaomi.push.z;

/* JADX INFO: loaded from: classes4.dex */
public class c {
    private static String a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final String[] f12a = null;
    private static String b;
    private static String c;

    static {
        f12a = new String[]{"--", "a-", "u-", "v-", "o-", "g-"};
    }

    @TargetApi(17)
    public static int a() {
        Object r0 = z.a("android.os.UserHandle", "myUserId", new Object[0]);
        if (r0 != null) goto L7;
        return -1;
    L7:
        return ((Integer) Integer.class.cast(r0)).intValue();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private static String m171a() {
        String[] r0 = f12a;
        if (5 < r0.length) goto L7;
        return r0[0];
    L7:
        return r0[5];
    }

    public static String a(Context r2) {
        if (b != null) goto L6;
        b = m171a() + ad.b(c(r2));
    L6:
        return b;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m172a(Context r3) {
        return !d.a(r3).m175a();
    L6:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.m189a("failure to read gaid limit:" + e.getMessage());
        return true;
    }

    public static boolean a(Context r4, String r5) {
        PackageInfo r6 = (PackageInfo) z.a(r4.getPackageManager(), "getPackageInfoAsUser", new Object[]{r5, 0, 999});
        if (r6 == null) goto L10;
        ApplicationInfo r7 = r6.applicationInfo;
        if (r7 == null) goto L10;
        int r8 = r7.flags;
        if ((r8 & 2097152) == 2097152) goto L9;
        return false;
    L9:
        if ((r8 & 8388608) != 8388608) goto L10;
        return false;
    L10:
        return true;
    }

    public static boolean a(String r5) {
        if (TextUtils.isEmpty(r5) == false) goto L5;
        return false;
    L5:
        String[] r0 = f12a;
        int r2 = r0.length;
        int r3 = 0;
    L6:
        if (r3 >= r2) goto L12;
        if (r5.startsWith(r0[r3]) == true) goto L9;
        r3 = r3 + 1;
        goto L6
    L9:
        return true;
    L12:
        return false;
    }

    public static String b(Context r3) {
        if (m172a(r3) == true) goto L10;
        return null;
    L10:
        return d.a(r3).a();
    L7:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.m189a("failure to get gaid:" + e.getMessage());
        return null;
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public static boolean m173b(Context r3) {
        Intent r4 = r3.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (r4 == null) goto L10;
        int r5 = r4.getIntExtra("status", -1);
        if (r5 == 2) goto L9;
        if (r5 == 5) goto L9;
        return false;
    L9:
        return true;
    L10:
        return false;
    }

    public static String c(Context r2) {
        String r0 = a;
        if (r0 == null) goto L11;
        return r0;
    L11:
        a = Settings.Secure.getString(r2.getContentResolver(), "android_id");     // Catch: Throwable -> L7
    L10:
        return a;
    L7:
        th = move-exception;
        com.xiaomi.channel.commonutils.logger.b.m189a("failure to get androidId: " + th);
        goto L10
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public static boolean m174c(Context r1) {
        PowerManager r2 = (PowerManager) r1.getSystemService("power");
        if (r2 != null) goto L5;
    L8:
        return true;
    L5:
        if (r2.isScreenOn() == true) goto L8;
        return false;
    }

    public static synchronized String d(Context r2) {
        monitor-enter(c.class);
        String r1 = c;     // Catch: Throwable -> L11
        if (r1 == null) goto L8;
        monitor-exit(c.class);
        return r1;
    L8:
        String r3 = ad.b(c(r2));     // Catch: Throwable -> L11
        c = r3;     // Catch: Throwable -> L11
        monitor-exit(c.class);
        return r3;
    L11:
        th = move-exception;
        throw th;
    }

    public static synchronized String e(Context r1) {
        monitor-enter(c.class);
        String r2 = ad.b(c(r1));     // Catch: Throwable -> L7
        monitor-exit(c.class);
        return r2;
    L7:
        th = move-exception;
        throw th;
    }
}
