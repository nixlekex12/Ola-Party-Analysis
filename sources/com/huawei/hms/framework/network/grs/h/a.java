package com.huawei.hms.framework.network.grs.h;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import com.huawei.hms.framework.common.ContextHolder;
import com.huawei.hms.framework.common.Logger;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public class a {
    public static String a() {
        return "5.0.10.302";
    }

    public static String a(Context r3) {
        if (r3 != null) goto L6;
        return "";
    L6:
        if (ContextHolder.getAppContext() == null) goto L9;
        r3 = ContextHolder.getAppContext();
    L9:
        PackageManager r1 = r3.getPackageManager();
        return r1.getPackageInfo(r3.getPackageName(), 16384).versionName;
    L12:
        e = move-exception;
        Logger.w("AgentUtil", "", e);
        return "";
    }

    public static String a(Context r8, String r9, String r10) {
        if (r8 != null) goto L7;
        return String.format(Locale.ROOT, r9 + "/%s", new Object[]{a()});
    L7:
        if (ContextHolder.getAppContext() != null) goto L9;
        Context r2 = r8;
    L10:
        String r3 = r2.getPackageName();
        String r11 = a(r8);
        String r4 = Build.VERSION.RELEASE;
        String r5 = Build.MODEL;
        Locale r6 = Locale.ROOT;
        String r12 = "%s/%s (Linux; Android %s; %s) " + r9 + "/%s %s";
        Object[] r7 = new Object[6];
        r7[0] = r3;
        r7[1] = r11;
        r7[2] = r4;
        r7[3] = r5;
        r7[4] = a();
        if (TextUtils.isEmpty(r10) == false) goto L13;
        r10 = "no_service_name";
    L13:
        r7[5] = r10;
        return String.format(r6, r12, r7);
    L9:
        r2 = ContextHolder.getAppContext();
        goto L10
    }

    public static String b(Context r0, String r1, String r2) {
        return a(r0, r1, r2);
    }
}
