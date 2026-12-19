package com.tencent.tcr.sdk.hide.utils;

import android.app.ActivityManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tencent.component.utils.d;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public class b {
    @NonNull
    public static String a(@NonNull Context r3) {
        SharedPreferences r4 = r3.getSharedPreferences("tcr.pref", 0);
        String r1 = r4.getString("tcr_sdk_device_id", "");
        if (r1.length() != 0) goto L6;
        String r2 = UUID.randomUUID().toString();
        SharedPreferences.Editor r5 = r4.edit();
        r5.putString("tcr_sdk_device_id", r2);
        r5.apply();
        return r2;
    L6:
        return r1;
    }

    public static boolean a(@Nullable Context r6, @NonNull String r7) {
        if (r6 != null) goto L6;
        return false;
    L6:
        if (Build.VERSION.SDK_INT < 23) goto L15;
        Object r8 = Class.forName("android.content.Context").getMethod("checkSelfPermission", new Class[]{String.class}).invoke(r6, new Object[]{r7});     // Catch: Throwable -> L12
        if ((r8 instanceof Integer) == false) goto L20;
        if (((Integer) r8).intValue() != 0) goto L21;
    L16:
        return true;
    L21:
        return false;
    L20:
        return false;
    L12:
        th = move-exception;
        d.l("SystemUtil", "checkSelfPermission() e:" + th.getMessage());
        return false;
    L15:
        if (r6.getPackageManager().checkPermission(r7, r6.getPackageName()) == 0) goto L16;
        return false;
    }

    public static int b(@NonNull Context r4) {
        ActivityManager.MemoryInfo r0 = new ActivityManager.MemoryInfo();
        ActivityManager r5 = (ActivityManager) r4.getSystemService("activity");
        if (r5 == null) goto L5;
        r5.getMemoryInfo(r0);
        return (int) (r0.totalMem / 1073741824);
    L5:
        return 1;
    }
}
