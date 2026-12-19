package com.huawei.secure.android.common.util;

import android.content.Context;
import android.os.Binder;
import android.os.Process;
import android.util.Log;
import androidx.core.content.PermissionChecker;
import com.huawei.secure.android.common.exception.NoPermissionCheckerException;

/* JADX INFO: loaded from: classes4.dex */
public class PermissionUtil {
    static {
    }

    public PermissionUtil() {
    }

    public static boolean checkCallingPermission(Context r2, String r3, String r4) throws NoPermissionCheckerException {
        if (Binder.getCallingPid() != Process.myPid()) goto L7;
        return false;
    L7:
        return checkPermission(r2, r3, Binder.getCallingPid(), Binder.getCallingUid(), r4);
    }

    public static boolean checkPermission(Context r0, String r1, int r2, int r3, String r4) throws NoPermissionCheckerException {
        if (PermissionChecker.b(r0, r1, r2, r3, r4) != 0) goto L5;
        return true;
    L5:
        return false;
    L7:
        th = move-exception;
        Log.e("PermissionUtil", "checkPermission: " + th.getMessage() + " , you should implementation support library or androidx library");
        throw new NoPermissionCheckerException("you should implementation support library or androidx library");
    }

    public static boolean checkSelfPermission(Context r3, String r4) throws NoPermissionCheckerException {
        return checkPermission(r3, r4, Process.myPid(), Process.myUid(), r3.getPackageName());
    }
}
