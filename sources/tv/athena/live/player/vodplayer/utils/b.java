package tv.athena.live.player.vodplayer.utils;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileFilter;
import java.io.FileReader;
import java.io.InputStreamReader;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: classes12.dex */
public class b {
    private static final String a = "b";
    private static RandomAccessFile b;
    private static RandomAccessFile c;
    private static Long d;
    private static Long e;
    private static final FileFilter f = null;
    private static ActivityManager g;

    static class a implements FileFilter {
        a() {
        }

        @Override // java.io.FileFilter
        public boolean accept(File r5) {
            String r6 = r5.getName();
            if (r6.startsWith("cpu") == false) goto L16;
            int r0 = 3;
        L6:
            if (r0 >= r6.length()) goto L14;
            if (r6.charAt(r0) < '0') goto L13;
            if (r6.charAt(r0) > '9') goto L13;
            r0 = r0 + 1;
        L13:
            return false;
        L14:
            return true;
        L16:
            return false;
        }
    }

    static {
        f = new a();
    }

    public b() {
        f();
    }

    public static synchronized ActivityManager a(Context r2) {
        monitor-enter(b.class);
    L14:
        th = move-exception;
        throw th;
    L5:
        if (g != null) goto L11;
        if (r2 == null) goto L8;
        g = (ActivityManager) r2.getSystemService("activity");     // Catch: Throwable -> L14
        goto L11
    L8:
        monitor-exit(b.class);
        return null;
    L11:
        ActivityManager r3 = g;     // Catch: Throwable -> L14
        monitor-exit(b.class);
        return r3;
    }

    public static int b(Context r8) {
        ActivityManager r9 = a(r8);
        if (r9 != null) goto L6;
        return 0;
    L6:
        int r10 = r9.getMemoryClass();
        System.out.println("memory: " + r10);
        return (int) (((((float) ((Runtime.getRuntime().totalMemory() * 1.0d) / 1048576.0d)) - ((float) ((Runtime.getRuntime().freeMemory() * 1.0d) / 1048576.0d))) / (((float) ((((double) Runtime.getRuntime().maxMemory()) * 1.0d) / 1048576.0d)) * 1.0f)) * 100.0f);
    }

    private static long c(Context r4) {
        ActivityManager.MemoryInfo r2 = new ActivityManager.MemoryInfo();     // Catch: Exception -> L8
        ActivityManager r5 = a(r4);     // Catch: Exception -> L8
        if (r5 != null) goto L6;
        return 0;
    L6:
        r5.getMemoryInfo(r2);     // Catch: Exception -> L8
        return r2.availMem;
    L8:
        e = move-exception;
        tv.athena.live.utils.a.d(a, "getAvailableMemory", e);
        return 0;
    }

    private static int[] d() {
        int[] r3 = {0, 0};
        RandomAccessFile r5 = b;     // Catch: Exception -> L27
        if (r5 != null) goto L6;
    L9:
        b = new RandomAccessFile("/proc/stat", "r");     // Catch: Exception -> L27
        c = new RandomAccessFile("/proc/" + Process.myPid() + "/stat", "r");     // Catch: Exception -> L27
    L10:
        String r1 = b.readLine();     // Catch: Exception -> L27
        String r6 = c.readLine();     // Catch: Exception -> L27
        String[] r2 = r1.split(" ");     // Catch: Exception -> L27
        String[] r0 = r6.split(" ");     // Catch: Exception -> L27
        long r7 = (((((Long.parseLong(r2[2]) + Long.parseLong(r2[3])) + Long.parseLong(r2[4])) + Long.parseLong(r2[5])) + Long.parseLong(r2[6])) + Long.parseLong(r2[7])) + Long.parseLong(r2[8]);     // Catch: Exception -> L27
        long r4 = Long.parseLong(r0[13]) + Long.parseLong(r0[14]);     // Catch: Exception -> L27
        Long r8 = d;     // Catch: Exception -> L27
        if (r8 != null) goto L17;
        if (e != null) goto L17;
        d = Long.valueOf(r7);     // Catch: Exception -> L27
        e = Long.valueOf(r4);     // Catch: Exception -> L27
        return r3;
    L17:
        int r9 = (int) ((r7 - r8.longValue()) * 100);
        int r10 = (int) (((r4 - e.longValue()) / (r7 - d.longValue())) * 100.0f);
        d = Long.valueOf(r7);     // Catch: Exception -> L22
        e = Long.valueOf(r4);     // Catch: Exception -> L22
        tv.athena.live.utils.a.f("getCPUData", "mLastCpuTime =" + d + ",mLastAppCpuTime =" + e + ",value =" + r10);     // Catch: Exception -> L22
    L30:
        r3[0] = r10;
        r3[1] = r9;
        return r3;
    L22:
        e = e;
    L26:
        Exception r11 = e;
        int r12 = r9;
        e = r11;
    L29:
        tv.athena.live.utils.a.d(a, "getCurrentCPUData", e);
        r9 = r12;
    L24:
        e = e;
        r10 = 0;
        goto L26
    L6:
        if (c == null) goto L9;
        r5.seek(0);     // Catch: Exception -> L27
        c.seek(0);     // Catch: Exception -> L27
    L27:
        e = e;
        r12 = 0;
        r10 = 0;
        goto L29
    }

    private static int e(String r3) {
        if (r3.contains("CPU") == false) goto L11;
        String[] r4 = r3.split("\\s+");
        int r1 = 0;
    L6:
        if (r1 >= r4.length) goto L15;
        if (r4[r1].contains("CPU") == true) goto L9;
        r1 = r1 + 1;
        goto L6
    L9:
        return r1;
    L15:
        return -1;
    L11:
        return -1;
    }

    public static int[] f() {
        if (Build.VERSION.SDK_INT < 26) goto L7;
        return g();
    L7:
        return d();
    }

    private static int[] g() {
        int[] r0 = {0, 0};
        Process r2 = null;
        r2 = Runtime.getRuntime().exec("top -n 1");     // Catch: Throwable -> L38 Exception -> L40
        BufferedReader r3 = new BufferedReader(new InputStreamReader(r2.getInputStream()));     // Catch: Throwable -> L38 Exception -> L40
        int r5 = 0;
        int r6 = -1;
    L52:
        String r7 = r3.readLine();     // Catch: Exception -> L36 Throwable -> L38
        if (r7 == null) goto L35;
        String r8 = r7.trim();     // Catch: Exception -> L36 Throwable -> L38
        if (TextUtils.isEmpty(r8) == true) goto L52;
        int r9 = e(r8);     // Catch: Exception -> L36 Throwable -> L38
        if (r9 != (-1)) goto L12;
        if (r8.startsWith(String.valueOf(Process.myPid())) == true) goto L16;
        if (r6 == (-1)) goto L52;
        String[] r10 = r8.split("\\s+");     // Catch: Exception -> L36 Throwable -> L38
        if (r10.length <= r6) goto L52;
        String r11 = r10[r6];     // Catch: Exception -> L36 Throwable -> L38
        if (r11.endsWith("%") == false) goto L33;
        r11 = r11.substring(0, r11.lastIndexOf("%"));     // Catch: Exception -> L36 Throwable -> L38
    L33:
        int r12 = (int) (Float.parseFloat(r11) / Runtime.getRuntime().availableProcessors());     // Catch: Exception -> L36 Throwable -> L38
        tv.athena.live.utils.a.f(a, "getCurrentCpuDataForO value =" + r12);     // Catch: Exception -> L36 Throwable -> L38
    L34:
        r5 = r5 + r12;
        goto L52
    L16:
        if (r6 == (-1)) goto L52;
        String[] r13 = r8.split("\\s+");     // Catch: Exception -> L36 Throwable -> L38
        if (r13.length <= r6) goto L52;
        String r14 = r13[r6];     // Catch: Exception -> L36 Throwable -> L38
        if (r14.endsWith("%") == false) goto L24;
        r14 = r14.substring(0, r14.lastIndexOf("%"));     // Catch: Exception -> L36 Throwable -> L38
    L24:
        r12 = (int) (Float.parseFloat(r14) / Runtime.getRuntime().availableProcessors());     // Catch: Exception -> L36 Throwable -> L38
        tv.athena.live.utils.a.f(a, "getCurrentCpuDataForO line.startsWith(String.valueOf(Process.myPid())) value =" + r12);     // Catch: Exception -> L36 Throwable -> L38
        r0[0] = r12;     // Catch: Exception -> L36 Throwable -> L38
        goto L34
    L12:
        r6 = r9;
    L35:
        r2.destroy();
    L45:
        r0[1] = r5;
        tv.athena.live.utils.a.f(a, "result result[0] =" + r0[0] + ",result[1] =" + r0[1]);
        return r0;
    L36:
        e = e;
    L42:
        tv.athena.live.utils.a.d(a, "getCurrentCpuDataForO", e);     // Catch: Throwable -> L38
        if (r2 == null) goto L45;
    L40:
        e = e;
        r5 = 0;
    L38:
        th = move-exception;
        if (r2 == null) goto L49;
        r2.destroy();
    L49:
        throw th;
    }

    public static int h() {
        return new File("/sys/devices/system/cpu/").listFiles(f).length;
    L4:
        e = move-exception;
        tv.athena.live.utils.a.d(a, "getNumberOfCPUCores", e);
        return -1;
    }

    public static String i() {
        StringBuilder r1 = new StringBuilder();     // Catch: Exception -> L9
        String r2 = j();     // Catch: Exception -> L9
        int r3 = r2.indexOf(".") + 1;     // Catch: Exception -> L9
        if (r3 >= r2.length()) goto L6;
        String r4 = r2.substring(r3);     // Catch: Exception -> L9
    L7:
        r1.append("ANDROID");     // Catch: Exception -> L9
        r1.append(" ");     // Catch: Exception -> L9
        r1.append(r2);     // Catch: Exception -> L9
        r1.append(".");     // Catch: Exception -> L9
        r1.append(r4);     // Catch: Exception -> L9
        return r1.toString();
    L6:
        r4 = "0";
    L9:
        e = move-exception;
        tv.athena.live.utils.a.d(a, "getOs", e);
        return "-1";
    }

    public static String j() {
        return Build.VERSION.RELEASE;
    }

    public static long k() {
        FileReader r3 = new FileReader("/proc/meminfo");     // Catch: Throwable -> L18 Exception -> L20
    L54:
        BufferedReader r1 = new BufferedReader(r3, 2048);     // Catch: Throwable -> L14 Exception -> L16
        String r2 = r1.readLine();     // Catch: Exception -> L12 Throwable -> L33
        String r4 = r2.substring(r2.indexOf("MemTotal:"));     // Catch: Exception -> L12 Throwable -> L33
        r1.close();     // Catch: Exception -> L12 Throwable -> L33
        long r5 = Integer.parseInt(r4.replaceAll("\\D+", ""));     // Catch: Exception -> L12 Throwable -> L33
        r3.close();     // Catch: Exception -> L9
        r1.close();     // Catch: Exception -> L9
    L11:
        return r5;
    L9:
        e = move-exception;
        tv.athena.live.utils.a.d(a, "getTotalMemorySize", e);
    L12:
        Exception e2 = e;
    L22:
        tv.athena.live.utils.a.d(a, "getTotalMemorySize", e2);     // Catch: Throwable -> L33
        if (r3 != null) goto L43;
    L27:
        if (r1 == null) goto L56;
        r1.close();     // Catch: Exception -> L25
        return -1;
    L25:
        e = move-exception;
        tv.athena.live.utils.a.d(a, "getTotalMemorySize", e);
        return -1;
    L56:
        return -1;
    L43:
        r3.close();     // Catch: Exception -> L25
    L33:
        Throwable th = th;
    L34:
        if (r3 != null) goto L49;
    L38:
        if (r1 == null) goto L42;
        r1.close();     // Catch: Exception -> L36
    L36:
        e = move-exception;
        tv.athena.live.utils.a.d(a, "getTotalMemorySize", e);
    L42:
        throw th;
    L49:
        r3.close();     // Catch: Exception -> L36
        goto L38
    L16:
        e = move-exception;
        e2 = e;
        r1 = null;
    L14:
        th = move-exception;
        th = th;
        r1 = null;
    L20:
        e = move-exception;
        r3 = null;
        e2 = e;
        r1 = null;
    L18:
        th = move-exception;
        r3 = null;
        th = th;
        r1 = null;
        goto L34
    }

    public static int l(Context r10) {
        FileReader r2 = null;
        FileReader r3 = new FileReader("/proc/meminfo");     // Catch: Throwable -> L22 Exception -> L24
        BufferedReader r1 = new BufferedReader(r3, 2048);     // Catch: Throwable -> L16 Exception -> L19
        String r4 = r1.readLine();     // Catch: Throwable -> L12 Exception -> L14
        String r5 = r4.substring(r4.indexOf("MemTotal:"));     // Catch: Throwable -> L12 Exception -> L14
        r1.close();     // Catch: Throwable -> L12 Exception -> L14
        long r6 = Integer.parseInt(r5.replaceAll("\\D+", ""));     // Catch: Throwable -> L12 Exception -> L14
        int r11 = (int) (((r6 - (c(r10) / 1024)) / (r6 * 1.0f)) * 100.0f);
        r3.close();     // Catch: Exception -> L9
        r1.close();     // Catch: Exception -> L9
    L11:
        return r11;
    L9:
        e = move-exception;
        tv.athena.live.utils.a.d(a, "getUsedPercentValue", e);
        goto L11
    L14:
        e = e;
    L21:
        r2 = r3;
    L53:
        tv.athena.live.utils.a.d(a, "getUsedPercentValue", e);     // Catch: Throwable -> L37
        if (r2 != null) goto L47;
    L31:
        if (r1 == null) goto L61;
        r1.close();     // Catch: Exception -> L29
        return -1;
    L29:
        e = move-exception;
        tv.athena.live.utils.a.d(a, "getUsedPercentValue", e);
        return -1;
    L61:
        return -1;
    L47:
        r2.close();     // Catch: Exception -> L29
    L37:
        th = th;
    L38:
        if (r2 != null) goto L51;
    L42:
        if (r1 == null) goto L46;
        r1.close();     // Catch: Exception -> L40
    L40:
        e = move-exception;
        tv.athena.live.utils.a.d(a, "getUsedPercentValue", e);
    L46:
        throw th;
    L51:
        r2.close();     // Catch: Exception -> L40
    L12:
        th = th;
    L18:
        r2 = r3;
        goto L38
    L19:
        e = e;
        r1 = null;
    L16:
        th = th;
        r1 = null;
        goto L18
    L24:
        e = e;
        r1 = null;
    L22:
        th = th;
        r1 = null;
        goto L38
    }
}
