package com.yy.base.utils;

import android.content.Intent;
import android.net.Uri;
import android.opengl.GLES20;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.view.View;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public class u {
    private static volatile boolean a = false;
    private static int b = 0;
    private static volatile boolean c = false;
    private static String d = "";
    private static volatile boolean e = false;
    private static String f = "";
    private static String g = "";
    private static volatile boolean h = false;
    private static boolean i = false;
    private static long j = -1;
    private static long k = -1;
    private static String l;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            u.f();
            u.e();
            u.g();
            u.k();
            u.m();
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Intent r4 = new Intent();     // Catch: Throwable -> L46
            r4.setData(Uri.parse("tel:+8615012723333"));     // Catch: Throwable -> L46
            r4.setAction("android.intent.action.DIAL");     // Catch: Throwable -> L46
            if (r4.resolveActivity(com.yy.base.b.a().getPackageManager()) == null) goto L6;
            boolean r3 = true;
        L7:
            String r6 = Build.FINGERPRINT;     // Catch: Throwable -> L46
            if (r6.startsWith("generic") == false) goto L10;
        L34:
            boolean r0 = true;
        L36:
            if (u.b() == r0) goto L38;
        L39:
            d1.u("issimulator", r0);     // Catch: Throwable -> L46
        L40:
            u.d(r0);     // Catch: Throwable -> L46
            u.c(true);     // Catch: Throwable -> L46
            Object[] r2 = new Object[2];     // Catch: Throwable -> L46
            if (u.b() == false) goto L43;
            String r5 = "1";
        L44:
            r2[0] = r5;     // Catch: Throwable -> L46
            r2[1] = Build.MODEL;     // Catch: Throwable -> L46
            com.yy.base.a.l("HardwareUtils", "isSimulator:%s,model:%s", r2);     // Catch: Throwable -> L46
            return;
        L43:
            r5 = "0";
            goto L44
        L38:
            if (u.a() == true) goto L40;
        L10:
            if (r6.toLowerCase().contains("vbox") == true) goto L34;
            if (r6.toLowerCase().contains("test-keys") == true) goto L34;
            String r7 = Build.MODEL;     // Catch: Throwable -> L46
            if (r7.contains("google_sdk") == true) goto L34;
            if (r7.contains("Emulator") == true) goto L34;
            if (r7.contains("MuMu") == true) goto L34;
            if (r7.contains("virtual") == true) goto L34;
            if (Build.MANUFACTURER.contains("Genymotion") == true) goto L34;
            if (Build.BRAND.startsWith("generic") == false) goto L28;
            if (Build.DEVICE.startsWith("generic") == true) goto L34;
        L28:
            if ("google_sdk".equals(Build.PRODUCT) == true) goto L34;
            if (((TelephonyManager) com.yy.base.b.a().getSystemService("phone")).getNetworkOperatorName().toLowerCase().equals("android") == true) goto L34;
            if (r3 == false) goto L34;
            r0 = false;
            goto L36
        L6:
            r3 = false;
        L46:
            th = move-exception;
            com.yy.base.a.d("HardwareUtils", th);
        }
    }

    static {
    }

    static /* bridge */ /* synthetic */ boolean a() {
        return h;
    }

    static /* bridge */ /* synthetic */ boolean b() {
        return i;
    }

    static /* bridge */ /* synthetic */ void c(boolean r0) {
        h = r0;
    }

    static /* bridge */ /* synthetic */ void d(boolean r0) {
        i = r0;
    }

    public static String e() {
        if (c == false) goto L59;
        return d;
    L59:
    L14:
        th = move-exception;
        com.yy.base.a.c("HardwareUtil", "Catch on getCpuArch", new Object[]{th});
    L66:
        BufferedReader r8 = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop ro.product.cpu.abi").getInputStream()));     // Catch: Throwable -> L30
        String r6 = r8.readLine();     // Catch: Throwable -> L28
        if (r6 != null) goto L21;
    L23:
        if (r6 != null) goto L25;
    L63:
    L33:
        v.b(r8);
        if (TextUtils.isEmpty(d) == false) goto L44;
        String r7 = System.getProperty("os.arch").toLowerCase();     // Catch: Throwable -> L41
        d = r7;     // Catch: Throwable -> L41
        if (r7 == null) goto L44;
        if (r7.contains("i686") == false) goto L44;
        d = "x86";     // Catch: Throwable -> L41
    L41:
        th = move-exception;
        com.yy.base.a.d("HardwareUtils", th);
    L44:
        if (TextUtils.isEmpty(d) == false) goto L47;
        d = Build.SUPPORTED_ABIS[0];
    L47:
        if (d != null) goto L50;
        d = "";
    L50:
        if (p1.G(d) == false) goto L52;
        d1.y("CpuArch", d);
    L52:
        c = true;
        com.yy.base.a.c("HardwareUtils", "getCpuArch: " + d, new Object[0]);
        return d;
    L25:
        if (r6.contains("armeabi-v7a") == false) goto L63;
        d = "armv7";     // Catch: Throwable -> L28
        goto L63
    L21:
        if (r6.contains("x86") == false) goto L23;
        d = "x86";     // Catch: Throwable -> L28
    L28:
        Throwable th = th;
    L61:
        com.yy.base.a.d("HardwareUtils", th);     // Catch: Throwable -> L54
    L54:
        th = move-exception;
        v.b(r8);
        throw th;
    L30:
        th = move-exception;
        r8 = null;
        th = th;
        goto L61
    L8:
        if (d1.q() == false) goto L11;
        d = d1.p("CpuArch", "");     // Catch: Throwable -> L14
    L11:
        if (p1.G(d) == false) goto L66;
        return d;
    }

    public static int f() {
        if (a == false) goto L28;
        return b;
    L28:
    L11:
        th = move-exception;
        com.yy.base.a.c("HardwareUtil", "Catch on getCpuCoreCount", new Object[]{th});
    L14:
        if (b <= 0) goto L26;
    L15:
        a = true;
        return b;
    L26:
        int r4 = Runtime.getRuntime().availableProcessors();     // Catch: Throwable -> L24
        b = r4;     // Catch: Throwable -> L24
        if (r4 >= 1) goto L21;
        b = 1;     // Catch: Throwable -> L24
    L21:
        if (d1.q() == false) goto L15;
        d1.w("CpuCoreCount", b);     // Catch: Throwable -> L24
    L24:
        th = move-exception;
        com.yy.base.a.c("HardwareUtil", "Empty Catch on getCpuCoreCount", new Object[]{th});
        goto L15
    L8:
        if (d1.q() == false) goto L14;
        b = d1.l("CpuCoreCount", -1);     // Catch: Throwable -> L11
        goto L14
    }

    public static String g() {
        FileReader r2 = null;
        String r3 = d1.p("key_hardware_cpu_name", null);     // Catch: Throwable -> L58 IOException -> L60 FileNotFoundException -> L62
        if (TextUtils.isEmpty(r3) == false) goto L6;
    L9:
        r3 = l;     // Catch: Throwable -> L58 IOException -> L60 FileNotFoundException -> L62
        if (r3 != null) goto L7;
        String r4 = Build.HARDWARE;     // Catch: Throwable -> L58 IOException -> L60 FileNotFoundException -> L62
        if (x(r4) == false) goto L17;
        d1.y("key_hardware_cpu_name", r4.toUpperCase());     // Catch: Throwable -> L58 IOException -> L60 FileNotFoundException -> L62
        String r0 = r4.toUpperCase();     // Catch: Throwable -> L58 IOException -> L60 FileNotFoundException -> L62
        v.b(null);
        v.b(null);
        return r0;
    L17:
        FileReader r5 = new FileReader("/proc/cpuinfo");     // Catch: Throwable -> L58 IOException -> L60 FileNotFoundException -> L62
        BufferedReader r6 = new BufferedReader(r5);     // Catch: Throwable -> L49 IOException -> L52 FileNotFoundException -> L55
        String r7 = "";
    L73:
        String r8 = r6.readLine();     // Catch: Throwable -> L43 IOException -> L45 FileNotFoundException -> L47
        if (r8 == null) goto L24;
        r7 = r8;
        goto L73
    L24:
        if (TextUtils.isEmpty(r7) == true) goto L32;
        String[] r9 = r7.split("\\s+");     // Catch: Throwable -> L43 IOException -> L45 FileNotFoundException -> L47
        if (r9.length <= 0) goto L32;
        String r10 = r9[r9.length - 1];     // Catch: Throwable -> L43 IOException -> L45 FileNotFoundException -> L47
        if (x(r10) == false) goto L33;
        d1.y("key_hardware_cpu_name", r10.toUpperCase());     // Catch: Throwable -> L43 IOException -> L45 FileNotFoundException -> L47
        String r1 = r10.toUpperCase();     // Catch: Throwable -> L43 IOException -> L45 FileNotFoundException -> L47
        v.b(r5);
        v.b(r6);
        return r1;
    L33:
        String r11 = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop ro.board.platform").getInputStream())).readLine();     // Catch: Throwable -> L43 IOException -> L45 FileNotFoundException -> L47
        if (x(r11) == false) goto L38;
        d1.y("key_hardware_cpu_name", r11.toUpperCase());     // Catch: Throwable -> L43 IOException -> L45 FileNotFoundException -> L47
        String r12 = r11.toUpperCase();     // Catch: Throwable -> L43 IOException -> L45 FileNotFoundException -> L47
        v.b(r5);
        v.b(r6);
        return r12;
    L38:
        l = r11;     // Catch: Throwable -> L43 IOException -> L45 FileNotFoundException -> L47
        if (r11 != null) goto L41;
        l = "";     // Catch: Throwable -> L43 IOException -> L45 FileNotFoundException -> L47
    L41:
        com.yy.base.a.c("HardwareUtils", "buildHardWare:" + r4 + " cpuinfoHardWare:" + r10 + " platformName:" + r11, new Object[0]);     // Catch: Throwable -> L43 IOException -> L45 FileNotFoundException -> L47
        v.b(r5);
    L66:
        v.b(r6);
        return "";
    L32:
        r10 = "";
    L47:
        e = e;
    L57:
        r2 = r5;
    L71:
        e.printStackTrace();     // Catch: Throwable -> L68
        v.b(r2);
    L68:
        th = th;
    L69:
        v.b(r2);
        v.b(r6);
        throw th;
    L45:
        e = e;
    L54:
        r2 = r5;
    L43:
        th = th;
    L51:
        r2 = r5;
        goto L69
    L55:
        e = e;
        r6 = null;
    L52:
        e = e;
        r6 = null;
    L49:
        th = th;
        r6 = null;
    L7:
        v.b(null);
        v.b(null);
        return r3;
    L6:
        if (x(r3) == false) goto L9;
    L62:
        e = e;
        r6 = null;
    L60:
        e = e;
        r6 = null;
    L58:
        th = th;
        r6 = null;
        goto L69
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.io.IOException, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.io.Reader] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.io.Reader] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.io.FileReader, java.io.Reader] */
    /* JADX WARN: Type inference failed for: r2v9 */
    public static String h() {
        ?? r0 = "/sys/class/thermal/thermal_zone4/temp";
        ?? r2 = new FileReader("/sys/class/thermal/thermal_zone4/temp");     // Catch: Throwable -> L20 Exception -> L22
    L67:
        ?? e2 = new BufferedReader(r2);     // Catch: Throwable -> L16 Exception -> L18
        String r1 = e2.readLine().trim();     // Catch: Exception -> L14 Throwable -> L37
        r2.close();     // Catch: IOException -> L8
        ?? r3 = r2;
    L58:
        e2.close();     // Catch: IOException -> L12
        r0 = e2;
        r2 = r3;
    L53:
        return r1;
    L12:
        e = move-exception;
        e.printStackTrace();
        r0 = e;
        r2 = r3;
    L8:
        e = move-exception;
        e.printStackTrace();
        r3 = e;
    L14:
        Exception e3 = e;
    L24:
        e3.printStackTrace();     // Catch: Throwable -> L37
        if (r2 != 0) goto L56;
    L30:
        if (e2 != 0) goto L62;
    L35:
        r1 = "";
        r0 = e2;
        r2 = r2;
        goto L53
    L62:
        e2.close();     // Catch: IOException -> L33
    L33:
        e2 = e;
        e2.printStackTrace();
        goto L35
    L56:
        r2.close();     // Catch: IOException -> L28
    L28:
        e = move-exception;
        e.printStackTrace();
        goto L30
    L18:
        e = move-exception;
        e3 = e;
        e2 = 0;
    L16:
        th = move-exception;
        Throwable th = th;
        r0 = 0;
    L38:
        if (r2 != 0) goto L64;
    L43:
        if (r0 == 0) goto L69;
        r0.close();     // Catch: IOException -> L46
        throw th;
    L46:
        e = move-exception;
        e.printStackTrace();
        throw th;
    L69:
        throw th;
    L64:
        r2.close();     // Catch: IOException -> L41
    L41:
        e = move-exception;
        e.printStackTrace();
    L37:
        th = th;
    L22:
        e = move-exception;
        r2 = 0;
        e3 = e;
        e2 = 0;
    L20:
        th = move-exception;
        r2 = 0;
        th = th;
        r0 = 0;
        goto L38
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.io.Reader] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.io.Reader] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.io.FileReader, java.io.Reader] */
    /* JADX WARN: Type inference failed for: r4v11, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r4v12, types: [java.io.IOException, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.io.BufferedReader] */
    public static String i(int r4) {
        Locale r0 = Locale.getDefault();
        ?? r1 = {Integer.valueOf(r4)};
        ?? r5 = String.format(r0, "/sys/devices/system/cpu/cpu%d/cpufreq/scaling_cur_freq", r1);
        r1 = new FileReader(r5);     // Catch: Throwable -> L20 Exception -> L22
        ?? e2 = new BufferedReader(r1);     // Catch: Throwable -> L16 Exception -> L18
        String r2 = e2.readLine().trim();     // Catch: Exception -> L14 Throwable -> L37
        r1.close();     // Catch: IOException -> L8
        ?? r3 = r1;
    L53:
        e2.close();     // Catch: IOException -> L12
        r1 = r3;
        r5 = e2;
    L55:
        return r2;
    L12:
        e = move-exception;
        e.printStackTrace();
        r1 = r3;
        r5 = e;
    L8:
        e = move-exception;
        e.printStackTrace();
        r3 = e;
    L14:
        Exception e3 = e;
    L24:
        e3.printStackTrace();     // Catch: Throwable -> L37
        if (r1 != 0) goto L51;
    L30:
        if (e2 != 0) goto L60;
    L35:
        r2 = "";
        r1 = r1;
        r5 = e2;
        goto L55
    L60:
        e2.close();     // Catch: IOException -> L33
    L33:
        e2 = e;
        e2.printStackTrace();
        goto L35
    L51:
        r1.close();     // Catch: IOException -> L28
    L28:
        e = move-exception;
        e.printStackTrace();
        goto L30
    L18:
        e = move-exception;
        e3 = e;
        e2 = 0;
    L16:
        th = move-exception;
        Throwable th = th;
        r5 = 0;
    L38:
        if (r1 != 0) goto L62;
    L43:
        if (r5 == 0) goto L69;
        r5.close();     // Catch: IOException -> L46
        throw th;
    L46:
        e = move-exception;
        e.printStackTrace();
        throw th;
    L69:
        throw th;
    L62:
        r1.close();     // Catch: IOException -> L41
    L41:
        e = move-exception;
        e.printStackTrace();
        goto L43
    L37:
        th = th;
    L22:
        e = move-exception;
        r1 = 0;
        e3 = e;
        e2 = 0;
    L20:
        th = move-exception;
        r1 = 0;
        th = th;
        r5 = 0;
        goto L38
    }

    private static void j() {
    L7:
        th = move-exception;
        com.yy.base.a.c("HardwareUtil", "Catch on sGpuName", new Object[]{th});
    L10:
        if (p1.G(f) == true) goto L12;
    L20:
        com.yy.base.utils.gl.a r2 = new com.yy.base.utils.gl.a(null, 2);     // Catch: Exception -> L17
        com.yy.base.utils.gl.c r6 = new com.yy.base.utils.gl.c(r2, 1, 1);     // Catch: Exception -> L17
        r6.b();     // Catch: Exception -> L17
        f = GLES20.glGetString(7937);     // Catch: Exception -> L17
        g = GLES20.glGetString(7936);     // Catch: Exception -> L17
        d1.y("GpuName", f);     // Catch: Exception -> L17
        d1.y("GpuVendor", g);     // Catch: Exception -> L17
        com.yy.base.a.l("HardwareUtils", "gpuName:%1$s, vendor:%2$s", new Object[]{f, g});     // Catch: Exception -> L17
        r6.d();     // Catch: Exception -> L17
        r2.e();     // Catch: Exception -> L17
        return;
    L17:
        e = move-exception;
        e.printStackTrace();
        com.yy.base.a.q("HardwareUtils", "getGpuInfo failed because " + e.getMessage(), new Object[0]);
        return;
    L12:
        if (p1.G(g) == false) goto L20;
        e = true;
        return;
    L4:
        if (d1.q() == false) goto L10;
        f = d1.p("GpuName", "");     // Catch: Throwable -> L7
        g = d1.p("GpuVendor", "");     // Catch: Throwable -> L7
        goto L10
    }

    public static String k() {
        if (e == true) goto L6;
        j();
    L6:
        return f;
    }

    public static String l() {
        return f;
    }

    public static String m() {
        if (e == true) goto L6;
        j();
    L6:
        return g;
    }

    public static String n() {
        return g;
    }

    public static long o() {
        long r3 = d1.n("key_hardware_cpu_max_freq", 0);
        if (r3 <= 0) goto L5;
        return r3;
    L5:
        long r5 = j;
        if (r5 == (-1)) goto L28;
        return r5;
    L28:
        int r6 = f();     // Catch: NumberFormatException -> L23 Throwable -> L26
        int r7 = 0;
    L9:
        if (r7 >= r6) goto L21;
        String r8 = "";
        InputStream r9 = new ProcessBuilder(new String[]{"/system/bin/cat", p1.o("/sys/devices/system/cpu/cpu%d/cpufreq/cpuinfo_max_freq", new Object[]{Integer.valueOf(r7)})}).start().getInputStream();     // Catch: NumberFormatException -> L23 Throwable -> L26
        byte[] r10 = new byte[24];     // Catch: NumberFormatException -> L23 Throwable -> L26
    L12:
        if (r9.read(r10) == (-1)) goto L14;
        r8 = r8 + new String(r10);     // Catch: NumberFormatException -> L23 Throwable -> L26
        goto L12
    L14:
        r9.close();     // Catch: NumberFormatException -> L23 Throwable -> L26
        if (r3 == 0) goto L19;
        long r11 = p1.X(r8.trim());     // Catch: NumberFormatException -> L23 Throwable -> L26
        if (r11 <= r3) goto L20;
        r3 = r11;
    L20:
        r7 = r7 + 1;     // Catch: NumberFormatException -> L23 Throwable -> L26
        goto L9
    L19:
        r3 = p1.X(r8.trim());     // Catch: NumberFormatException -> L23 Throwable -> L26
        goto L20
    L21:
        d1.x("key_hardware_cpu_max_freq", r3);     // Catch: NumberFormatException -> L23 Throwable -> L26
        return r3;
    L26:
        e = move-exception;
        j = 0;
        e.printStackTrace();
        return 0;
    }

    public static long p() {
        long r3 = d1.n("key_hardware_cpu_min_freq", 0);
        if (r3 <= 0) goto L5;
        return r3;
    L5:
        long r5 = k;
        if (r5 == (-1)) goto L32;
        return r5;
    L32:
        int r6 = f();     // Catch: Exception -> L23 NumberFormatException -> L26 IOException -> L29
        int r7 = 0;
    L9:
        if (r7 >= r6) goto L21;
        String r8 = "";
        InputStream r9 = new ProcessBuilder(new String[]{"/system/bin/cat", p1.o("/sys/devices/system/cpu/cpu%d/cpufreq/cpuinfo_max_freq", new Object[]{Integer.valueOf(r7)})}).start().getInputStream();     // Catch: Exception -> L23 NumberFormatException -> L26 IOException -> L29
        byte[] r10 = new byte[24];     // Catch: Exception -> L23 NumberFormatException -> L26 IOException -> L29
    L12:
        if (r9.read(r10) == (-1)) goto L14;
        r8 = r8 + new String(r10);     // Catch: Exception -> L23 NumberFormatException -> L26 IOException -> L29
        goto L12
    L14:
        r9.close();     // Catch: Exception -> L23 NumberFormatException -> L26 IOException -> L29
        if (r3 == 0) goto L19;
        long r11 = p1.X(r8.trim());     // Catch: Exception -> L23 NumberFormatException -> L26 IOException -> L29
        if (r11 >= r3) goto L20;
        r3 = r11;
    L20:
        r7 = r7 + 1;     // Catch: Exception -> L23 NumberFormatException -> L26 IOException -> L29
        goto L9
    L19:
        r3 = p1.X(r8.trim());     // Catch: Exception -> L23 NumberFormatException -> L26 IOException -> L29
        goto L20
    L21:
        d1.x("key_hardware_cpu_min_freq", r3);     // Catch: Exception -> L23 NumberFormatException -> L26 IOException -> L29
        return r3;
    L29:
        e = move-exception;
        k = 0;
        e.printStackTrace();
        return 0;
    L26:
        e = move-exception;
        e.printStackTrace();
        k = 0;
        return 0;
    L23:
        e = move-exception;
        k = 0;
        e.printStackTrace();
        return 0;
    }

    public static String q() {
        String r0 = e();
        if (r0.contains("x86") == false) goto L10;
        if (r0.contains("64") == false) goto L8;
        return "x86_64";
    L8:
        return "x86";
    L10:
        if (r0.contains("arm") == true) goto L12;
        return r0;
    L12:
        if (r0.contains("v8") == false) goto L15;
        return "arm_64";
    L15:
        return "arm_32";
    }

    public static boolean r() {
        String r0 = Build.MODEL;
        if (TextUtils.isEmpty(r0) == false) goto L6;
        return false;
    L6:
        if (r0.toLowerCase().contains("huawei") == false) goto L8;
    L9:
        return true;
    L8:
        if (r0.toLowerCase().contains("hw") == true) goto L9;
        return false;
    }

    public static boolean s() {
        String r0 = Build.MODEL;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.length() > 0) goto L7;
        return false;
    L7:
        return r0.toLowerCase().startsWith("mi 2");
    }

    public static boolean t() {
        String r0 = Build.MODEL;
        if (TextUtils.isEmpty(r0) == false) goto L7;
        return false;
    L7:
        return r0.toLowerCase().contains("oppo");
    }

    public static boolean u() {
        String r0 = Build.BRAND;
        String r1 = Build.MODEL;
        if (TextUtils.isEmpty(r0) == false) goto L5;
    L13:
        return false;
    L5:
        if (TextUtils.isEmpty(r1) == true) goto L13;
        if ("OPPO".equalsIgnoreCase(r0) == false) goto L13;
        if ("A1601".equalsIgnoreCase(r1) == false) goto L13;
        return true;
    }

    public static boolean v() {
        if (h == true) goto L5;
        i = d1.g("issimulator", false);
        h = true;
        b r0 = new b();
        if (h == false) goto L9;
        com.yy.base.f.l(r0, 20000);
    L11:
        return i;
    L9:
        r0.run();
        goto L11
    L5:
        return i;
    }

    public static boolean w() {
        String r0 = Build.MODEL;
        if (TextUtils.isEmpty(r0) == false) goto L7;
        return false;
    L7:
        return r0.toLowerCase().contains("vivo");
    }

    private static boolean x(String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        return false;
    L5:
        if (r2.toUpperCase().startsWith("MSM") == false) goto L7;
        return true;
    L7:
        if (r2.toUpperCase().startsWith("APQ") == false) goto L9;
        return true;
    L9:
        if (r2.toUpperCase().startsWith("EXYNOS") == false) goto L11;
        return true;
    L11:
        if (r2.toUpperCase().startsWith("MT") == false) goto L13;
        return true;
    L13:
        if (r2.toUpperCase().startsWith("SDM") == false) goto L15;
        return true;
    L15:
        if (r2.toUpperCase().startsWith("KIRIN") == false) goto L17;
        return true;
    L17:
        if (r2.toUpperCase().startsWith("SI") == false) goto L19;
        return true;
    L19:
        if (r2.toUpperCase().startsWith("SC") == false) goto L31;
        return true;
    L31:
        return false;
    }

    public static void y() {
        com.yy.base.f.l(new a(), 10000);
    }

    public static void z(View r2, int r3) {
        if (r3 == 0) goto L10;
        int r0 = 1;
        if (r3 == 1) goto L7;
        r0 = 2;
        if (r3 == 2) goto L7;
        throw new RuntimeException("unsupported layer type");     // Catch: Exception -> L16
    L7:
        Integer r4 = Integer.valueOf(r0);     // Catch: Exception -> L16
    L12:
        if ((-1) != r4.intValue()) goto L14;
        return;
    L14:
        r2.setLayerType(r4.intValue(), null);     // Catch: Exception -> L16
        return;
    L10:
        r4 = 0;     // Catch: Exception -> L16
    L16:
        e = move-exception;
        com.yy.base.a.d("HardwareUtils", e);
    }
}
