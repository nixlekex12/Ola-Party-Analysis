package com.huawei.hms.hatool;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
public class q0 {
    public static boolean a(Context r4) {
        long r0 = g0.a(r4, "Privacy_MY", "flashKeyTime", -1);
        if ((System.currentTimeMillis() - r0) <= 43200000) goto L5;
        return true;
    L5:
        return false;
    }

    public static boolean a(Context r5, String r6) {
        if (r5 != null) goto L6;
        return true;
    L6:
        if (Build.VERSION.SDK_INT >= 23) goto L12;
        if (r5.getPackageManager().checkPermission(r6, r5.getPackageName()) == 0) goto L15;
        y.f("hmsSdk", "not have read phone permission!");
        return true;
    L15:
        return false;
    L12:
        if (androidx.core.widget.i0.a(r5, r6) == 0) goto L17;
        y.f("hmsSdk", "not have read phone permission!");
        return true;
    L17:
        return false;
    }

    @SuppressLint({"DefaultLocale"})
    public static boolean a(Context r4, String r5, int r6) {
        String r7 = g0.c(r4, r5) + ".xml";
        long r8 = new File(r4.getFilesDir(), "../shared_prefs/" + r7).length();
        if (r8 <= r6) goto L6;
        y.c("hmsSdk", String.format("reach local file limited size - file len: %d limitedSize: %d", new Object[]{Long.valueOf(r8), Integer.valueOf(r6)}));
        return true;
    L6:
        return false;
    }

    public static boolean a(String r4, long r5, long r7) {
        if (TextUtils.isEmpty(r4) == false) goto L13;
        return true;
    L13:
        if ((r5 - Long.parseLong(r4)) > r7) goto L15;
        return false;
    L15:
        return true;
    L11:
        y.f("hmsSdk", "isTimeExpired(): Data type conversion error : number format !");
        return true;
    }
}
