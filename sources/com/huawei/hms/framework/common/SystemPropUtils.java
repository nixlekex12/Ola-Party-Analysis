package com.huawei.hms.framework.common;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes4.dex */
public class SystemPropUtils {
    private static final String TAG = "SystemPropUtils";

    static {
    }

    public SystemPropUtils() {
    }

    public static String getProperty(String r5, String r6, String r7, String r8) {
        if (TextUtils.isEmpty(r5) == false) goto L5;
    L14:
        Logger.w(TAG, "reflect class for method has exception.");
        return r8;
    L5:
        if (TextUtils.isEmpty(r6) == true) goto L14;
        if (TextUtils.isEmpty(r7) == true) goto L14;
        Class<?> r9 = Class.forName(r7);     // Catch: Exception -> L11
        return (String) r9.getMethod(r5, new Class[]{String.class, String.class}).invoke(r9, new Object[]{r6, r8});
    L11:
        e = move-exception;
        Logger.e(TAG, "getProperty catch exception: ", e);
        return r8;
    }
}
