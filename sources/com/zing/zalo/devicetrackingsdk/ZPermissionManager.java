package com.zing.zalo.devicetrackingsdk;

import android.content.Context;
import android.os.Build;
import androidx.core.widget.i0;

/* JADX INFO: loaded from: classes10.dex */
public class ZPermissionManager {
    public ZPermissionManager() {
    }

    public static boolean isPermissionGranted(Context r4, String r5) {
        if (Build.VERSION.SDK_INT <= 22) goto L17;
        if (i0.a(r4, r5) == 0) goto L6;
    L13:
        return false;
    L6:
        return true;
    L17:
        if (r4.checkCallingOrSelfPermission(r5) != 0) goto L19;
        return true;
    L19:
        return false;
    L11:
        e = move-exception;
        e.printStackTrace();
        goto L13
    }
}
