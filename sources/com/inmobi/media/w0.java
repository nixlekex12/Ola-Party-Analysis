package com.inmobi.media;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes4.dex */
public final class w0 {

    @NotNull
    public static final w0 a = null;

    @Nullable
    public static String b;

    @Nullable
    public static String c;

    @Nullable
    public static String d;

    @Nullable
    public static String e;

    @NotNull
    public static final Map<String, String> f = null;
    public static byte g;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        w0 r0 = new w0();
        a = r0;
        f = new HashMap();
        byte r1 = 2;
        g = 2;
        r0.a(vc.d());
        if (Build.VERSION.SDK_INT < 23) goto L7;
        r1 = !com.google.android.gms.ads.internal.util.c.a(com.google.android.gms.ads.internal.util.b.a());
        goto L9
    L7:
        r1 = 0;
    L9:
        g = r1;
        String r2 = b;
        if (r2 == null) goto L13;
        ((HashMap) f).put("u-appbid", r2);
    L13:
        String r3 = e;
        if (r3 == null) goto L17;
        ((HashMap) f).put("u-appdnm", r3);
    L17:
        String r4 = d;
        if (r4 == null) goto L21;
        ((HashMap) f).put("u-appver", r4);
    L21:
        Map<String, String> r5 = f;
        HashMap r6 = (HashMap) r5;
        r6.put("u-appsecure", String.valueOf(g));
    }

    public w0() {
    }

    @Nullable
    public final String a() {
        return c;
    }

    @SuppressLint({"NewApi"})
    public final void a(Context r6) {
        String r0 = null;
        if (r6 != null) goto L34;
        PackageManager r1 = null;
    L7:
        if (r1 != null) goto L9;
        ApplicationInfo r3 = null;
    L10:
        if (r3 == null) goto L12;
        b = r3.packageName;     // Catch: Exception -> L33
        e = r3.loadLabel(r1).toString();     // Catch: Exception -> L33
        String r4 = b;     // Catch: Exception -> L33
        Intrinsics.e(r4);     // Catch: Exception -> L33
        c = r1.getInstallerPackageName(r4);     // Catch: Exception -> L33
    L12:
        if (r1 != null) goto L14;
        PackageInfo r7 = null;
    L15:
        if (r7 == null) goto L30;
        r0 = r7.versionName;     // Catch: Exception -> L33
        if (r0 != null) goto L19;
    L22:
        boolean r2 = true;
    L23:
        if (r2 == false) goto L30;
        if (Build.VERSION.SDK_INT >= 28) goto L27;
        String r8 = String.valueOf(r7.versionCode);     // Catch: Exception -> L33
    L28:
        r0 = r8;
        goto L30
    L27:
        r8 = String.valueOf(androidx.core.content.pm.d.a(r7));     // Catch: Exception -> L33
        goto L28
    L19:
        if (r0.length() == 0) goto L22;
        r2 = false;
    L30:
        if (r2.a(r0) == false) goto L36;
        d = r0;     // Catch: Exception -> L33
        return;
    L37:
        return;
    L36:
        return;
    L14:
        r7 = r1.getPackageInfo(r6.getPackageName(), TJ.FLAG_FORCESSE3);     // Catch: Exception -> L33
        goto L15
    L9:
        r3 = r1.getApplicationInfo(r6.getPackageName(), TJ.FLAG_FORCESSE3);     // Catch: Exception -> L33
        goto L10
    L34:
        r1 = r6.getPackageManager();     // Catch: Exception -> L33
        goto L7
    }
}
