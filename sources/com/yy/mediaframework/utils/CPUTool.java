package com.yy.mediaframework.utils;

import android.os.Build;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes9.dex */
public class CPUTool {
    static {
    }

    public CPUTool() {
    }

    public static String getCpuInfo() {
        String r0 = getCpuInfoBySystemProperties();
        if (r0 == null) goto L5;
        return r0;
    L5:
        String r1 = getCpuInfoByProcNode();
        if (r1 == null) goto L8;
        return r1;
    L8:
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r2v8 */
    public static String getCpuInfoByProcNode() {
        ?? r2 = "/proc/cpuinfo";
        String r3 = "unknown";
        FileReader r5 = new FileReader("/proc/cpuinfo");     // Catch: Throwable -> L43 IOException -> L45
    L80:
        BufferedReader r4 = new BufferedReader(r5);     // Catch: Throwable -> L39 IOException -> L41
        String r6 = "";
    L76:
        r3 = r4.readLine();     // Catch: IOException -> L37 Throwable -> L57
        if (r3 == null) goto L31;
        if (r3.contains("Hardware") == false) goto L76;
        String[] r7 = r3.split(":");     // Catch: IOException -> L37 Throwable -> L57
        if (r7.length != 2) goto L14;
        r6 = r7[1];     // Catch: IOException -> L37 Throwable -> L57
    L16:
        if (r6 == null) goto L76;
        String[] r8 = r6.split(" ");     // Catch: IOException -> L37 Throwable -> L57
        if (r8.length <= 1) goto L25;
        String r9 = r8[r8.length - 1];     // Catch: IOException -> L37 Throwable -> L57
        r4.close();     // Catch: IOException -> L22
        r5.close();     // Catch: IOException -> L22
    L24:
        return r9;
    L22:
        e = move-exception;
        YMFLog.error(null, "[Util    ]", "exception:" + e.toString());
        goto L24
    L25:
        String r10 = r8[0];     // Catch: IOException -> L37 Throwable -> L57
        r4.close();     // Catch: IOException -> L28
        r5.close();     // Catch: IOException -> L28
    L30:
        return r10;
    L28:
        e = move-exception;
        YMFLog.error(null, "[Util    ]", "exception:" + e.toString());
        goto L30
    L14:
        if (r7.length != 1) goto L16;
        r6 = r7[0];     // Catch: IOException -> L37 Throwable -> L57
        goto L16
    L31:
        r4.close();     // Catch: IOException -> L37 Throwable -> L57
        r5.close();     // Catch: IOException -> L37 Throwable -> L57
        r4.close();     // Catch: IOException -> L34
        r5.close();     // Catch: IOException -> L34
    L56:
        return r3;
    L34:
        e = e;
        StringBuilder r11 = new StringBuilder();
    L36:
        r11.append("exception:");
        r11.append(e.toString());
        YMFLog.error(null, "[Util    ]", r11.toString());
    L37:
        e = e;
    L47:
        YMFLog.error(null, "[Util    ]", "exception:" + e.toString());     // Catch: Throwable -> L57
        if (r4 != null) goto L67;
    L52:
        if (r5 == null) goto L56;
        r5.close();     // Catch: IOException -> L50
    L50:
        e = e;
        r11 = new StringBuilder();
        goto L36
    L67:
        r4.close();     // Catch: IOException -> L50
        goto L52
    L41:
        e = e;
        r4 = null;
    L39:
        th = th;
        r2 = 0;
    L58:
        if (r2 != 0) goto L77;
    L62:
        if (r5 == null) goto L66;
        r5.close();     // Catch: IOException -> L60
    L60:
        e = move-exception;
        YMFLog.error(null, "[Util    ]", "exception:" + e.toString());
    L66:
        throw th;
    L77:
        r2.close();     // Catch: IOException -> L60
    L57:
        th = th;
    L45:
        e = e;
        r4 = null;
        r5 = null;
    L43:
        th = th;
        r2 = 0;
        r5 = null;
        goto L58
    }

    public static String getCpuInfoBySystemProperties() {
        YMFLog.info(null, "[Util    ]", "getCpuInfo.");
        Class<?> r3 = Class.forName("android.os.SystemProperties");     // Catch: IllegalAccessException -> L5 InvocationTargetException -> L7 NoSuchMethodException -> L9 ClassNotFoundException -> L11
        return (String) r3.getDeclaredMethod("get", new Class[]{String.class}).invoke(r3, new Object[]{"ro.board.platform"});
    L11:
        e = e;
        StringBuilder r4 = new StringBuilder();
    L13:
        r4.append("getCpuInfo exception:");
        r4.append(e);
        YMFLog.info(null, "[Util    ]", r4.toString());
        return null;
    L5:
        e = e;
        r4 = new StringBuilder();
    L9:
        e = e;
        r4 = new StringBuilder();
    L7:
        e = e;
        r4 = new StringBuilder();
        goto L13
    }

    public static int getCurCpuFreq() {
        int r3 = 0;
    L64:
        th = th;
    L65:
        if (r4 != null) goto L76;
    L70:
        if (r5 == null) goto L98;
        r5.close();     // Catch: IOException -> L73
        throw th;
    L73:
        e = move-exception;
        YMFLog.error(null, "[Util    ]", "exception:" + e.toString());
        throw th;
    L98:
        throw th;
    L76:
        r4.close();     // Catch: IOException -> L68
    L68:
        e = move-exception;
        YMFLog.error(null, "[Util    ]", "exception:" + e.toString());
    L50:
        e = e;
        FileReader r4 = null;
        BufferedReader r5 = null;
    L52:
        YMFLog.error(null, "[Util    ]", "exception:" + e.toString());     // Catch: Throwable -> L64
        if (r4 != null) goto L83;
    L58:
        if (r5 != null) goto L87;
    L63:
        return r3;
    L87:
        r5.close();     // Catch: IOException -> L61
    L61:
        e = e;
        StringBuilder r6 = new StringBuilder();
    L34:
        r6.append("exception:");
        r6.append(e.toString());
        YMFLog.error(null, "[Util    ]", r6.toString());
        goto L63
    L83:
        r4.close();     // Catch: IOException -> L56
    L56:
        e = move-exception;
        YMFLog.error(null, "[Util    ]", "exception:" + e.toString());
    L37:
        e = e;
        r4 = null;
        r5 = null;
    L39:
        YMFLog.error(null, "[Util    ]", "exception:" + e.toString());     // Catch: Throwable -> L64
        if (r4 != null) goto L89;
    L45:
        if (r5 == null) goto L63;
        r5.close();     // Catch: IOException -> L48
    L48:
        e = e;
        r6 = new StringBuilder();
        goto L34
    L89:
        r4.close();     // Catch: IOException -> L43
    L43:
        e = move-exception;
        YMFLog.error(null, "[Util    ]", "exception:" + e.toString());
    L35:
        th = th;
        r4 = null;
        BufferedReader r7 = null;
        goto L65
    L4:
        if (new File("/sys/devices/system/cpu/cpu0/cpufreq/cpuinfo_max_freq").exists() == false) goto L23;
        r4 = new FileReader("/sys/devices/system/cpu/cpu0/cpufreq/scaling_cur_freq");     // Catch: Throwable -> L35 IOException -> L37 FileNotFoundException -> L50
        r5 = new BufferedReader(r4);     // Catch: Throwable -> L17 IOException -> L19 FileNotFoundException -> L21
        String r8 = r5.readLine();     // Catch: IOException -> L13 FileNotFoundException -> L15 Throwable -> L64
        if (r8 != null) goto L10;
    L24:
        if (r4 != null) goto L80;
    L29:
        if (r5 == null) goto L63;
        r5.close();     // Catch: IOException -> L32
    L32:
        e = e;
        r6 = new StringBuilder();
        goto L34
    L80:
        r4.close();     // Catch: IOException -> L27
    L27:
        e = move-exception;
        YMFLog.error(null, "[Util    ]", "exception:" + e.toString());
        goto L29
    L10:
        if (r8.isEmpty() == true) goto L24;
        r3 = Integer.parseInt(r8.trim());     // Catch: IOException -> L13 FileNotFoundException -> L15 Throwable -> L64
    L15:
        e = e;
    L13:
        e = e;
        goto L39
    L21:
        e = e;
        r5 = null;
    L19:
        e = e;
        r5 = null;
    L17:
        th = th;
        r7 = null;
        goto L65
    L23:
        r4 = null;
        r5 = null;
        goto L24
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.io.BufferedReader] */
    public static int getMaxCpuFreq() {
        ?? r0 = "/sys/devices/system/cpu/cpu0/cpufreq/cpuinfo_max_freq";
        int r4 = 0;
    L64:
        th = th;
    L65:
        if (r5 != null) goto L76;
    L70:
        if (r0 == 0) goto L98;
        r0.close();     // Catch: IOException -> L73
        throw th;
    L73:
        e = move-exception;
        YMFLog.error(null, "[Util    ]", "exception:" + e.toString());
        throw th;
    L98:
        throw th;
    L76:
        r5.close();     // Catch: IOException -> L68
    L68:
        e = move-exception;
        YMFLog.error(null, "[Util    ]", "exception:" + e.toString());
    L50:
        e = e;
        BufferedReader r1 = null;
        FileReader r5 = null;
    L52:
        YMFLog.error(null, "[Util    ]", "exception:" + e.toString());     // Catch: Throwable -> L64
        if (r5 != null) goto L83;
    L58:
        if (r1 != null) goto L87;
    L63:
        return r4;
    L87:
        r1.close();     // Catch: IOException -> L61
    L61:
        e = e;
        StringBuilder r6 = new StringBuilder();
    L34:
        r6.append("exception:");
        r6.append(e.toString());
        YMFLog.error(null, "[Util    ]", r6.toString());
        goto L63
    L83:
        r5.close();     // Catch: IOException -> L56
    L56:
        e = move-exception;
        YMFLog.error(null, "[Util    ]", "exception:" + e.toString());
    L37:
        e = e;
        r1 = null;
        r5 = null;
    L39:
        YMFLog.error(null, "[Util    ]", "exception:" + e.toString());     // Catch: Throwable -> L64
        if (r5 != null) goto L89;
    L45:
        if (r1 == null) goto L63;
        r1.close();     // Catch: IOException -> L48
    L48:
        e = e;
        r6 = new StringBuilder();
        goto L34
    L89:
        r5.close();     // Catch: IOException -> L43
    L43:
        e = move-exception;
        YMFLog.error(null, "[Util    ]", "exception:" + e.toString());
    L35:
        th = th;
        r0 = 0;
        r5 = null;
        goto L65
    L4:
        if (new File("/sys/devices/system/cpu/cpu0/cpufreq/cpuinfo_max_freq").exists() == false) goto L23;
        r5 = new FileReader("/sys/devices/system/cpu/cpu0/cpufreq/cpuinfo_max_freq");     // Catch: Throwable -> L35 IOException -> L37 FileNotFoundException -> L50
    L96:
        r1 = new BufferedReader(r5);     // Catch: Throwable -> L17 IOException -> L19 FileNotFoundException -> L21
        String r7 = r1.readLine();     // Catch: IOException -> L13 FileNotFoundException -> L15 Throwable -> L64
        if (r7 != null) goto L10;
    L24:
        if (r5 != null) goto L81;
    L29:
        if (r1 == null) goto L63;
        r1.close();     // Catch: IOException -> L32
    L32:
        e = e;
        r6 = new StringBuilder();
        goto L34
    L81:
        r5.close();     // Catch: IOException -> L27
    L27:
        e = move-exception;
        YMFLog.error(null, "[Util    ]", "exception:" + e.toString());
        goto L29
    L10:
        if (r7.isEmpty() == true) goto L24;
        r4 = Integer.parseInt(r7.trim());     // Catch: IOException -> L13 FileNotFoundException -> L15 Throwable -> L64
    L15:
        e = e;
    L13:
        e = e;
        goto L39
    L21:
        e = e;
        r1 = null;
    L19:
        e = e;
        r1 = null;
    L17:
        th = th;
        r0 = 0;
        goto L65
    L23:
        r1 = null;
        r5 = null;
        goto L24
    }

    public static int getMinCpuFreq() {
        int r3 = 0;
    L64:
        th = th;
    L65:
        if (r4 != null) goto L76;
    L70:
        if (r5 == null) goto L98;
        r5.close();     // Catch: IOException -> L73
        throw th;
    L73:
        e = move-exception;
        YMFLog.error(null, "[Util    ]", "exception:" + e.toString());
        throw th;
    L98:
        throw th;
    L76:
        r4.close();     // Catch: IOException -> L68
    L68:
        e = move-exception;
        YMFLog.error(null, "[Util    ]", "exception:" + e.toString());
    L50:
        e = e;
        FileReader r4 = null;
        BufferedReader r5 = null;
    L52:
        YMFLog.error(null, "[Util    ]", "exception:" + e.toString());     // Catch: Throwable -> L64
        if (r4 != null) goto L83;
    L58:
        if (r5 != null) goto L87;
    L63:
        return r3;
    L87:
        r5.close();     // Catch: IOException -> L61
    L61:
        e = e;
        StringBuilder r6 = new StringBuilder();
    L34:
        r6.append("exception:");
        r6.append(e.toString());
        YMFLog.error(null, "[Util    ]", r6.toString());
        goto L63
    L83:
        r4.close();     // Catch: IOException -> L56
    L56:
        e = move-exception;
        YMFLog.error(null, "[Util    ]", "exception:" + e.toString());
    L37:
        e = e;
        r4 = null;
        r5 = null;
    L39:
        YMFLog.error(null, "[Util    ]", "exception:" + e.toString());     // Catch: Throwable -> L64
        if (r4 != null) goto L89;
    L45:
        if (r5 == null) goto L63;
        r5.close();     // Catch: IOException -> L48
    L48:
        e = e;
        r6 = new StringBuilder();
        goto L34
    L89:
        r4.close();     // Catch: IOException -> L43
    L43:
        e = move-exception;
        YMFLog.error(null, "[Util    ]", "exception:" + e.toString());
    L35:
        th = th;
        r4 = null;
        BufferedReader r7 = null;
        goto L65
    L4:
        if (new File("/sys/devices/system/cpu/cpu0/cpufreq/cpuinfo_max_freq").exists() == false) goto L23;
        r4 = new FileReader("/sys/devices/system/cpu/cpu0/cpufreq/cpuinfo_min_freq");     // Catch: Throwable -> L35 IOException -> L37 FileNotFoundException -> L50
        r5 = new BufferedReader(r4);     // Catch: Throwable -> L17 IOException -> L19 FileNotFoundException -> L21
        String r8 = r5.readLine();     // Catch: IOException -> L13 FileNotFoundException -> L15 Throwable -> L64
        if (r8 != null) goto L10;
    L24:
        if (r4 != null) goto L80;
    L29:
        if (r5 == null) goto L63;
        r5.close();     // Catch: IOException -> L32
    L32:
        e = e;
        r6 = new StringBuilder();
        goto L34
    L80:
        r4.close();     // Catch: IOException -> L27
    L27:
        e = move-exception;
        YMFLog.error(null, "[Util    ]", "exception:" + e.toString());
        goto L29
    L10:
        if (r8.isEmpty() == true) goto L24;
        r3 = Integer.parseInt(r8.trim());     // Catch: IOException -> L13 FileNotFoundException -> L15 Throwable -> L64
    L15:
        e = e;
    L13:
        e = e;
        goto L39
    L21:
        e = e;
        r5 = null;
    L19:
        e = e;
        r5 = null;
    L17:
        th = th;
        r7 = null;
        goto L65
    L23:
        r4 = null;
        r5 = null;
        goto L24
    }

    public static native String getRunningABI();

    public static boolean isEmulator() {
        String r0 = Build.SUPPORTED_ABIS[0];
        String r2 = getRunningABI();
        if (r0 != null) goto L5;
    L6:
        if (r2 != null) goto L8;
        return false;
    L8:
        if (r2.contains("x86") == false) goto L12;
    L9:
        return true;
    L12:
        return false;
    L5:
        if (r0.contains("x86") == true) goto L9;
        goto L6
    }
}
