package com.xiaomi.channel.commonutils.android;

import android.annotation.TargetApi;
import android.app.AppOpsManager;
import android.app.NotificationManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.text.TextUtils;
import androidx.core.app.t0;
import com.huawei.hms.api.ConnectionResult;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.xiaomi.push.z;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes4.dex */
public class a {
    private static InterfaceC0701a a;

    /* JADX INFO: renamed from: com.xiaomi.channel.commonutils.android.a$a, reason: collision with other inner class name */
    public interface InterfaceC0701a {
        boolean a(Context r1, String r2);

        boolean b(Context r1, String r2);
    }

    public static final enum b extends Enum<b> {
        public static final b a = null;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private static final /* synthetic */ b[] f10a = null;
        public static final b b = null;
        public static final b c = null;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private final int f11a;

        static {
            b r0 = new b(GrsBaseInfo.CountryCodeSource.UNKNOWN, 0, 0);
            a = r0;
            b r1 = new b("ALLOWED", 1, 1);
            b = r1;
            b r3 = new b("NOT_ALLOWED", 2, 2);
            c = r3;
            f10a = new b[]{r0, r1, r3};
        }

        private b(String r1, int r2, int r3) {
            super(r1, r2);
            this.f11a = r3;
        }

        public static b valueOf(String r1) {
            return (b) Enum.valueOf(b.class, r1);
        }

        public static b[] values() {
            return (b[]) f10a.clone();
        }

        public int a() {
            return this.f11a;
        }
    }

    static {
    }

    public static int a(Context r2) {
        if (r2 != null) goto L13;
        return 0;
    L13:
        ApplicationInfo r3 = r2.getPackageManager().getApplicationInfo("com.android.systemui", TJ.FLAG_FORCESSE3);     // Catch: PackageManager.NameNotFoundException -> L12
        if (r3 == null) goto L15;
        Bundle r4 = r3.metaData;     // Catch: PackageManager.NameNotFoundException -> L12
        if (r4 == null) goto L16;
        return r4.getInt("SupportForPushVersionCode");
    L16:
        return 0;
    L15:
        return 0;
    L17:
        return 0;
    }

    public static int a(Context r1, String r2) {
        PackageInfo r3 = r1.getPackageManager().getPackageInfo(r2, 16384);     // Catch: Exception -> L4
    L5:
        if (r3 != null) goto L11;
        return 0;
    L11:
        return r3.versionCode;
    L4:
        r3 = null;
        goto L5
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private static ApplicationInfo m165a(Context r1, String r2) {
        if (r2.equals(r1.getPackageName()) == true) goto L11;
        return r1.getPackageManager().getApplicationInfo(r2, 0);
    L7:
        com.xiaomi.channel.commonutils.logger.b.m189a("not found app info " + r2);
        return null;
    L11:
        return r1.getApplicationInfo();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static Drawable m166a(Context r2, String r3) {
        ApplicationInfo r4 = m165a(r2, r3);
        Drawable r0 = null;
        if (r4 != null) goto L14;
    L10:
        if (r0 == null) goto L13;
        return r0;
    L13:
        return new ColorDrawable(0);
    L14:
        r0 = r4.loadIcon(r2.getPackageManager());     // Catch: Exception -> L8
        if (r0 != null) goto L10;
        r0 = r4.loadLogo(r2.getPackageManager());     // Catch: Exception -> L8
    L8:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.m189a("get app icon drawable failed, " + e);
        goto L10
    }

    private static b a(Context r5, ApplicationInfo r6) {
        int r0 = Build.VERSION.SDK_INT;
        if (r6 == null) goto L29;
        if (r0 < 24) goto L29;
        Boolean r1 = null;
    L24:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.m189a("are notifications enabled error " + e);
    L27:
        return b.a;
    L10:
        if (r6.packageName.equals(r5.getPackageName()) == false) goto L13;
        r1 = Boolean.valueOf(t0.a((NotificationManager) r5.getSystemService(RemoteMessageConst.NOTIFICATION)));     // Catch: Exception -> L24
    L18:
        if (r1 == null) goto L27;
        if (r1.booleanValue() == false) goto L23;
        return b.b;
    L23:
        return b.c;
    L13:
        if (r0 < 29) goto L15;
        Object r7 = z.a(r5.getSystemService(RemoteMessageConst.NOTIFICATION), "getService", new Object[0]);     // Catch: Exception -> L24
    L16:
        if (r7 == null) goto L18;
        r1 = (Boolean) z.b(r7, "areNotificationsEnabledForPackage", new Object[]{r6.packageName, Integer.valueOf(r6.uid)});     // Catch: Exception -> L24
        goto L18
    L15:
        r7 = r5.getSystemService("security");     // Catch: Exception -> L24
    L29:
        return b.a;
    }

    @TargetApi(ConnectionResult.SERVICE_MISSING_PERMISSION)
    public static b a(Context r6, String r7, boolean r8) {
        if (r6 == null) goto L38;
        if (TextUtils.isEmpty(r7) == true) goto L38;
    L33:
        th = move-exception;
        com.xiaomi.channel.commonutils.logger.b.m189a("get app op error " + th);
    L36:
        return b.a;
    L7:
        if (r7.equals(r6.getPackageName()) == false) goto L9;
        ApplicationInfo r0 = r6.getApplicationInfo();     // Catch: Throwable -> L33
    L10:
        b r2 = a(r6, r0);     // Catch: Throwable -> L33
        b r3 = b.a;     // Catch: Throwable -> L33
        if (r2 == r3) goto L13;
        return r2;
    L13:
        Integer r4 = (Integer) z.a(AppOpsManager.class, "OP_POST_NOTIFICATION");     // Catch: Throwable -> L33
        if (r4 != null) goto L16;
        return r3;
    L16:
        Integer r9 = (Integer) z.a((AppOpsManager) r6.getSystemService("appops"), "checkOpNoThrow", new Object[]{r4, Integer.valueOf(r0.uid), r7});     // Catch: Throwable -> L33
        int r10 = (Integer) z.a(AppOpsManager.class, "MODE_ALLOWED");     // Catch: Throwable -> L33
        int r5 = (Integer) z.a(AppOpsManager.class, "MODE_IGNORED");     // Catch: Throwable -> L33
        com.xiaomi.channel.commonutils.logger.b.b(String.format("get app mode %s|%s|%s", new Object[]{r9, r10, r5}));     // Catch: Throwable -> L33
        if (r10 != null) goto L19;
        r10 = 0;     // Catch: Throwable -> L33
    L19:
        if (r5 != null) goto L21;
        r5 = 1;     // Catch: Throwable -> L33
    L21:
        if (r9 == null) goto L36;
        if (r8 == false) goto L29;
        if (r9.equals(r5) == true) goto L27;
        return b.b;
    L27:
        return b.c;
    L29:
        if (r9.equals(r10) == false) goto L32;
        return b.b;
    L32:
        return b.c;
    L9:
        r0 = r6.getPackageManager().getApplicationInfo(r7, 0);     // Catch: Throwable -> L33
    L38:
        return b.a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static String m167a(Context r1, String r2) {
        PackageInfo r3 = r1.getPackageManager().getPackageInfo(r2, 16384);     // Catch: Exception -> L4
    L5:
        if (r3 != null) goto L11;
        return "1.0";
    L11:
        return r3.versionName;
    L4:
        r3 = null;
        goto L5
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m168a(Context r2, String r3) {
        if (r2 != null) goto L5;
        return false;
    L5:
        if (TextUtils.isEmpty(r3) == false) goto L8;
        return false;
    L8:
        if (f.m179a() == false) goto L10;
        InterfaceC0701a r1 = a;
        if (r1 != null) goto L14;
        return false;
    L14:
        if (r1.a(r2, r3) == false) goto L19;
        return true;
    L19:
        return false;
    L10:
        return r2.getPackageName().equals(r3);
    }

    public static int b(Context r0, String r1) {
        ApplicationInfo r2 = m165a(r0, r1);
        if (r2 == null) goto L7;
        int r3 = r2.icon;
        if (r3 == 0) goto L10;
        return r3;
    L10:
        return r2.logo;
    L7:
        return 0;
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public static String m169b(Context r1, String r2) {
        PackageManager r3 = r1.getPackageManager();     // Catch: PackageManager.NameNotFoundException -> L9
        PackageInfo r0 = r3.getPackageInfo(r2, 0);     // Catch: PackageManager.NameNotFoundException -> L9
        if (r0 == null) goto L12;
        ApplicationInfo r4 = r0.applicationInfo;     // Catch: PackageManager.NameNotFoundException -> L9
        if (r4 == null) goto L13;
        return r3.getApplicationLabel(r4).toString();
    L13:
        return r2;
    L12:
        return r2;
    L14:
        return r2;
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public static boolean m170b(Context r1, String r2) {
        InterfaceC0701a r0 = a;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.b(r1, r2) == false) goto L7;
        return true;
    }

    public static boolean c(Context r3, String r4) {
        if (r3 != null) goto L4;
        return false;
    L4:
        if (TextUtils.isEmpty(r4) == true) goto L14;
        if (Settings.Secure.getInt(r3.getContentResolver(), "freeform_window_state", -1) < 0) goto L15;
        return r4.equals(Settings.Secure.getString(r3.getContentResolver(), "freeform_package_name"));
    L15:
        return false;
    L16:
        return false;
    L14:
        return false;
    }
}
