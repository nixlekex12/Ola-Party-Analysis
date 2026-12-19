package org.chromium.net.impl;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import java.util.Locale;

/* JADX INFO: loaded from: classes10.dex */
public final class o {
    private static final Object a = null;
    private static int b;

    static {
        a = new Object();
    }

    private static void a(StringBuilder r1) {
        r1.append(" Cronet/");
        r1.append(i.a());
    }

    public static String b(Context r3) {
        StringBuilder r0 = new StringBuilder();
        r0.append(r3.getPackageName());
        r0.append('/');
        r0.append(d(r3));
        r0.append(" (Linux; U; Android ");
        r0.append(Build.VERSION.RELEASE);
        r0.append("; ");
        r0.append(Locale.getDefault().toString());
        String r1 = Build.MODEL;
        if (r1.length() <= 0) goto L5;
        r0.append("; ");
        r0.append(r1);
    L5:
        String r4 = Build.ID;
        if (r4.length() <= 0) goto L8;
        r0.append("; Build/");
        r0.append(r4);
    L8:
        r0.append(";");
        a(r0);
        r0.append(')');
        return r0.toString();
    }

    static String c(Context r1) {
        StringBuilder r0 = new StringBuilder();
        r0.append(r1.getPackageName());
        a(r0);
        return r0.toString();
    }

    private static int d(Context r3) {
        Object r0 = a;
        monitor-enter(r0);
    L15:
        th = move-exception;
        throw th;
    L5:
        if (b == 0) goto L18;
    L12:
        int r4 = b;     // Catch: Throwable -> L15
        monitor-exit(r0);     // Catch: Throwable -> L15
        return r4;
    L18:
        b = r3.getPackageManager().getPackageInfo(r3.getPackageName(), 0).versionCode;     // Catch: PackageManager.NameNotFoundException -> L10 Throwable -> L15
    L11:
        throw new IllegalStateException("Cannot determine package version");     // Catch: Throwable -> L15
    }
}
