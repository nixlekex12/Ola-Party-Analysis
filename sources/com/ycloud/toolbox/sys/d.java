package com.ycloud.toolbox.sys;

import android.os.Build;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;

/* JADX INFO: loaded from: classes5.dex */
public class d {
    public d() {
    }

    public static String a() {
        new Build();
        return Build.MODEL;
    }

    private boolean b(String r5) {
        Process r0 = null;
        r0 = Runtime.getRuntime().exec("ls -l " + r5);     // Catch: Throwable -> L14 IOException -> L16
        String r6 = new BufferedReader(new InputStreamReader(r0.getInputStream())).readLine();     // Catch: Throwable -> L14 IOException -> L16
        com.ycloud.toolbox.log.c.j(this, "DeviceUtils:isExecutable " + r6);     // Catch: Throwable -> L14 IOException -> L16
        if (r6 != null) goto L6;
    L19:
        r0.destroy();
        return false;
    L6:
        if (r6.length() < 4) goto L19;
        char r7 = r6.charAt(3);     // Catch: Throwable -> L14 IOException -> L16
    L9:
        if (r7 != 's') goto L11;
    L12:
        r0.destroy();
        return true;
    L11:
        if (r7 != 'x') goto L19;
    L14:
        th = move-exception;
        if (r0 == null) goto L24;
        r0.destroy();
    L24:
        throw th;
    L16:
        e = move-exception;
        com.ycloud.toolbox.log.c.j(this, "DeviceUtils: isExecutable failed:" + e.getMessage());     // Catch: Throwable -> L14
        if (r0 != null) goto L19;
        return false;
    }

    public boolean c() {
        boolean r2 = false;
        if (new File("/system/bin/su").exists() == false) goto L8;
        if (b("/system/bin/su") == false) goto L8;
    L11:
        r2 = true;
    L8:
        if (new File("/system/xbin/su").exists() == false) goto L12;
        if (b("/system/xbin/su") == true) goto L11;
    L12:
        com.ycloud.toolbox.log.c.j(this, "DeviceUtils::isRoot: " + r2);
        return r2;
    }
}
