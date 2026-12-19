package com.huawei.hms.push;

import android.annotation.SuppressLint;
import android.app.AppOpsManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import com.huawei.hms.aaid.utils.PushPreferences;

/* JADX INFO: loaded from: classes4.dex */
public class u {
    public static boolean a(Context r2) {
        if (new PushPreferences(r2, "push_notify_flag").getBoolean("notify_msg_enable") == false) goto L6;
        return false;
    L6:
        int r0 = Build.VERSION.SDK_INT;
        return b(r2);
    }

    @SuppressLint({"NewApi", "InlinedApi"})
    public static boolean b(Context r10) {
        AppOpsManager r0 = (AppOpsManager) r10.getSystemService("appops");
        ApplicationInfo r1 = r10.getApplicationInfo();
        String r11 = r10.getApplicationContext().getPackageName();
        int r2 = r1.uid;
        Class<?> r3 = Class.forName(AppOpsManager.class.getName());     // Catch: Throwable -> L12
        Class<?> r7 = Integer.TYPE;     // Catch: Throwable -> L12 Throwable -> L12 Throwable -> L12 Throwable -> L12 Throwable -> L12 Throwable -> L12
        if (((Integer) r3.getMethod("checkOpNoThrow", new Class[]{r7, r7, String.class}).invoke(r0, new Object[]{Integer.valueOf(((Integer) r3.getDeclaredField("OP_POST_NOTIFICATION").get(Integer.class)).intValue()), Integer.valueOf(r2), r11})).intValue() == 0) goto L15;
        return false;
    L15:
        return true;
    L16:
        return true;
    }
}
