package com.apm.insight.nativecrash;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.apm.insight.b.f;
import com.apm.insight.b.g;
import com.apm.insight.i;
import com.apm.insight.l.o;
import com.apm.insight.l.u;
import com.apm.insight.l.x;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class NativeImpl {
    private static volatile boolean a = false;
    private static volatile boolean b = false;
    private static boolean c = true;

    static {
    }

    public NativeImpl() {
    }

    public static int a(int r2) {
        if (a == false) goto L8;
        if (r2 < 0) goto L8;
        return doLock("", r2);
    L8:
        return -1;
    }

    public static String a(String r1) {
        if (a == true) goto L7;
        return null;
    L7:
        return doGetCrashHeader(r1);
    }

    public static void a(int r1, String r2) {
        if (a == true) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r2) == true) goto L13;
        doWriteFile(r1, r2, r2.length());     // Catch: Throwable -> L9
        return;
    L14:
        return;
    }

    public static void a(long r0) {
    }

    public static void a(File r2) {
        if (a == true) goto L5;
        return;
    L5:
        String r0 = o.c(r2).getAbsolutePath();
        String r1 = o.d(r2).getAbsolutePath();
        doRebuildTombstone(r0, o.b(r2).getAbsolutePath(), r1);
    }

    public static void a(String r1, String r2, String r3) {
        if (a == true) goto L8;
        return;
    L8:
        doDumpLogcat(r1, r2, r3);     // Catch: Throwable -> L7
        return;
    }

    public static void a(boolean r1) {
        c = r1;
        if (a == true) goto L5;
        return;
    L5:
        doSetResendSigQuit(r1 ? 1 : 0);
    }

    public static boolean a() {
        if (b == true) goto L5;
        b = true;
        if (a == true) goto L10;
        a = u.a("apminsighta");
    L10:
        return a;
    L5:
        return a;
    }

    public static boolean a(@NonNull Context r5) {
        boolean r0 = a();
        if (r0 == false) goto L9;
        String r1 = o.j(r5) + "/apminsight";
        if (new File(r5.getApplicationInfo().nativeLibraryDir, "libapminsightb.so").exists() == false) goto L7;
        String r6 = r5.getApplicationInfo().nativeLibraryDir;
    L8:
        doStart(Build.VERSION.SDK_INT, r6, r1, i.f(), i.l());
        goto L9
    L7:
        r6 = com.apm.insight.h.b.a();
        com.apm.insight.h.b.b("apminsightb");
    L9:
        return r0;
    }

    public static int b() {
        if (a == true) goto L7;
        return -1;
    L7:
        return doCreateCallbackThread();
    }

    public static void b(int r1) {
        if (a == true) goto L8;
        return;
    L8:
        doCloseFile(r1);     // Catch: Throwable -> L7
        return;
    }

    public static void b(long r1) {
        if (a == true) goto L8;
        return;
    L8:
        doSetAlogFlushAddr(r1);     // Catch: Throwable -> L7
        return;
    }

    public static void b(String r1) {
        if (a == true) goto L5;
        return;
    L5:
        doDumpHprof(r1);
    }

    public static int c(String r2) {
        if (a == true) goto L5;
    L9:
        return -1;
    L5:
        if (TextUtils.isEmpty(r2) == true) goto L9;
        return doLock(r2, -1);
    }

    public static long c(int r2) {
        if (a == true) goto L7;
        return 0;
    L7:
        return doGetThreadCpuTime(r2);
    }

    public static void c() {
    }

    public static void c(long r1) {
        if (a == true) goto L8;
        return;
    L8:
        doSetAlogLogDirAddr(r1);     // Catch: Throwable -> L7
        return;
    }

    public static void d(String r1) {
        if (a == true) goto L8;
        return;
    L8:
        doDumpMemInfo(r1);     // Catch: Throwable -> L7
        return;
    }

    public static boolean d() {
        if (a == true) goto L8;
        return false;
    L8:
        return doCheckNativeCrash();
    L7:
        return false;
    }

    @Keep
    private static native boolean doCheckNativeCrash();

    @Keep
    private static native void doCloseFile(int r0);

    @Keep
    private static native int doCreateCallbackThread();

    @Keep
    private static native void doDump(String r0);

    @Keep
    private static native void doDumpFds(String r0);

    @Keep
    private static native void doDumpHprof(String r0);

    @Keep
    private static native void doDumpLogcat(String r0, String r1, String r2);

    @Keep
    private static native void doDumpMaps(String r0);

    @Keep
    private static native void doDumpMemInfo(String r0);

    @Keep
    private static native void doDumpThreads(String r0);

    @Keep
    private static native long doGetAppCpuTime();

    @Keep
    private static native long doGetChildCpuTime();

    @Keep
    private static native String doGetCrashHeader(String r0);

    @Keep
    private static native long doGetDeviceCpuTime();

    @Keep
    private static native int doGetFDCount();

    @Keep
    private static native String[] doGetFdDump(int r0, int r1, int[] r2, String[] r3);

    @Keep
    private static native long doGetFreeMemory();

    @Keep
    private static native long doGetThreadCpuTime(int r0);

    @Keep
    private static native int doGetThreadsCount();

    @Keep
    private static native long doGetTotalMemory();

    @Keep
    private static native long doGetVMSize();

    @Keep
    private static native void doInitThreadDump();

    @Keep
    private static native int doLock(String r0, int r1);

    @Keep
    private static native int doOpenFile(String r0);

    @Keep
    private static native void doRebuildTombstone(String r0, String r1, String r2);

    @Keep
    private static native void doSetAlogConfigPath(String r0);

    @Keep
    private static native void doSetAlogFlushAddr(long r0);

    @Keep
    private static native void doSetAlogLogDirAddr(long r0);

    @Keep
    private static native void doSetResendSigQuit(int r0);

    @Keep
    private static native void doSetUploadEnd();

    @Keep
    private static native void doSignalMainThread();

    @Keep
    private static native int doStart(int r0, String r1, String r2, String r3, int r4);

    @Keep
    private static native void doStartAnrMonitor(int r0);

    @Keep
    private static native void doWriteFile(int r0, String r1, int r2);

    public static void e(String r1) {
        if (a == true) goto L8;
        return;
    L8:
        doDumpFds(r1);     // Catch: Throwable -> L7
        return;
    }

    public static boolean e() {
        if (a == true) goto L8;
        return false;
    L8:
        return is64Bit();
    L7:
        return false;
    }

    public static void f() {
        x.a(new AnonymousClass1(), "NPTH-AnrMonitor");
    }

    public static void f(String r1) {
        if (a == true) goto L8;
        return;
    L8:
        doDumpMaps(r1);     // Catch: Throwable -> L7
        return;
    }

    public static void g(String r1) {
        if (a == true) goto L8;
        return;
    L8:
        doDumpThreads(r1);     // Catch: Throwable -> L7
        return;
    }

    public static boolean g() {
        return c;
    }

    public static int h(String r2) {
        if (a == true) goto L8;
        return -1;
    L8:
        return doOpenFile(r2);
    L7:
        return -1;
    }

    public static void h() {
        if (a == true) goto L5;
        return;
    L5:
        doSignalMainThread();
    }

    @Keep
    private static void handleNativeCrash(String r0) {
        b.onNativeCrash(r0);
    }

    public static void i() {
        if (a == true) goto L5;
        return;
    L5:
        doSetUploadEnd();
    }

    public static void i(String r1) {
        if (a == true) goto L5;
        return;
    L5:
        doDump(r1);
    }

    @Keep
    private static native boolean is64Bit();

    public static void j() {
        if (a == true) goto L5;
        return;
    L5:
        doInitThreadDump();
    }

    static /* synthetic */ void k() {
        l();
    }

    private static void l() {
        if (a == true) goto L8;
        return;
    L8:
        doStartAnrMonitor(Build.VERSION.SDK_INT);     // Catch: Throwable -> L7
        return;
    }

    @Keep
    private static void reportEventForAnrMonitor() {
        System.currentTimeMillis();     // Catch: Throwable -> L4
        i.j();     // Catch: Throwable -> L4
        f.b(true);     // Catch: Throwable -> L4
        com.apm.insight.b.d.b();     // Catch: Throwable -> L4
        g.a(i.g()).a().e();     // Catch: Throwable -> L4
        return;
    }
}
