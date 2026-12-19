package com.xiaomi.mipush.sdk;

import android.content.Context;
import com.xiaomi.channel.commonutils.logger.LoggerInterface;
import com.xiaomi.push.aq;
import com.xiaomi.push.ar;
import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
public class Logger {
    private static boolean sDisablePushLog;
    private static LoggerInterface sUserLogger;

    static {
    }

    public Logger() {
    }

    public static void disablePushFileLog(Context r1) {
        sDisablePushLog = true;
        setPushLog(r1);
    }

    public static void enablePushFileLog(Context r1) {
        sDisablePushLog = false;
        setPushLog(r1);
    }

    @Deprecated
    public static File getLogFile(String r0) {
        return null;
    }

    protected static LoggerInterface getUserLogger() {
        return sUserLogger;
    }

    private static boolean hasWritePermission(Context r5) {
        String[] r6 = r5.getPackageManager().getPackageInfo(r5.getPackageName(), 4096).requestedPermissions;     // Catch: Exception -> L13
        if (r6 == null) goto L12;
        int r1 = r6.length;     // Catch: Exception -> L13
        int r2 = 0;
    L6:
        if (r2 >= r1) goto L12;
        if ("android.permission.WRITE_EXTERNAL_STORAGE".equals(r6[r2]) == true) goto L9;
        r2 = r2 + 1;
        goto L6
    L9:
        return true;
    L12:
        return false;
    }

    public static void setLogger(Context r0, LoggerInterface r1) {
        sUserLogger = r1;
        setPushLog(r0);
    }

    public static void setPushLog(Context r4) {
        boolean r1 = true;
        boolean r2 = false;
        if (sUserLogger == null) goto L5;
        boolean r0 = true;
    L7:
        if (sDisablePushLog == true) goto L12;
        r2 = r0;
        if (hasWritePermission(r4) == false) goto L12;
    L13:
        ar r3 = null;
        if (r2 == false) goto L16;
        LoggerInterface r5 = sUserLogger;
    L17:
        if (r1 == false) goto L19;
        r3 = ar.a(r4);
    L19:
        com.xiaomi.channel.commonutils.logger.b.a(new aq(r5, r3));
        return;
    L16:
        r5 = null;
    L12:
        r1 = false;
        goto L13
    L5:
        r0 = false;
        goto L7
    }

    @Deprecated
    public static void uploadLogFile(Context r0, boolean r1) {
    }
}
