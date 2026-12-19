package com.ycloud.toolbox.sys;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.RandomAccessFile;
import okio.Segment;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: com.ycloud.toolbox.sys.a$a, reason: collision with other inner class name */
    public static class C0718a {
        public int a;
        public int b;
        public int c;
        public double d;
        public long e;

        public C0718a() {
        }
    }

    public static C0718a a() {
        byte[] r0 = new byte[Segment.SHARE_MINIMUM];     // Catch: IOException -> L8
        RandomAccessFile r1 = new RandomAccessFile("/proc/cpuinfo", "r");     // Catch: IOException -> L8
        r1.read(r0);     // Catch: IOException -> L8
        String r2 = new String(r0);     // Catch: IOException -> L8
        int r3 = r2.indexOf(0);     // Catch: IOException -> L8
        if (r3 == (-1)) goto L6;
        r2 = r2.substring(0, r3);     // Catch: IOException -> L8
    L6:
        r1.close();     // Catch: IOException -> L8
    L10:
        C0718a r4 = c(r2);
        r4.e = b();
        return r4;
    L8:
        e = move-exception;
        e.printStackTrace();
        r2 = "";
        goto L10
    }

    private static int b() {
        int r1 = 0;
        FileReader r2 = new FileReader("/sys/devices/system/cpu/cpu0/cpufreq/cpuinfo_max_freq");     // Catch: Throwable -> L26 IOException -> L29 FileNotFoundException -> L40
        BufferedReader r3 = new BufferedReader(r2);     // Catch: Throwable -> L20 IOException -> L22 FileNotFoundException -> L24
        String r0 = r3.readLine();     // Catch: IOException -> L16 FileNotFoundException -> L18 Throwable -> L51
        if (r0 == null) goto L75;
        r1 = Integer.parseInt(r0.trim());     // Catch: IOException -> L16 FileNotFoundException -> L18 Throwable -> L51
    L75:
        r2.close();     // Catch: IOException -> L10
    L12:
        r3.close();     // Catch: IOException -> L14
    L67:
    L50:
        return r1;
    L10:
        e = move-exception;
        e.printStackTrace();
    L18:
        FileNotFoundException e = e;
    L42:
        e.printStackTrace();     // Catch: Throwable -> L51
        if (r2 != null) goto L71;
    L48:
        if (r3 == null) goto L50;
        r3.close();     // Catch: IOException -> L14
        goto L67
    L71:
        r2.close();     // Catch: IOException -> L46
    L46:
        e = move-exception;
        e.printStackTrace();
    L16:
        IOException e2 = e;
    L31:
        e2.printStackTrace();     // Catch: Throwable -> L51
        if (r2 != null) goto L65;
    L37:
        if (r3 == null) goto L50;
        r3.close();     // Catch: IOException -> L14
        goto L67
    L65:
        r2.close();     // Catch: IOException -> L35
    L35:
        e = move-exception;
        e.printStackTrace();
        goto L37
    L24:
        e = move-exception;
        r3 = null;
        e = e;
    L22:
        e = move-exception;
        r3 = null;
        e2 = e;
    L20:
        th = th;
        BufferedReader r4 = null;
    L28:
        th = th;
    L52:
        if (r2 != null) goto L63;
    L57:
        if (r4 == null) goto L82;
        r4.close();     // Catch: IOException -> L60
        throw th;
    L60:
        e = move-exception;
        e.printStackTrace();
        throw th;
    L82:
        throw th;
    L63:
        r2.close();     // Catch: IOException -> L55
    L55:
        e = move-exception;
        e.printStackTrace();
        goto L57
    L14:
        e = move-exception;
        e.printStackTrace();
    L40:
        e = move-exception;
        r3 = null;
        e = e;
        r2 = null;
    L29:
        e = move-exception;
        r3 = null;
        e2 = e;
        r2 = null;
    L26:
        th = th;
        r2 = null;
        r4 = null;
    L51:
        th = th;
        goto L52
    }

    private static C0718a c(String r7) {
        if (r7 != null) goto L4;
        return null;
    L4:
        if ("".equals(r7) == true) goto L52;
        C0718a r0 = new C0718a();
        int r1 = 0;
        r0.a = 0;
        r0.c = 0;
        r0.b = 1;
        r0.d = 0.0d;
        if (r7.contains("ARMv5") == false) goto L10;
        r0.a = 1;
    L16:
        if (r7.contains("neon") == false) goto L19;
        r0.c |= 256;
    L19:
        if (r7.contains("vfpv3") == false) goto L22;
        r0.c |= 16;
    L22:
        if (r7.contains(" vfp") == false) goto L24;
        r0.c |= 1;
    L24:
        String[] r8 = r7.split("n");
        int r3 = r8.length;
    L25:
        if (r1 >= r3) goto L41;
        String r4 = r8[r1];
        if (r4.contains("CPU variant") == false) goto L38;
        int r5 = r4.indexOf(": ");
        if (r5 < 0) goto L40;
        int r6 = Integer.decode(r4.substring(r5 + 2)).intValue();     // Catch: NumberFormatException -> L36
        r0.b = r6;     // Catch: NumberFormatException -> L36
        if (r6 != 0) goto L34;
        r6 = 1;
    L34:
        r0.b = r6;     // Catch: NumberFormatException -> L36
    L36:
        r0.b = 1;
    L40:
        r1 = r1 + 1;
        goto L25
    L38:
        if (r4.contains("BogoMIPS") == false) goto L40;
        r4.indexOf(": ");
        goto L40
    L41:
        return r0;
    L10:
        if (r7.contains("ARMv6") == false) goto L13;
        r0.a = 16;
        goto L16
    L13:
        if (r7.contains("ARMv7") == false) goto L16;
        r0.a = 256;
        goto L16
    L52:
        return null;
    }
}
