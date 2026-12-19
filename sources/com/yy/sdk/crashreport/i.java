package com.yy.sdk.crashreport;

import android.app.ActivityManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.Environment;
import android.os.Looper;
import android.os.Process;
import android.os.StatFs;
import android.text.TextUtils;
import android.util.Log;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.framework.common.hianalytics.HianalyticsBaseData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.inmobi.commons.core.configs.AdConfig;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import java.util.UUID;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class i {
    private static Context a;
    private static String b;
    private static String c;
    private static String d;
    private static String e;
    private static String f;
    private static boolean g;
    private static String h;
    private static File i;
    private static String j;
    private static String k;
    private static Map<String, String> l;
    private static c.j m;
    private static String n;
    private static int o;
    private static String p;
    private static String q;

    static {
        l = new HashMap();
        n = null;
        o = 0;
        q = null;
    }

    public static String A() {
        return String.format("Android %s", new Object[]{Build.VERSION.RELEASE});
    L4:
        e = move-exception;
        b.d("CrashUtils", E(e));
        return "unknown";
    }

    public static String B() {
        return a.getPackageName();
    }

    public static String C() {
        return String.format("%s %s", new Object[]{Build.MANUFACTURER, Build.MODEL});
    L4:
        b.d("CrashUtils", "get phone model info failed!");
        return "unknown";
    }

    private static String D(Context r3) {
        if (Build.VERSION.SDK_INT < 28) goto L27;
        String r0 = androidx.work.impl.utils.h.a();     // Catch: Throwable -> L24
        if (TextUtils.isEmpty(r0) == true) goto L27;
        return r0;
    L27:
        BufferedReader r1 = new BufferedReader(new FileReader(new File("/proc/" + Process.myPid() + "/cmdline")));     // Catch: Exception -> L9
        String r2 = r1.readLine().trim();     // Catch: Exception -> L9
        r1.close();     // Catch: Exception -> L9
        return r2;
    L9:
        int r4 = Process.myPid();
        ActivityManager r5 = (ActivityManager) r3.getSystemService("activity");
        if (r5 == null) goto L22;
        List<ActivityManager.RunningAppProcessInfo> r6 = r5.getRunningAppProcesses();
        if (r6 == null) goto L35;
        Iterator<ActivityManager.RunningAppProcessInfo> r7 = r6.iterator();
    L15:
        if (r7.hasNext() == false) goto L36;
        ActivityManager.RunningAppProcessInfo r8 = r7.next();
        if (r8.pid != r4) goto L15;
        if (TextUtils.isEmpty(r8.processName) == true) goto L15;
        return r8.processName;
    L36:
        return "";
    L35:
        return "";
    L22:
        return "";
    }

    public static String E(Throwable r2) {
        StringWriter r0 = new StringWriter();
        PrintWriter r1 = new PrintWriter(r0);
        if (r2 == null) goto L5;
        r2.printStackTrace(r1);
    L5:
        String r3 = r0.toString();
        r1.close();
        return r3.trim();
    }

    public static String F(long r2) {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date(r2));
    }

    public static long G() {
    L7:
        b.d("CrashUtils", "get total external storge size failed!");
        return 0;
    L4:
        if (Environment.getExternalStorageState().equals("mounted") == false) goto L11;
        StatFs r3 = new StatFs(Environment.getExternalStorageDirectory().getPath());     // Catch: Throwable -> L7
        return (((long) r3.getBlockCount()) * r3.getBlockSize()) / 1024;
    L11:
        return 0;
    }

    public static long H() {
        StatFs r1 = new StatFs(Environment.getDataDirectory().getPath());     // Catch: Throwable -> L4
        return (((long) r1.getBlockCount()) * r1.getBlockSize()) / 1024;
    L4:
        b.d("CrashUtils", "get tatal internal storge size");
        return 0;
    }

    public static long I() {
        ActivityManager.MemoryInfo r0 = new ActivityManager.MemoryInfo();     // Catch: Throwable -> L4
        ((ActivityManager) a.getSystemService("activity")).getMemoryInfo(r0);     // Catch: Throwable -> L4
        return r0.totalMem / 1024;
    L4:
        b.d("CrashUtils", "get total memory failed");
        return 0;
    }

    public static void J(Context r1, String r2, String r3) {
        a = r1;
        d = r3;
        b = r2;
        long r4 = System.currentTimeMillis();
        e = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date(r4));
    }

    public static boolean K(Context r1) {
        return TextUtils.equals(D(r1), r1.getPackageName());
    }

    public static boolean L(Context r12, String r13, ClassLoader r14) {
        File r0 = new File(r12.getApplicationInfo().nativeLibraryDir);
        ZipFile r2 = null;
        if ("armeabi-v7a".equals(Build.CPU_ABI) == false) goto L16;
        File r1 = new File(r0, "lib" + r13 + "-v7a.so");
        if (r1.exists() == false) goto L16;
        File r6 = new File(r12.getDir("lib_v7a", 0), "lib" + r13 + ".so");
        if (r6.exists() == true) goto L9;
    L10:
        b(r1, r6);
    L12:
        if (r6.exists() == false) goto L16;
        if (r6.length() != r1.length()) goto L16;
        String r3 = r6.getAbsolutePath();
    L17:
        if (r3 != null) goto L22;
        File r7 = new File(r0, "lib" + r13 + ".so");
        if (r7.exists() == false) goto L22;
        r3 = r7.getAbsolutePath();
    L22:
        if (r3 == null) goto L51;
        if (M(r3, r14) == false) goto L51;
        StringBuilder r15 = new StringBuilder();
        r15.append(r3);
    L26:
        r15.append(" loaded");
        f.d("CrashUtils", r15.toString());
        return true;
    L51:
        if (O(r13, r14) == false) goto L57;
        r15 = new StringBuilder();
        r15.append(r13);
        goto L26
    L57:
        File r4 = new File(r12.getDir("lib_ext", 0), "lib" + r13 + ".so");     // Catch: Throwable -> L49
        ZipFile r16 = new ZipFile(new File(r12.getApplicationInfo().sourceDir));     // Catch: Throwable -> L49
    L42:
        r2 = r16;
        goto L43
    L33:
        if (c(r16, r13, r4) == true) goto L35;
    L41:
        r16.close();     // Catch: Throwable -> L48
    L50:
        goto L45
    L35:
        if (r4.length() <= 0) goto L41;
        if (M(r4.getAbsolutePath(), r14) == false) goto L41;
        f.d("CrashUtils", r4.getAbsolutePath() + " loaded");     // Catch: Throwable -> L42
        r16.close();     // Catch: Throwable -> L47
    L40:
        return true;
    L43:
        if (r2 == null) goto L45;
        r2.close();     // Catch: Throwable -> L48
    L45:
        f.b("CrashUtils", r13 + " load failed");
        return false;
    L9:
        if (r1.length() == r6.length()) goto L12;
    L16:
        r3 = null;
        goto L17
    }

    private static boolean M(String r10, ClassLoader r11) {
        Runtime r3 = Runtime.getRuntime();     // Catch: Throwable -> L5 InvocationTargetException -> L8
        Method r4 = r3.getClass().getDeclaredMethod("load", new Class[]{String.class, ClassLoader.class});     // Catch: Throwable -> L5 InvocationTargetException -> L8
        r4.setAccessible(true);     // Catch: Throwable -> L5 InvocationTargetException -> L8
        r4.invoke(r3, new Object[]{r10, r11});     // Catch: Throwable -> L5 InvocationTargetException -> L8
        return true;
    L8:
        e = move-exception;
        f.e("CrashUtils", "Fail to load library", e.getTargetException());
        return false;
    L5:
        th = move-exception;
        f.e("CrashUtils", "Fail to load library", th);
        return false;
    }

    public static boolean N(Context r7, String r8) {
        f.d("CrashUtils", String.format("load library: %s", new Object[]{r8}));
        System.loadLibrary(r8);     // Catch: UnsatisfiedLinkError -> L5
        f.d("CrashUtils", String.format("load library: %s success", new Object[]{r8}));     // Catch: UnsatisfiedLinkError -> L5
        return true;
    L5:
        e = move-exception;
        f.c("CrashUtils", String.format("System.loadLibrary %s failed", new Object[]{r8}), e);
        if (Build.VERSION.SDK_INT <= 24) goto L9;
        return false;
    L9:
        boolean r9 = L(r7, r8, r7.getClassLoader());
        if (r9 == false) goto L12;
        f.d("CrashUtils", String.format("load library: %s success", new Object[]{r8}));
    L13:
        return r9;
    L12:
        f.b("CrashUtils", String.format("load library: %s failed", new Object[]{r8}));
        goto L13
    }

    private static boolean O(String r10, ClassLoader r11) {
        Runtime r3 = Runtime.getRuntime();     // Catch: Throwable -> L5 InvocationTargetException -> L8
        Method r4 = r3.getClass().getDeclaredMethod("loadLibrary", new Class[]{String.class, ClassLoader.class});     // Catch: Throwable -> L5 InvocationTargetException -> L8
        r4.setAccessible(true);     // Catch: Throwable -> L5 InvocationTargetException -> L8
        r4.invoke(r3, new Object[]{r10, r11});     // Catch: Throwable -> L5 InvocationTargetException -> L8
        return true;
    L8:
        e = move-exception;
        f.e("CrashUtils", "Fail to load library", e.getTargetException());
        return false;
    L5:
        th = move-exception;
        f.e("CrashUtils", "Fail to load library", th);
        return false;
    }

    public static void P() {
        b.e("CrashUtils", "\n-------------process cgroup---------", false);
        b.e("CrashUtils", R(), false);
    }

    public static void Q() {
        b.e("CrashUtils", "\n-------------process java callstack---------", false);
        ThreadGroup r1 = Thread.currentThread().getThreadGroup();
    L3:
        ThreadGroup r3 = r1.getParent();
        if (r3 == null) goto L6;
        r1 = r3;
        goto L3
    L6:
        int r4 = r1.activeCount();
        Thread[] r5 = new Thread[r4];
        r1.enumerate(r5);
        int r2 = 0;
    L8:
        if (r2 >= r4) goto L17;
        Thread r10 = r5[r2];
        b.e("CrashUtils", String.format("\n[thread %s, id %d]", new Object[]{r10.getName(), Long.valueOf(r10.getId())}), false);
        StackTraceElement[] r7 = r5[r2].getStackTrace();
        if (r7 == null) goto L16;
        int r8 = 0;
    L13:
        if (r8 >= r7.length) goto L16;
        if (r8 >= 20) goto L16;
        b.e("CrashUtils", "at " + r7[r8].toString(), false);
        r8 = r8 + 1;
    L16:
        r2 = r2 + 1;
        goto L8
    L17:
        Thread r6 = Looper.getMainLooper().getThread();
        b.e("CrashUtils", String.format("\n[thread %s, id %d]", new Object[]{r6.getName(), Long.valueOf(r6.getId())}), false);
        StackTraceElement[] r9 = r6.getStackTrace();
        if (r9 == null) goto L24;
        int r11 = 0;
    L21:
        if (r11 >= r9.length) goto L32;
        if (r11 >= 20) goto L33;
        b.e("CrashUtils", "at " + r9[r11].toString(), false);
        r11 = r11 + 1;
        goto L21
    L33:
        return;
    L32:
        return;
    }

    private static String R() {
        StringBuilder r0 = new StringBuilder();
        BufferedReader r1 = new BufferedReader(new InputStreamReader(new FileInputStream("/proc/self/cgroup")));     // Catch: Throwable -> L18
    L20:
        String r2 = r1.readLine();     // Catch: Throwable -> L10
        if (r2 == null) goto L8;
        r0.append(r2);     // Catch: Throwable -> L10
        r0.append("\n");     // Catch: Throwable -> L10
        goto L17
    L8:
        r1.close();     // Catch: Throwable -> L18
    L10:
        th = move-exception;
        r1.close();     // Catch: Throwable -> L13
    L15:
        throw th;     // Catch: Throwable -> L18
    L13:
        th = move-exception;
        th.addSuppressed(th);     // Catch: Throwable -> L18
    L17:
        return r0.toString();
    }

    public static void S() {
        n = null;
    }

    public static void T(boolean r0) {
        g = r0;
    }

    public static void U(int r0) {
        o = r0;
    }

    public static void V() {
        f = F(System.currentTimeMillis());
    }

    public static void W(Throwable r0) {
        k = E(r0);
    }

    public static void X(Map<String, String> r1) {
        l.clear();     // Catch: Exception -> L4
        l.putAll(r1);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        e.printStackTrace();
    }

    public static synchronized void Y(String r1) {
        monitor-enter(i.class);
        q = r1;     // Catch: Throwable -> L7
        monitor-exit(i.class);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public static void Z(long r0) {
        p = String.valueOf(r0);
    }

    private static String a(byte[] r4) {
        StringBuilder r0 = new StringBuilder();
        if (r4 == null) goto L9;
        int r1 = 0;
    L6:
        if (r1 >= r4.length) goto L9;
        r0.append(Integer.toString((r4[r1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) + 256, 16).substring(1));
        r1 = r1 + 1;
    L9:
        return r0.toString();
    }

    private static String a0(String r3) {
        StringBuilder r0 = new StringBuilder();
        r0.append(a(MessageDigest.getInstance("MD5").digest(r3.getBytes())));     // Catch: NoSuchAlgorithmException -> L5
    L8:
        return r0.toString();
    L5:
        e = move-exception;
        f.c("CrashUtils", "Exception when MD5 %s", e);
        goto L8
    }

    private static void b(File r6, File r7) {
        FileInputStream r2 = null;
    L34:
        e = move-exception;
        f.c("CrashUtils", "Fail to load library", e);
        return;
    L38:
        e = e;
        FileOutputStream r3 = null;
    L61:
        f.c("CrashUtils", "Fail to load library", e);     // Catch: Throwable -> L49
        r7.delete();     // Catch: Throwable -> L49
        if (r2 != null) goto L65;
    L46:
        if (r3 == null) goto L83;
        r3.close();     // Catch: Exception -> L34
    L71:
        return;
    L83:
        return;
    L65:
        r2.close();     // Catch: Exception -> L44
    L44:
        e = move-exception;
        f.c("CrashUtils", "Fail to load library", e);
    L49:
        th = th;
    L50:
        if (r2 != null) goto L63;
    L55:
        if (r3 == null) goto L84;
        r3.close();     // Catch: Exception -> L58
        throw th;
    L58:
        e = move-exception;
        f.c("CrashUtils", "Fail to load library", e);
        throw th;
    L84:
        throw th;
    L63:
        r2.close();     // Catch: Exception -> L53
    L53:
        e = move-exception;
        f.c("CrashUtils", "Fail to load library", e);
    L36:
        th = th;
        r3 = null;
        goto L50
    L4:
        if (r7.exists() == false) goto L7;
        r7.delete();     // Catch: Throwable -> L36 Exception -> L38
    L7:
        if (r6.exists() == false) goto L25;
        byte[] r4 = new byte[2048];     // Catch: Throwable -> L36 Exception -> L38
        FileInputStream r5 = new FileInputStream(r6);     // Catch: Throwable -> L36 Exception -> L38
        FileOutputStream r8 = new FileOutputStream(r7);     // Catch: Throwable -> L19 Exception -> L22
    L74:
        int r9 = r5.read(r4);     // Catch: Throwable -> L15 Exception -> L17
        if (r9 == (-1)) goto L14;
        r8.write(r4, 0, r9);     // Catch: Throwable -> L15 Exception -> L17
    L14:
        r2 = r5;
    L26:
        if (r2 != null) goto L67;
    L31:
        if (r8 == null) goto L81;
        r8.close();     // Catch: Exception -> L34
        goto L71
    L81:
        return;
    L67:
        r2.close();     // Catch: Exception -> L29
    L29:
        e = move-exception;
        f.c("CrashUtils", "Fail to load library", e);
    L17:
        e = move-exception;
        r3 = r8;
        e = e;
    L24:
        r2 = r5;
    L15:
        th = move-exception;
        r3 = r8;
        th = th;
    L21:
        r2 = r5;
        goto L50
    L22:
        e = e;
        r3 = null;
    L19:
        th = th;
        r3 = null;
        goto L21
    L25:
        r8 = null;
        goto L26
    }

    public static String b0(byte[] r6) {
        char[] r0 = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
        StringBuffer r1 = new StringBuffer();
        int r2 = r6.length;
        int r3 = 0;
    L3:
        if (r3 >= r2) goto L8;
        byte r4 = r6[r3];
        int r5 = (r4 & 240) >> 4;
        r1.append(r0[r5]);
        r1.append(r0[r4 & 15]);
        r3 = r3 + 1;
        if (r3 >= r2) goto L3;
        r1.append(':');
        goto L3
    L8:
        return r1.toString();
    }

    private static boolean c(ZipFile r10, String r11, File r12) {
        InputStream r5 = null;
        if ("armeabi-v7a".equals(Build.CPU_ABI) == false) goto L7;
        ZipEntry r2 = r10.getEntry("lib/armeabi-v7a/lib" + r11 + ".so");
        if (r2 != null) goto L8;
        r2 = r10.getEntry("lib/armeabi/lib" + r11 + "-v7a.so");
    L8:
        if (r2 != null) goto L11;
        r2 = r10.getEntry("lib/armeabi/lib" + r11 + ".so");
    L11:
        if (r2 != null) goto L14;
        return false;
    L14:
        if (r2.getSize() != r12.length()) goto L17;
        return true;
    L17:
        if (r12.exists() == false) goto L59;
        r12.delete();
    L59:
        InputStream r13 = r10.getInputStream(r2);     // Catch: Throwable -> L38
        FileOutputStream r3 = new FileOutputStream(r12);     // Catch: Throwable -> L36
        byte[] r14 = new byte[2048];     // Catch: Throwable -> L50
    L23:
        int r4 = r13.read(r14);     // Catch: Throwable -> L50
        if (r4 == (-1)) goto L63;
        r3.write(r14, 0, r4);     // Catch: Throwable -> L50
    L63:
        r13.close();     // Catch: Exception -> L29
    L51:
        r3.close();     // Catch: Exception -> L33
    L35:
        return true;
    L33:
        e = move-exception;
        f.c("CrashUtils", "Fail to load library", e);
    L29:
        e = move-exception;
        f.c("CrashUtils", "Fail to load library", e);
    L37:
        r5 = r13;
    L39:
        if (r5 != null) goto L53;
    L44:
        if (r3 != null) goto L61;
    L49:
        return false;
    L61:
        r3.close();     // Catch: Exception -> L47
    L47:
        e = move-exception;
        f.c("CrashUtils", "Fail to load library", e);
        goto L49
    L53:
        r5.close();     // Catch: Exception -> L42
    L42:
        e = move-exception;
        f.c("CrashUtils", "Fail to load library", e);
    L36:
        r3 = null;
    L38:
        r3 = null;
        goto L39
    L7:
        r2 = null;
        goto L8
    }

    public static String d() {
        return b;
    }

    public static String e() {
        return e;
    }

    public static String f() {
        return d;
    }

    public static String g() {
        String r0 = j;
        if (r0 != null) goto L11;
        PackageInfo r1 = a.getPackageManager().getPackageInfo(a.getPackageName(), 64);     // Catch: Throwable -> L6
        MessageDigest r2 = MessageDigest.getInstance("MD5");     // Catch: Throwable -> L6
        r2.update(r1.signatures[0].toByteArray());     // Catch: Throwable -> L6
        return b0(r2.digest());
    L6:
        th = move-exception;
        b.d("CrashUtils", E(th));
        return "unknown";
    L11:
        return r0;
    }

    public static String h() {
        String r0 = c;
        if (r0 != null) goto L11;
        return a.getPackageManager().getPackageInfo(a.getPackageName(), 0).versionName;
    L6:
        th = move-exception;
        Log.i("CrashUtils", E(th));
        return "unknown";
    L11:
        return r0;
    }

    public static long i() {
        ActivityManager.MemoryInfo r0 = new ActivityManager.MemoryInfo();     // Catch: Throwable -> L4
        ((ActivityManager) a.getSystemService("activity")).getMemoryInfo(r0);     // Catch: Throwable -> L4
        return r0.availMem / 1024;
    L4:
        b.d("CrashUtils", "get avail memory failed!");
        return 0;
    }

    public static long j() {
    L8:
        b.d("CrashUtils", "get available external storge size failed!");
        return 0;
    L4:
        if (Environment.getExternalStorageState().equals("mounted") == false) goto L7;
        StatFs r3 = new StatFs(Environment.getExternalStorageDirectory().getPath());     // Catch: Throwable -> L8
        return (((long) r3.getAvailableBlocks()) * r3.getBlockSize()) / 1024;
    L7:
        return 0;
    }

    public static long k() {
        StatFs r1 = new StatFs(Environment.getDataDirectory().getPath());     // Catch: Throwable -> L4
        return (((long) r1.getAvailableBlocks()) * r1.getBlockSize()) / 1024;
    L4:
        b.d("CrashUtils", "get available internal storge size failed");
        return 0;
    }

    public static String l(long r2) {
        SimpleDateFormat r0 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        r0.setTimeZone(TimeZone.getTimeZone("Asia/Shanghai"));
        return r0.format(new Date(r2));
    }

    public static boolean m() {
        return g;
    }

    public static String n() {
        if (n != null) goto L8;
        n = CrashHandler.getCrashId();     // Catch: Exception -> L6
    L6:
        n = UUID.randomUUID().toString();
    L8:
        return n;
    }

    public static String o() {
        return f;
    }

    public static String p() {
        return String.valueOf(Process.myPid());
    }

    public static String q() {
        String r0 = k;
        if (r0 == null) goto L5;
        return r0;
    L5:
        return "";
    }

    public static String r() {
        if (o != 0) goto L6;
        o = Process.myPid();
    L6:
        return String.valueOf(o);
    }

    public static String s() {
        JSONObject r1 = new JSONObject();     // Catch: Throwable -> L12
        r1.put("ver", h());     // Catch: Exception -> L6 Throwable -> L12
        r1.put("jmej", com.yy.sdk.crashreport.util.a.b(v()));     // Catch: Exception -> L6 Throwable -> L12
        r1.put("pkg_name", B());     // Catch: Exception -> L6 Throwable -> L12
        r1.put(RemoteMessageConst.FROM, f());     // Catch: Exception -> L6 Throwable -> L12
        r1.put(HiAnalyticsConstant.HaKey.BI_KEY_APPID, d());     // Catch: Exception -> L6 Throwable -> L12
        String r2 = r1.toString();     // Catch: Throwable -> L12
    L20:
        f.a("CrashUtils", String.format("dau info : %s", new Object[]{r2}));
        return r2;
    L6:
        e = move-exception;
        String r3 = E(e);     // Catch: Throwable -> L12
        if (r3.length() != 0) goto L10;
        r3 = "add report id error , error msg is null";
    L10:
        b.d("CrashUtils", r3);     // Catch: Throwable -> L12
        return r3;
    L12:
        th = move-exception;
        r2 = E(th);
        if (r2 != null) goto L16;
    L18:
        r2 = "json error, msg is null";
    L19:
        b.d("CrashUtils", r2);
        goto L20
    L16:
        if (r2.isEmpty() == true) goto L18;
        goto L18
    }

    public static String t() {
        if (h == null) goto L10;
        File r1 = i;
        if (r1 == null) goto L10;
        if (r1.exists() == false) goto L10;
        return h;
    L10:
        com.yy.sdk.crashreport.file.a r2 = com.yy.sdk.crashreport.file.a.c(a);
        File r3 = r2.a(CrashHianalyticsData.EVENT_ID_CRASH, Boolean.TRUE);
    L22:
        e = move-exception;
        f.c("CrashUtils", "getDumpDirectory error: " + h, e);
        r3 = r2.a(CrashHianalyticsData.EVENT_ID_CRASH, Boolean.FALSE);
        r3.mkdirs();
    L24:
        h = r3.getAbsolutePath();
        i = r3;
        f.d("CrashUtils", "getDumpDirectory: " + h);
        return h;
    L12:
        if (r3.exists() == false) goto L14;
    L16:
        File r4 = new File(r3, ".check");     // Catch: Exception -> L22
        if (r4.exists() == true) goto L24;
        if (r4.createNewFile() == true) goto L24;
        f.d("CrashUtils", "getDumpDirectory create check file fail");     // Catch: Exception -> L22
        r3 = r2.a(CrashHianalyticsData.EVENT_ID_CRASH, Boolean.FALSE);     // Catch: Exception -> L22
        r3.mkdirs();     // Catch: Exception -> L22
        goto L24
    L14:
        if (r3.mkdirs() == true) goto L16;
        f.d("CrashUtils", "getDumpDirectory mkdirs fail");     // Catch: Exception -> L22
        r3 = r2.a(CrashHianalyticsData.EVENT_ID_CRASH, Boolean.FALSE);     // Catch: Exception -> L22
        r3.mkdirs();     // Catch: Exception -> L22
        goto L16
    }

    private static JSONObject u() throws JSONException {
        JSONObject r0 = new JSONObject();
        StringBuilder r1 = new StringBuilder();
        Map<String, String> r2 = l;
        if (r2 == null) goto L11;
        Iterator<Map.Entry<String, String>> r3 = r2.entrySet().iterator();
    L6:
        if (r3.hasNext() == false) goto L11;
        Map.Entry<String, String> r5 = r3.next();
        if (r1.length() <= 0) goto L10;
        r1.append(",");
    L10:
        r1.append(r5.getKey());
        r1.append(":");
        r1.append(r5.getValue());
    L11:
        c.j r4 = m;
        if (r4 == null) goto L22;
        Map<String, String> r6 = r4.a();
        if (r6 == null) goto L22;
        Iterator<Map.Entry<String, String>> r7 = r6.entrySet().iterator();
    L17:
        if (r7.hasNext() == false) goto L22;
        Map.Entry<String, String> r8 = r7.next();
        if (r1.length() <= 0) goto L21;
        r1.append(",");
    L21:
        r1.append(r8.getKey());
        r1.append(":");
        r1.append(r8.getValue());
    L22:
        r0.put("description", r1.toString());
        return r0;
    }

    public static synchronized String v() {
        monitor-enter(i.class);
    L13:
        th = move-exception;
        throw th;
    L5:
        if (TextUtils.isEmpty(q) == false) goto L10;
        SharedPreferences r1 = a.getSharedPreferences("CrashUtils_preferences", 0);     // Catch: Throwable -> L13
        String r2 = r1.getString("uuid", null);     // Catch: Throwable -> L13
        if (TextUtils.isEmpty(r2) == false) goto L9;
        r2 = a0(UUID.randomUUID().toString());     // Catch: Throwable -> L13
        r1.edit().putString("uuid", r2).apply();     // Catch: Throwable -> L13
    L9:
        q = r2;     // Catch: Throwable -> L13
    L10:
        String r3 = q;     // Catch: Throwable -> L13
        monitor-exit(i.class);
        return r3;
    }

    private static String w() {
        return String.valueOf(ActivityHistory.INSTANCE.getLastTrimLevel());
    }

    public static String x(CrashInfo r6) {
        return z(r6.crashId, r6.crashType, l(System.currentTimeMillis()), o(), q(), 0);
    }

    public static String y(String r6, String r7, long r8, String r10, int r11) {
        return z(r6, r7, l(r8), F(r8), r10, r11);
    }

    public static String z(String r10, String r11, String r12, String r13, String r14, int r15) {
        String r5 = "get device info error, msg is null";
        JSONObject r8 = new JSONObject();     // Catch: Throwable -> L42
        r8.put("report_id", r10);     // Catch: Exception -> L36 Throwable -> L42
    L55:
        r8.put(HianalyticsBaseData.SDK_VERSION, "2.8.6");     // Catch: Throwable -> L18
        if (r11 != CrashInfo.CrashType.toString(4)) goto L9;
        r8.put("launch_time", r12);     // Catch: Throwable -> L18
    L10:
        r8.put("crash_time", r12);     // Catch: Throwable -> L18
        r8.put(CrashHianalyticsData.CRASH_TYPE, r11);     // Catch: Throwable -> L18
        r8.put("localTime", r13);     // Catch: Throwable -> L18
        r8.put("pkg_name", B());     // Catch: Throwable -> L18
        r8.put("app_version", h());     // Catch: Throwable -> L18
        r8.put("auth_md5", g());     // Catch: Throwable -> L18
        r8.put("app_market", f());     // Catch: Throwable -> L18
        r8.put("sys_os_ver", A());     // Catch: Throwable -> L18
        r8.put("crash_process", p());     // Catch: Throwable -> L18
        r8.put("crash_thread", r());     // Catch: Throwable -> L18
        r8.put("crash_device", v());     // Catch: Throwable -> L18
        r8.put("crash_device_model", C());     // Catch: Throwable -> L18
        r8.put("is_low_mem", w());     // Catch: Throwable -> L18
        r8.put("flow_tracks", ActivityHistory.INSTANCE.getHistory());     // Catch: Throwable -> L18
        r8.put("ext_info", u());     // Catch: Throwable -> L18
        r8.put("uid", p);     // Catch: Throwable -> L18
        if (r15 <= 0) goto L14;
        r8.put("feedback_module_id", String.valueOf(r15));     // Catch: Throwable -> L18
    L14:
        if (r14.length() <= 512) goto L16;
        r14 = r14.substring(0, 510);     // Catch: Throwable -> L18
    L16:
        r8.put("exception_description", r14);     // Catch: Throwable -> L18
    L57:
        JSONObject r16 = new JSONObject();     // Catch: Throwable -> L27
        r16.put("RAM", i());     // Catch: Throwable -> L27
        r16.put("ROM", k());     // Catch: Throwable -> L27
        r16.put("SD", j());     // Catch: Throwable -> L27
        r8.put("runtime_avail", r16);     // Catch: Throwable -> L27
        JSONObject r17 = new JSONObject();     // Catch: Throwable -> L27
        r17.put("RAM", I());     // Catch: Throwable -> L27
        r17.put("ROM", H());     // Catch: Throwable -> L27
        r17.put("SD", G());     // Catch: Throwable -> L27
        r8.put("runtime_total", r17);     // Catch: Throwable -> L27
    L35:
        String r18 = r8.toString();     // Catch: Throwable -> L42
    L50:
        f.b("CrashUtils", String.format("%s crash info : %s", new Object[]{d(), r18}));
        return r18;
    L27:
        th = move-exception;
        String r19 = E(th);     // Catch: Throwable -> L42
        if (r19 != null) goto L31;
    L34:
        r8.put("runtime_avail", r5);     // Catch: Throwable -> L42
        b.d("CrashUtils", r5);     // Catch: Throwable -> L42
        goto L35
    L31:
        if (r19.isEmpty() == true) goto L34;
        r5 = r19;
        goto L34
    L9:
        r8.put("launch_time", e());     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        String r110 = E(th);     // Catch: Throwable -> L42
        if (r110 != null) goto L22;
    L23:
        r110 = "get device info error, msg is null";
    L24:
        r8.put("pkg_name", r110);     // Catch: Throwable -> L42
        b.d("CrashUtils", r110);     // Catch: Throwable -> L42
        goto L57
    L22:
        if (r110.isEmpty() == false) goto L24;
    L36:
        e = move-exception;
        String r111 = E(e);     // Catch: Throwable -> L42
        if (r111.length() != 0) goto L40;
        r111 = "add report id error , error msg is null";
    L40:
        b.d("CrashUtils", r111);     // Catch: Throwable -> L42
        return r111;
    L42:
        th = move-exception;
        r18 = E(th);
        if (r18 != null) goto L46;
    L48:
        r18 = "json error, msg is null";
    L49:
        b.d("CrashUtils", r18);
        goto L50
    L46:
        if (r18.isEmpty() == true) goto L48;
        goto L48
    }
}
