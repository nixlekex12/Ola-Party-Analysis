package com.thunder.livesdk.video;

import android.os.Build;
import android.os.Process;
import com.thunder.livesdk.log.ThunderLog;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class a {
    public static final String a = null;
    private static final String[] b = null;
    private static int c;
    private static int d;
    private static int e;
    private static int f;
    private static int g;
    private static int h;
    private static int i;
    private static int j;
    private static int k;
    private static List<Integer> l;
    private static C0631a m;
    private static b n;
    private static b o;
    private static int p;

    /* JADX INFO: renamed from: com.thunder.livesdk.video.a$a, reason: collision with other inner class name */
    private static class C0631a {
        public double a;
        public double b;
        public double c;
        public double d;
        public double e;
        public double f;

        public C0631a() {
            a();
        }

        public void a() {
            this.a = 0.0d;
            this.b = 0.0d;
            this.c = 0.0d;
            this.d = 0.0d;
            this.e = 0.0d;
            this.f = 0.0d;
            a.a(-1);
            a.b().clear();
        }
    }

    private static class b {
        public long a;
        public long b;
        public long c;
        public long d;
        public long e;
        public long f;

        public b() {
            b();
        }

        public boolean a() {
            if (this.a != 0) goto L5;
            return true;
        L5:
            return false;
        }

        public void b() {
            this.a = 0;
            this.b = 0;
            this.c = 0;
        }
    }

    static {
        a = Build.VERSION.RELEASE;
        b = new String[]{"/system/bin/top", "-d", "1", "-m", "6"};
        c = 9;
        h = Process.myPid();
        i = 0;
        j = 0;
        k = -1;
        l = new ArrayList();
        m = new C0631a();
        n = new b();
        o = new b();
        p = d();
    }

    static /* synthetic */ int a(int r0) {
        k = r0;
        return r0;
    }

    static /* synthetic */ List b() {
        return l;
    }

    public static synchronized int c(int r10) {
        monitor-enter(a.class);
        if (r10 <= 0) goto L9;
    L35:
        th = move-exception;
        throw th;
    L6:
        if (r10 == c) goto L9;
        c = r10;     // Catch: Throwable -> L35
    L9:
        if (n.a() == false) goto L13;
        n.a = g();     // Catch: Throwable -> L35
        n.d = System.currentTimeMillis();     // Catch: Throwable -> L35
        monitor-exit(a.class);
        return 0;
    L13:
        n.b = g();     // Catch: Throwable -> L35
        b r11 = n;     // Catch: Throwable -> L35
        long r2 = r11.b;     // Catch: Throwable -> L35
        long r4 = r2 - r11.a;     // Catch: Throwable -> L35
        r11.c = r4;     // Catch: Throwable -> L35
        r11.a = r2;     // Catch: Throwable -> L35
        if (r4 == 0) goto L16;
    L18:
        n.e = System.currentTimeMillis();     // Catch: Throwable -> L35
        b r12 = n;     // Catch: Throwable -> L35
        long r5 = r12.e;     // Catch: Throwable -> L35
        long r6 = r5 - r12.d;     // Catch: Throwable -> L35
        r12.f = r6;     // Catch: Throwable -> L35
        r12.d = r5;     // Catch: Throwable -> L35
        if (r6 == 0) goto L33;
        long r7 = (r12.c * 1000) / r6;     // Catch: Throwable -> L35
        if (ThunderLog.isInfoValid() == false) goto L23;
        ThunderLog.info("CPUTool", "appCpu deltaJiffiesPerSecond: " + r7);     // Catch: Throwable -> L35
    L23:
        long r8 = i();     // Catch: Throwable -> L35
        if (r8 == 0) goto L30;
        int r13 = (int) ((((r7 * 100) * o.f) / r8) / 1000);     // Catch: Throwable -> L35
        if (ThunderLog.isInfoValid() == false) goto L28;
        ThunderLog.info("CPUTool", "refJiffies by top:" + r8 + " cpuRate " + r13);     // Catch: Throwable -> L35
    L28:
        monitor-exit(a.class);
        return r13;
    L30:
        int r14 = (int) (-r7);
        monitor-exit(a.class);
        return r14;
    L33:
        monitor-exit(a.class);
        return 0;
    L16:
        if (ThunderLog.isInfoValid() == false) goto L18;
        ThunderLog.info("CPUTool", "appCpu deltaJiffiesPerSecond: 0 mJiffiesCount.curJiffies: " + n.b + " lastJiffies: " + n.a);     // Catch: Throwable -> L35
        goto L18
    }

    private static int d() {
        return Runtime.getRuntime().availableProcessors();
    }

    public static String[] e(int r1) {
        String[] r0 = {"0", "0"};
        System.currentTimeMillis();
        String r2 = k(r1);
        System.currentTimeMillis();
        if (r2 == null) goto L6;
        j(r2, r0);
        return r0;
    L6:
        return null;
    }

    private static int[] f() {
        int[] r0 = new int[2];
        if (a.compareTo("8.0") >= 0) goto L5;
    L19:
        return r0;
    L5:
        if (d != 0) goto L15;
        String[] r1 = e(h);
        if (ThunderLog.isInfoValid() == false) goto L9;
        ThunderLog.info("CPUTool", "appCpuRate:" + r1[0] + "deviceCpuRate" + r1[1]);
    L9:
        if (r1 == null) goto L15;
        int r4 = (int) Float.parseFloat(r1[0]);     // Catch: Exception -> L12
        r0[0] = r4;     // Catch: Exception -> L12
        f = r4;     // Catch: Exception -> L12
        int r2 = (int) Float.parseFloat(r1[1]);     // Catch: Exception -> L12
        r0[1] = r2;     // Catch: Exception -> L12
        g = r2;     // Catch: Exception -> L12
    L14:
        ThunderLog.error("CPUTool", "getAppRateByTop appCpuRate:" + f + " deviceCpuRate " + g);
    L12:
        e = move-exception;
        ThunderLog.error("CPUTool", "Exception " + e);
    L15:
        int r3 = d;
        if (r3 != (c - 1)) goto L18;
        d = 0;
        goto L19
    L18:
        d = r3 + 1;
        goto L19
    }

    private static long g() {
        String r1 = "/proc/" + Process.myPid() + "/stat";
        String[] r2 = new String[3];
        File r3 = new File(r1);
        long r5 = 0;
        if (r3.exists() == true) goto L5;
    L26:
        ThunderLog.error("CPUTool", "file not exist or have not permission:" + r1);
        return 0;
    L5:
        if (r3.canRead() == false) goto L26;
        BufferedReader r4 = new BufferedReader(new FileReader(r3));     // Catch: IOException -> L17
        String r6 = r4.readLine();     // Catch: IOException -> L15
        if (r6 == null) goto L20;
        String[] r7 = r6.split(" ");     // Catch: IOException -> L15
        if (r7 == null) goto L20;
        r2[0] = r7[1];     // Catch: IOException -> L15
        String r8 = r7[13];     // Catch: IOException -> L15
        r2[1] = r8;     // Catch: IOException -> L15
        r2[2] = r7[14];     // Catch: IOException -> L15
        r5 = Long.parseLong(r8) + Long.parseLong(r2[2]);
    L20:
        if (r4 != null) goto L32;
    L25:
        return r5;
    L32:
        r4.close();     // Catch: IOException -> L23
    L23:
        e = move-exception;
        ThunderLog.error("CPUTool", "exception: " + e);
    L15:
        IOException e2 = e;
    L19:
        ThunderLog.error("CPUTool", "exception: " + e2);
    L17:
        e = move-exception;
        r4 = null;
        e2 = e;
        goto L19
    }

    public static synchronized int h() {
        monitor-enter(a.class);
        int r1 = k;     // Catch: Throwable -> L7
        monitor-exit(a.class);
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    private static long i() {
        o.a = g();
        o.d = System.currentTimeMillis();
        int[] r0 = f();
        if (r0 == null) goto L10;
        if (r0[0] == 0) goto L10;
        o.b = g();
        o.e = System.currentTimeMillis();
        b r2 = o;
        long r3 = r2.b - r2.a;
        r2.c = r3;
        r2.f = r2.e - r2.d;
        e = (int) ((r3 * 100) / ((long) r0[0]));
        if (ThunderLog.isInfoValid() == false) goto L10;
        ThunderLog.info("CPUTool", "top cpu device jiffies:" + e + " mJiffiesTopCount.deltaJiffies:" + o.c + " top:" + r0);
    L10:
        return e;
    }

    public static int j(String r5, String[] r6) {
        String[] r7 = r5.split(" ");
        if (r6 != null) goto L5;
        return -1;
    L5:
        if (r6.length != 2) goto L36;
        if (r7 == null) goto L37;
        int r2 = 0;
    L9:
        if (r2 >= r7.length) goto L27;
        if (r7[r2].toUpperCase().equals("R") == false) goto L13;
    L14:
        String r3 = r7[r2 + 1];
        if (r3 != " ") goto L17;
        r3 = r7[r2 + 2];
    L17:
        r6[0] = r3;
    L19:
        if (r7[r2].toLowerCase().contains("%idle") == false) goto L26;
        if (r2 <= 0) goto L26;
        String[] r4 = r7[r2].split("%");
        if (r4 == null) goto L26;
        if (r4.length <= 0) goto L26;
        r6[1] = String.valueOf((p * 100) - Float.parseFloat(r4[0]));
    L26:
        r2 = r2 + 1;
        goto L9
    L13:
        if (r7[r2].toUpperCase().equals("S") == false) goto L19;
    L27:
        return 0;
    L37:
        return -1;
    L36:
        return -1;
    }

    private static String k(int r7) {
        StringBuilder r1 = new StringBuilder();
        InputStream r2 = Runtime.getRuntime().exec(b).getInputStream();     // Catch: IOException -> L18
        BufferedReader r3 = new BufferedReader(new InputStreamReader(r2));     // Catch: IOException -> L18
        int r4 = 10;
    L4:
        String r5 = r3.readLine();     // Catch: IOException -> L18
        if (r5 == null) goto L6;
        if (r5 == null) goto L12;
        if (r7 == 0) goto L12;
        if (r5.contains(String.valueOf(r7)) == false) goto L12;
        r1.append(r5);     // Catch: IOException -> L18
    L14:
        if (r2 == null) goto L16;
        r2.close();     // Catch: IOException -> L18
    L16:
        r3.close();     // Catch: IOException -> L18
    L21:
        return r1.toString();
    L12:
        r4 = r4 - 1;     // Catch: IOException -> L18
        if (r4 > 0) goto L4;
    L6:
        ThunderLog.error("CPUTool", "return null");     // Catch: IOException -> L18
    L18:
        e = move-exception;
        ThunderLog.error("CPUTool", "top Exception:" + e);
        goto L21
    }
}
