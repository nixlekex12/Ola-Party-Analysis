package com.thunder.livesdk;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.thunder.livesdk.log.ThunderLog;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: classes4.dex */
public class e {
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public long f;
    public String g;
    public String h;

    @SuppressLint({"HardwareIds"})
    e(Context r4) {
        this.a = Build.VERSION.SDK_INT + "";
        this.b = Build.MANUFACTURER;
        this.c = Build.MODEL;
        this.d = "";
        this.f = 0;
        this.e = a(r4);
        this.e += "-" + b(r4);
        if (d(r4) == false) goto L5;
        this.e += "-Debug";
    L5:
        this.g = c();
        ThunderLog.release("ysdk-Java", "Device info: %s; %s; %s; %s; %d; %s; %s; %s;", new Object[]{this.b, this.c, this.a, this.d, Long.valueOf(this.f), this.e, this.g, this.h});
    }

    private String a(Context r2) {
        ApplicationInfo r0 = r2.getApplicationInfo();     // Catch: Exception -> L4
        return r2.getResources().getString(r0.labelRes);
    L4:
        e = move-exception;
        e.printStackTrace();
        return "null";
    }

    private String b(Context r3) {
        return r3.getPackageManager().getPackageInfo(r3.getPackageName(), 0).versionName;
    L5:
        e = move-exception;
        ThunderLog.warn("ysdk-Java", "read app version exception %s", new Object[]{e.getMessage()});
        return "null";
    }

    private String c() {
        RandomAccessFile r0 = null;
        RandomAccessFile r1 = new RandomAccessFile("/proc/cpuinfo", "r");     // Catch: Throwable -> L20 Exception -> L22
    L44:
        String r2 = r1.readLine();     // Catch: Exception -> L18 Throwable -> L34
        if (r2 == null) goto L16;
        String[] r3 = r2.split(":", 2);     // Catch: Exception -> L18 Throwable -> L34
        if (r3.length < 2) goto L44;
        String r4 = r3[0].trim();     // Catch: Exception -> L18 Throwable -> L34
        String r5 = r3[1].trim();     // Catch: Exception -> L18 Throwable -> L34
        if ("hardware".equalsIgnoreCase(r4) == false) goto L44;
        r1.close();     // Catch: IOException -> L13
    L15:
        return r5;
    L13:
        e = move-exception;
        e.printStackTrace();
        goto L15
    L16:
        r1.close();     // Catch: IOException -> L30
    L48:
        return GrsBaseInfo.CountryCodeSource.UNKNOWN;
    L18:
        Exception e = e;
    L25:
        if (ThunderLog.isInfoValid() == false) goto L27;
        ThunderLog.info("ysdk-Java", "getCpuInfoMap exception:" + e);     // Catch: Throwable -> L34
    L27:
        if (r1 == null) goto L59;
        r1.close();     // Catch: IOException -> L30
        goto L48
    L59:
        return GrsBaseInfo.CountryCodeSource.UNKNOWN;
    L34:
        Throwable th = th;
    L35:
        if (0 != 0) goto L41;
    L40:
        throw th;
    L41:
        r0.close();     // Catch: IOException -> L38
    L38:
        e = move-exception;
        e.printStackTrace();
    L22:
        e = move-exception;
        r1 = null;
        e = e;
    L20:
        th = move-exception;
        th = th;
    L30:
        e = move-exception;
        e.printStackTrace();
        return GrsBaseInfo.CountryCodeSource.UNKNOWN;
    }

    private static boolean d(Context r0) {
        ApplicationInfo r1 = r0.getApplicationInfo();
        if (r1 != null) goto L5;
    L7:
        return false;
    L5:
        if ((r1.flags & 2) == 0) goto L7;
        return true;
    }
}
