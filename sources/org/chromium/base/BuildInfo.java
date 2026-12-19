package org.chromium.base;

import android.app.UiModeManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.ChecksSdkIntAtLeast;
import org.chromium.base.annotations.CalledByNative;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes10.dex */
public class BuildInfo {
    private static PackageInfo m = null;
    private static boolean n = false;
    private static String o = "";
    public final String a;
    public final long b;
    public final String c;
    public final long d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final String k;
    public final boolean l;

    static /* synthetic */ class a {
    }

    private static class b {
        private static BuildInfo a;

        static {
            a = new BuildInfo(null);
        }

        static /* synthetic */ BuildInfo a() {
            return a;
        }
    }

    static {
    }

    private BuildInfo() {
        boolean r0 = true;
        n = true;
        Context r1 = c.d();     // Catch: PackageManager.NameNotFoundException -> L31
        String r2 = r1.getPackageName();     // Catch: PackageManager.NameNotFoundException -> L31
        PackageManager r3 = r1.getPackageManager();     // Catch: PackageManager.NameNotFoundException -> L31
        PackageInfo r5 = r3.getPackageInfo(r2, 0);     // Catch: PackageManager.NameNotFoundException -> L31
        long r6 = e(r5);     // Catch: PackageManager.NameNotFoundException -> L31
        this.b = r6;     // Catch: PackageManager.NameNotFoundException -> L31
        PackageInfo r8 = m;     // Catch: PackageManager.NameNotFoundException -> L31
        PackageInfo r9 = null;
        if (r8 == null) goto L6;
        this.c = r8.packageName;     // Catch: PackageManager.NameNotFoundException -> L31
        this.d = e(r8);     // Catch: PackageManager.NameNotFoundException -> L31
        this.e = d(m.versionName);     // Catch: PackageManager.NameNotFoundException -> L31
        m = null;     // Catch: PackageManager.NameNotFoundException -> L31
    L7:
        this.a = d(r3.getApplicationLabel(r5.applicationInfo));     // Catch: PackageManager.NameNotFoundException -> L31
        this.f = d(r3.getInstallerPackageName(this.c));     // Catch: PackageManager.NameNotFoundException -> L31
        r9 = r3.getPackageInfo("com.google.android.gms", 0);     // Catch: PackageManager.NameNotFoundException -> L10
    L11:
        if (r9 == null) goto L13;
        String r4 = String.valueOf(e(r9));     // Catch: PackageManager.NameNotFoundException -> L31
    L14:
        this.g = r4;     // Catch: PackageManager.NameNotFoundException -> L31
        String r7 = "true";
        r3.getPackageInfo("projekt.substratum", 0);     // Catch: PackageManager.NameNotFoundException -> L17
    L18:
        this.j = r7;     // Catch: PackageManager.NameNotFoundException -> L31
        String r10 = "Not Enabled";
        if (org.chromium.build.a.b != 0) goto L40;
    L23:
        this.k = r10;     // Catch: PackageManager.NameNotFoundException -> L31
        this.h = TextUtils.join(", ", Build.SUPPORTED_ABIS);     // Catch: PackageManager.NameNotFoundException -> L31
        String r11 = Build.FINGERPRINT;     // Catch: PackageManager.NameNotFoundException -> L31
        this.i = r11.substring(0, Math.min(r11.length(), TJ.FLAG_FORCESSE3));     // Catch: PackageManager.NameNotFoundException -> L31
        UiModeManager r12 = (UiModeManager) r1.getSystemService("uimode");     // Catch: PackageManager.NameNotFoundException -> L31
        if (r12 != null) goto L26;
    L28:
        r0 = false;
    L29:
        this.l = r0;     // Catch: PackageManager.NameNotFoundException -> L31
        return;
    L26:
        if (r12.getCurrentModeType() != 4) goto L28;
    L40:
        r10 = c.d().getString(org.chromium.build.a.b);     // Catch: Exception -> L22
    L22:
        r10 = "Not found";
    L17:
        r7 = "false";
        goto L18
    L13:
        r4 = "gms versionCode not available.";
        goto L14
    L6:
        this.c = r2;     // Catch: PackageManager.NameNotFoundException -> L31
        this.d = r6;     // Catch: PackageManager.NameNotFoundException -> L31
        this.e = d(r5.versionName);     // Catch: PackageManager.NameNotFoundException -> L31
    L31:
        e = move-exception;
        throw new RuntimeException(e);
    }

    /* synthetic */ BuildInfo(a r1) {
        this();
    }

    public static BuildInfo a() {
        return b.a();
    }

    @ChecksSdkIntAtLeast
    public static boolean b() {
        return Build.VERSION.CODENAME.equals("S");
    }

    public static boolean c() {
        String r0 = Build.TYPE;
        if ("eng".equals(r0) == false) goto L5;
    L8:
        return true;
    L5:
        if ("userdebug".equals(r0) == true) goto L8;
        return false;
    }

    private static String d(CharSequence r0) {
        if (r0 != null) goto L5;
        return "";
    L5:
        return r0.toString();
    }

    private static long e(PackageInfo r2) {
        if (Build.VERSION.SDK_INT < 28) goto L7;
        return org.chromium.base.compat.l.a(r2);
    L7:
        return r2.versionCode;
    }

    @CalledByNative
    private static String[] getAll() {
        BuildInfo r0 = a();
        String r1 = c.d().getPackageName();
        String[] r2 = new String[25];
        r2[0] = Build.BRAND;
        r2[1] = Build.DEVICE;
        r2[2] = Build.ID;
        r2[3] = Build.MANUFACTURER;
        r2[4] = Build.MODEL;
        r2[5] = String.valueOf(Build.VERSION.SDK_INT);
        r2[6] = Build.TYPE;
        r2[7] = Build.BOARD;
        r2[8] = r1;
        r2[9] = String.valueOf(r0.b);
        r2[10] = r0.a;
        r2[11] = r0.c;
        r2[12] = String.valueOf(r0.d);
        r2[13] = r0.e;
        r2[14] = r0.i;
        r2[15] = r0.g;
        r2[16] = r0.f;
        r2[17] = r0.h;
        r2[18] = o;
        r2[19] = r0.j;
        r2[20] = r0.k;
        r2[21] = String.valueOf(c.d().getApplicationInfo().targetSdkVersion);
        String r3 = "1";
        if (c() == false) goto L5;
        String r4 = "1";
    L6:
        r2[22] = r4;
        if (r0.l == true) goto L10;
        r3 = "0";
    L10:
        r2[23] = r3;
        r2[24] = Build.VERSION.INCREMENTAL;
        return r2;
    L5:
        r4 = "0";
        goto L6
    }
}
