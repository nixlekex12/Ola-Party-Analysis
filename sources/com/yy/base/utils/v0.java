package com.yy.base.utils;

import android.os.Build;

/* JADX INFO: loaded from: classes5.dex */
public class v0 {
    public static boolean a() {
        if (Build.VERSION.SDK_INT >= 26) goto L5;
        return true;
    L5:
        return false;
    }

    private static int b() {
        int r0 = u.f();
        com.yy.base.a.l("PhoneTypeUtil", "judgeCPU cpuCoreCount = " + r0, new Object[0]);
        if (r0 <= 4) goto L25;
        long r5 = u.o();
        com.yy.base.a.l("PhoneTypeUtil", "judgeCPU maxCpuFreq = " + r5, new Object[0]);
        if (r5 > 0) goto L8;
    L7:
        return 2;
    L8:
        int r1 = (int) ((r5 / 100000) * 100);
        if (r1 > 1800) goto L12;
        return 0;
    L12:
        if (r1 > 2000) goto L15;
        return 1;
    L15:
        if (r1 <= 2200) goto L7;
        if (r1 > 2500) goto L20;
        return 3;
    L20:
        return 4;
    L25:
        return 0;
    }

    public static int c(boolean r9) {
        int r2 = 2;
        boolean r3 = a();     // Catch: Exception -> L32
        int r4 = d();     // Catch: Exception -> L32
        if (r9 == false) goto L8;
        com.yy.base.a.l("PhoneTypeUtil", "judgeDeviceLevel sync，isLowerDevice = " + r3 + ", level = " + r4, new Object[0]);     // Catch: Exception -> L32
        return r4;
    L8:
        int r10 = b();     // Catch: Exception -> L32
        if (r3 == true) goto L29;
        if (r4 == 0) goto L29;
        if (r10 == 0) goto L29;
        if (r4 != 4) goto L16;
        if (r10 != 4) goto L16;
        r2 = 4;
    L30:
        com.yy.base.a.l("PhoneTypeUtil", "judgeDeviceLevel isLowerDevice = " + r3 + ", ramLevel = " + r4 + ", cpuLevel = " + r10 + ", level = " + r2, new Object[0]);     // Catch: Exception -> L32
    L34:
        return r2;
    L16:
        if (r4 != 3) goto L18;
        if (r10 != 3) goto L18;
    L22:
        r2 = 3;
    L18:
        if (r4 != 4) goto L20;
        if (r10 == 3) goto L22;
    L20:
        if (r4 != 3) goto L23;
        if (r10 == 4) goto L22;
    L23:
        if (r4 == 2) goto L30;
        if (r10 == 2) goto L30;
        if (r4 == 1) goto L28;
        if (r10 != 1) goto L30;
    L28:
        r2 = 1;
    L29:
        r2 = 0;
    L32:
        e = move-exception;
        com.yy.base.a.c("PhoneTypeUtil", "Error in judgeDeviceLevel: " + e.getMessage(), new Object[0]);
        goto L34
    }

    private static int d() {
        long r0 = com.yy.base.utils.xml.a.c();
        com.yy.base.a.l("PhoneTypeUtil", "judgeMemory ramMB = " + r0, new Object[0]);
        if (r0 > 0) goto L6;
        return 4;
    L6:
        if (r0 > 2000) goto L9;
        return 0;
    L9:
        if (r0 > 4000) goto L12;
        return 1;
    L12:
        if (r0 > 6000) goto L15;
        return 2;
    L15:
        if (r0 > 8000) goto L17;
        return 3;
    L17:
        return 4;
    }
}
