package com.apm.insight.l;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Debug;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    private static String a;
    private static Class<?> b;
    private static Field c;
    private static Field d;
    private static boolean e;

    static {
    }

    private static long a(int r4) {
        if (r4 >= 0) goto L6;
        return 0;
    L6:
        return ((long) r4) * 1024;
    }

    public static ActivityManager.ProcessErrorStateInfo a(Context r7, int r8) {
        ActivityManager r9 = (ActivityManager) r7.getSystemService("activity");
        if (r9 != null) goto L5;
        return null;
    L5:
        int r1 = Process.myPid();
        int r2 = 0;
    L6:
        if (r2 >= r8) goto L24;
        List<ActivityManager.ProcessErrorStateInfo> r3 = r9.getProcessesInErrorState();
        if (r3 == null) goto L18;
        Iterator<ActivityManager.ProcessErrorStateInfo> r4 = r3.iterator();
    L11:
        if (r4.hasNext() == false) goto L18;
        ActivityManager.ProcessErrorStateInfo r5 = r4.next();
        if (r5.pid != r1) goto L11;
        if (r5.condition != 2) goto L11;
        return r5;
    L18:
        r2 = r2 + 1;
        if (r8 == r2) goto L24;
        if (com.apm.insight.b.f.a() == true) goto L24;
        SystemClock.sleep(200);
    L24:
        return null;
    }

    private static String a() {
        BufferedReader r1 = new BufferedReader(new InputStreamReader(new FileInputStream("/proc/" + Process.myPid() + "/cmdline"), "iso-8859-1"));     // Catch: Throwable -> L11
        StringBuilder r2 = new StringBuilder();     // Catch: Throwable -> L14
    L5:
        int r3 = r1.read();     // Catch: Throwable -> L14
        if (r3 <= 0) goto L8;
        r2.append((char) r3);     // Catch: Throwable -> L14
        goto L5
    L8:
        String r0 = r2.toString();     // Catch: Throwable -> L14
        k.a(r1);
        return r0;
    L12:
        k.a(r1);
        return null;
    L11:
        r1 = null;
        goto L12
    }

    public static void a(Context r1, JSONObject r2) {
        a(r2);     // Catch: Throwable -> L7
        ActivityManager r3 = (ActivityManager) r1.getSystemService("activity");     // Catch: Throwable -> L7
        if (r3 == null) goto L5;
        b(r2, r3);     // Catch: Throwable -> L7
    L5:
        a(r2, r3);     // Catch: Throwable -> L7
        return;
    }

    public static void a(String r0) {
        a = r0;
    }

    private static void a(JSONObject r6) {
        Debug.MemoryInfo r1 = new Debug.MemoryInfo();
        Debug.getMemoryInfo(r1);
        JSONObject r2 = new JSONObject();
        r2.put("dalvikPrivateDirty", a(r1.dalvikPrivateDirty));
        r2.put("dalvikPss", a(r1.dalvikPss));
        r2.put("dalvikSharedDirty", a(r1.dalvikSharedDirty));
        r2.put("nativePrivateDirty", a(r1.nativePrivateDirty));
        r2.put("nativePss", a(r1.nativePss));
        r2.put("nativeSharedDirty", a(r1.nativeSharedDirty));
        r2.put("otherPrivateDirty", a(r1.otherPrivateDirty));
        r2.put("otherPss", a(r1.otherPss));
        r2.put("otherSharedDirty", r1.otherSharedDirty);
        if (Build.VERSION.SDK_INT >= 23) goto L10;
    L7:
        r2.put("totalPrivateClean", c.a(r1));
        r2.put("totalPrivateDirty", r1.getTotalPrivateDirty());
        r2.put("totalPss", a(r1.getTotalPss()));
        r2.put("totalSharedClean", c.b(r1));
        r2.put("totalSharedDirty", a(r1.getTotalSharedDirty()));
        r2.put("totalSwappablePss", a(c.c(r1)));
        r6.put("memory_info", r2);
        return;
    L10:
        String r3 = y.a(r1, "summary.graphics");     // Catch: Throwable -> L9
        if (TextUtils.isEmpty(r3) == true) goto L7;
        r2.put("summary.graphics", a(Integer.parseInt(r3)));     // Catch: Throwable -> L9
        goto L7
    }

    private static void a(JSONObject r11, ActivityManager r12) {
        JSONObject r0 = new JSONObject();
        boolean r3 = true;
        if (Debug.getNativeHeapAllocatedSize() <= 209715200) goto L5;
        boolean r1 = true;
    L6:
        com.apm.insight.entity.a.a(r11, "filters", "native_heap_leak", String.valueOf(r1));
        r0.put("native_heap_size", Debug.getNativeHeapSize());
        r0.put("native_heap_alloc_size", Debug.getNativeHeapAllocatedSize());
        r0.put("native_heap_free_size", Debug.getNativeHeapFreeSize());
        Runtime r2 = Runtime.getRuntime();
        long r5 = r2.maxMemory();
        long r7 = r2.freeMemory();
        long r9 = r2.totalMemory();
        r0.put("max_memory", r5);
        r0.put("free_memory", r7);
        r0.put("total_memory", r9);
        if ((r9 - r7) > (r5 * 0.95f)) goto L10;
        r3 = false;
    L10:
        com.apm.insight.entity.a.a(r11, "filters", "java_heap_leak", String.valueOf(r3));
        if (r12 == null) goto L13;
        r0.put("memory_class", r12.getMemoryClass());
        r0.put("large_memory_class", r12.getLargeMemoryClass());
    L13:
        r11.put("app_memory_info", r0);
        return;
    L5:
        r1 = false;
        goto L6
    }

    public static boolean a(Context r1) {
        if (r1 != null) goto L6;
        return com.apm.insight.runtime.a.b.d().f();
    L6:
        if (com.apm.insight.runtime.a.b.d().f() == false) goto L8;
    L11:
        return true;
    L8:
        if (f(r1) == true) goto L11;
        return false;
    }

    private static void b(JSONObject r4, ActivityManager r5) {
        JSONObject r0 = new JSONObject();
        ActivityManager.MemoryInfo r1 = new ActivityManager.MemoryInfo();
        r5.getMemoryInfo(r1);
        r0.put("availMem", r1.availMem);
        r0.put("lowMemory", r1.lowMemory);
        r0.put("threshold", r1.threshold);
        r0.put("totalMem", n.a(r1));
        r4.put("sys_memory_info", r0);
    }

    public static boolean b(Context r4) {
        String r0 = c(r4);
        if (r0 == null) goto L8;
        if (r0.contains(":") == false) goto L8;
        return false;
    L8:
        if (r0 != null) goto L10;
    L12:
        if (r0 != null) goto L14;
        return false;
    L14:
        if (r0.equals(r4.getApplicationInfo().processName) == false) goto L18;
        return true;
    L18:
        return false;
    L10:
        if (r0.equals(r4.getPackageName()) == false) goto L12;
        return true;
    }

    public static String c(Context r3) {
        if (TextUtils.isEmpty(a) == false) goto L5;
        int r0 = Process.myPid();     // Catch: Throwable -> L15
        ActivityManager r4 = (ActivityManager) r3.getSystemService("activity");     // Catch: Throwable -> L15
        if (r4 == null) goto L16;
        Iterator<ActivityManager.RunningAppProcessInfo> r5 = r4.getRunningAppProcesses().iterator();     // Catch: Throwable -> L15
    L10:
        if (r5.hasNext() == false) goto L16;
        ActivityManager.RunningAppProcessInfo r1 = r5.next();     // Catch: Throwable -> L15
        if (r1.pid != r0) goto L10;
        String r6 = r1.processName;     // Catch: Throwable -> L15
        a = r6;     // Catch: Throwable -> L15
        return r6;
    L16:
        String r7 = a();
        a = r7;
        if (r7 != null) goto L25;
        return "";
    L25:
        return r7;
    L5:
        return a;
    }

    public static String d(Context r1) {
        Class<?> r2 = g(r1);
        if (c != null) goto L8;
        if (r2 == null) goto L8;
        c = r2.getDeclaredField("VERSION_NAME");     // Catch: NoSuchFieldException -> L7
    L8:
        Field r3 = c;
        if (r3 != null) goto L16;
        return "";
    L16:
        return String.valueOf(r3.get(null));
    L20:
        return "";
    }

    public static int e(Context r1) {
        Class<?> r2 = g(r1);
        if (d != null) goto L8;
        if (r2 == null) goto L8;
        d = r2.getDeclaredField("VERSION_CODE");     // Catch: NoSuchFieldException -> L7
    L8:
        Field r3 = d;
        if (r3 != null) goto L16;
        return -1;
    L16:
        return ((Integer) r3.get(null)).intValue();
    L20:
        return -1;
    }

    private static boolean f(Context r5) {
        String r0 = r5.getPackageName();
        ActivityManager r6 = (ActivityManager) r5.getSystemService("activity");     // Catch: Throwable -> L16
        if (r6 != null) goto L6;
        return false;
    L6:
        List<ActivityManager.RunningAppProcessInfo> r7 = r6.getRunningAppProcesses();     // Catch: Throwable -> L16
        if (r7 == null) goto L15;
        Iterator<ActivityManager.RunningAppProcessInfo> r8 = r7.iterator();     // Catch: Throwable -> L16
    L10:
        if (r8.hasNext() == false) goto L15;
        ActivityManager.RunningAppProcessInfo r2 = r8.next();     // Catch: Throwable -> L16
        if (r2.importance != 100) goto L10;
        return r0.equals(r2.pkgList[0]);
    L15:
        return false;
    }

    private static Class<?> g(Context r1) {
        if (b != null) goto L9;
        if (e == true) goto L9;
        b = Class.forName(r1.getPackageName() + ".BuildConfig");     // Catch: ClassNotFoundException -> L10
    L7:
        e = true;
    L9:
        return b;
    }
}
