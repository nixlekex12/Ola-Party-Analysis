package com.yy.pushsvc.util;

import android.os.Build;
import android.text.TextUtils;
import android.util.Log;

/* JADX INFO: loaded from: classes10.dex */
public class SystemUtil {
    public SystemUtil() {
    }

    public static boolean isHuaWei() {
        String r0 = Build.MANUFACTURER;
        if (r0 != null) goto L5;
    L9:
        return false;
    L5:
        if (r0.equalsIgnoreCase("HUAWEI") == false) goto L7;
    L8:
        return true;
    L7:
        if (r0.equalsIgnoreCase("honor") == false) goto L9;
        goto L8
    }

    public static boolean isMiUi() {
        if (TextUtils.isEmpty(AppPackageUtil.getSystemProperty("ro.miui.ui.version.name")) == true) goto L6;
        return true;
    L6:
        return false;
    L8:
        e = move-exception;
        Log.e("SystemUtil", "isMiUi exception:" + e);
        return isXiaoMi();
    }

    public static boolean isOppo() {
        String r0 = Build.MANUFACTURER;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.equalsIgnoreCase("OPPO") == false) goto L7;
        return true;
    }

    public static boolean isXiaoMi() {
        String r0 = Build.MANUFACTURER;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.equalsIgnoreCase("Xiaomi") == false) goto L7;
        return true;
    }
}
