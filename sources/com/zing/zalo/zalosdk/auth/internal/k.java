package com.zing.zalo.zalosdk.auth.internal;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;
import java.util.HashSet;

/* JADX INFO: loaded from: classes10.dex */
class k {
    private static final HashSet<String> a = null;

    static {
        a = a();
    }

    private static HashSet<String> a() {
        HashSet<String> r0 = new HashSet();
        r0.add("701554e30e4dadc7e21e132746ee0c4922bad83f");
        r0.add("9487ba76b32e9e36785fb4c3540021f85af8d7b7");
        return r0;
    }

    static boolean a(Context r5, String r6) {
        String r0 = Build.BRAND;
        int r1 = r5.getApplicationInfo().flags;
        if (r0.startsWith("generic") == false) goto L22;
        if ((r1 & 2) == 0) goto L22;
        return true;
    L22:
        Signature[] r7 = r5.getPackageManager().getPackageInfo(r6, 64).signatures;     // Catch: PackageManager.NameNotFoundException -> L21
        if (r7 == null) goto L20;
        if (r7.length <= 0) goto L20;
        int r8 = r7.length;     // Catch: PackageManager.NameNotFoundException -> L21
        int r2 = 0;
    L14:
        if (r2 >= r8) goto L19;
        Signature r3 = r7[r2];     // Catch: PackageManager.NameNotFoundException -> L21
        if (a.contains(i.a(r3.toByteArray())) == false) goto L17;
        r2 = r2 + 1;
        goto L14
    L17:
        return false;
    L19:
        return true;
    L20:
        return false;
    }
}
