package com.apm.insight.runtime;

import android.app.Application;
import android.content.Context;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.apm.insight.CrashType;
import com.apm.insight.ICrashCallback;
import com.apm.insight.IOOMCallback;
import com.apm.insight.nativecrash.NativeImpl;
import java.io.File;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class o {
    private static boolean a;
    private static boolean b;
    private static boolean c;
    private static boolean d;
    private static boolean e;
    private static c f;
    private static volatile boolean g;
    private static boolean h;

    static {
        f = new c();
        g = false;
        h = false;
    }

    public static c a() {
        return f;
    }

    public static void a(long r0) {
        NativeImpl.a(r0);
    }

    public static synchronized void a(@NonNull Application r3, @NonNull Context r4, boolean r5, boolean r6, boolean r7, boolean r8, long r9) {
        monitor-enter(o.class);
        long r0 = SystemClock.uptimeMillis();     // Catch: Throwable -> L44
        if (a == false) goto L9;
        monitor-exit(o.class);
        return;
    L9:
        a = true;     // Catch: Throwable -> L44
        if (r4 == null) goto L43;
        if (r3 == null) goto L43;
        com.apm.insight.i.a(r3, r4);     // Catch: Throwable -> L44
        if (com.apm.insight.i.t() == true) goto L15;
    L23:
        if (r5 == true) goto L25;
        if (r6 == true) goto L25;
    L31:
        NativeImpl.a();     // Catch: Throwable -> L44
        if (r7 == false) goto L37;
        boolean r10 = NativeImpl.a(r4);     // Catch: Throwable -> L44
        d = r10;     // Catch: Throwable -> L44
        if (r10 == true) goto L37;
        e = true;     // Catch: Throwable -> L44
    L37:
        if (Looper.myLooper() != Looper.getMainLooper()) goto L39;
        g = true;     // Catch: Throwable -> L44
        NativeImpl.h();     // Catch: Throwable -> L44
    L39:
        g(r8);     // Catch: Throwable -> L44
        com.apm.insight.l.q.a("Npth.init takes " + (SystemClock.uptimeMillis() - r0) + " ms.");     // Catch: Throwable -> L44
        monitor-exit(o.class);
        return;
    L25:
        com.apm.insight.g.a r11 = com.apm.insight.g.a.a();     // Catch: Throwable -> L44
        if (r6 == false) goto L28;
        r11.a(new com.apm.insight.i.b(r4));     // Catch: Throwable -> L44
    L28:
        if (r5 == false) goto L30;
        r11.b(new com.apm.insight.g.d(r4));     // Catch: Throwable -> L44
    L30:
        b = true;     // Catch: Throwable -> L44
        goto L31
    L15:
        if (a(r3) == false) goto L17;
    L20:
        Log.e("apminsight", "Inner npth checked.");     // Catch: Throwable -> L44
        monitor-exit(o.class);
        return;
    L17:
        if (b(r3) == true) goto L20;
        if (q() == false) goto L23;
    L43:
        throw new IllegalArgumentException("context or Application must be not null.");     // Catch: Throwable -> L44
    L44:
        th = move-exception;
        throw th;
    }

    public static synchronized void a(@NonNull Context r9, boolean r10, boolean r11, boolean r12, boolean r13, long r14) {
        monitor-enter(o.class);
    L27:
        th = move-exception;
        throw th;
    L5:
        if (com.apm.insight.i.h() == null) goto L9;
        Application r1 = com.apm.insight.i.h();     // Catch: Throwable -> L27
    L20:
        a(r1, r9, r10, r11, r12, r13, r14);     // Catch: Throwable -> L27
        monitor-exit(o.class);
        return;
    L9:
        if ((r9 instanceof Application) == false) goto L31;
        r1 = (Application) r9;     // Catch: Throwable -> L27
        if (r1.getBaseContext() != null) goto L20;
        throw new IllegalArgumentException("The Application passed in when init has not been attached, please pass a attachBaseContext as param and call Npth.setApplication(Application) before init.");     // Catch: Throwable -> L27
    L31:
        r1 = (Application) r9.getApplicationContext();     // Catch: Throwable -> L25
        if (r1 == null) goto L24;
        if (r1.getBaseContext() == null) goto L20;
        r9 = r1.getBaseContext();     // Catch: Throwable -> L27
        goto L20
    L24:
        throw new IllegalArgumentException("Can not get the Application instance since a baseContext was passed in when init, please call Npth.setApplication(Application) before init.");     // Catch: Throwable -> L27
    L26:
        throw new IllegalArgumentException("Can not get the Application instance since a baseContext was passed in when init, please call Npth.setApplication(Application) before init.");     // Catch: Throwable -> L27
    }

    public static void a(ICrashCallback r1, CrashType r2) {
        a().a(r1, r2);
    }

    public static void a(IOOMCallback r1) {
        a().a(r1);
    }

    public static void a(IOOMCallback r0, CrashType r1) {
        a().b(r0);
    }

    public static void a(@NonNull com.apm.insight.e r1) {
        com.apm.insight.i.i().setEncryptImpl(r1);
    }

    public static void a(com.apm.insight.k.h r0) {
        com.apm.insight.k.e.a(r0);
    }

    public static void a(j r0) {
        k.a(r0);
    }

    public static void a(String r1) {
        if (TextUtils.isEmpty(r1) == true) goto L6;
        com.apm.insight.d.a.a(r1);
        return;
    }

    public static void a(String r1, com.apm.insight.a.b r2, com.apm.insight.a.c r3) {
        if (TextUtils.isEmpty(r1) == false) goto L5;
        return;
    L5:
        if (new File(r1).exists() == false) goto L9;
        com.apm.insight.a.a.a().a(r1, r2, r3);
        return;
    }

    public static void a(final String r2, final com.apm.insight.f r3) {
        p.b().a(new AnonymousClass1(r2, r3));
    }

    public static void a(String r1, @Nullable Map<? extends String, ? extends String> r2, @Nullable Map<String, String> r3, @Nullable com.apm.insight.g r4) {
        if (TextUtils.isEmpty(r1) == true) goto L6;
        com.apm.insight.d.a.a(r1, r2, r3, r4);
        return;
    }

    public static void a(String r1, @Nullable Map<? extends String, ? extends String> r2, @Nullable Map<String, String> r3, @Nullable Map<String, String> r4, @Nullable com.apm.insight.g r5) {
        if (TextUtils.isEmpty(r1) == true) goto L6;
        com.apm.insight.d.a.a(r1, r2, r3, r4, r5);
        return;
    }

    @Deprecated
    public static void a(@NonNull Throwable r1) {
        if (com.apm.insight.i.i().isReportErrorEnable() == true) goto L5;
        return;
    L5:
        com.apm.insight.g.a.a(r1);
    }

    public static void a(boolean r0) {
        com.apm.insight.i.b(r0);
    }

    private static boolean a(Context r2) {
        return new File(com.apm.insight.l.o.j(r2), "npth").exists();
    L4:
        return false;
    }

    public static void b(long r0) {
        NativeImpl.b(r0);
    }

    public static void b(ICrashCallback r1, CrashType r2) {
        a().b(r1, r2);
    }

    @Deprecated
    public static void b(String r1) {
        if (com.apm.insight.i.i().isReportErrorEnable() == true) goto L5;
        return;
    L5:
        com.apm.insight.g.a.c(r1);
    }

    public static void b(boolean r0) {
        com.apm.insight.i.c(r0);
    }

    public static boolean b() {
        return b;
    }

    private static boolean b(Context r2) {
        return new File(r2.getApplicationInfo().nativeLibraryDir, "libnpth.so").exists();
    L4:
        return false;
    }

    public static void c(long r0) {
        NativeImpl.c(r0);
    }

    public static void c(String r0) {
        NativeImpl.b(r0);
    }

    public static void c(boolean r0) {
        com.apm.insight.i.d(r0);
    }

    public static boolean c() {
        return c;
    }

    public static void d(boolean r0) {
        com.apm.insight.i.e(r0);
    }

    public static boolean d() {
        return d;
    }

    public static boolean e() {
        return a;
    }

    static /* synthetic */ boolean e(boolean r0) {
        g = r0;
        return r0;
    }

    public static void f() {
        if (a == true) goto L5;
        return;
    L5:
        if (b == true) goto L9;
        Context r0 = com.apm.insight.i.g();
        com.apm.insight.g.a r1 = com.apm.insight.g.a.a();
        r1.a(new com.apm.insight.i.b(r0));
        r1.b(new com.apm.insight.g.d(r0));
        return;
    }

    static /* synthetic */ void f(boolean r0) {
        h(r0);
    }

    public static void g() {
        if (a == false) goto L6;
        com.apm.insight.b.g.a(com.apm.insight.i.g()).c();
        c = true;
        return;
    }

    private static void g(final boolean r4) {
        p.b().a(new AnonymousClass2(r4), 0);
    }

    private static void h(boolean r3) {
        Context r0 = com.apm.insight.i.g();
        com.apm.insight.runtime.a.f.a();
        m.a();
        com.apm.insight.k.a("Npth.initAsync-createCallbackThread");
        int r1 = NativeImpl.b();
        com.apm.insight.k.a();
        NativeImpl.c();
        if (e == false) goto L6;
        com.apm.insight.d r2 = com.apm.insight.c.a();
        String r4 = "NativeLibraryLoad faild";
    L5:
        r2.a(r4);
    L8:
        com.apm.insight.k.a("Npth.initAsync-NpthDataManager");
        com.apm.insight.e.a.a().a(r0);
        com.apm.insight.k.a();
        com.apm.insight.c.a();
        com.apm.insight.k.a("Npth.initAsync-LaunchScanner");
        com.apm.insight.k.i.a(r0);
        com.apm.insight.k.a();
        if (r3 == false) goto L11;
        com.apm.insight.k.a("Npth.initAsync-CrashANRHandler");
        com.apm.insight.b.g.a(r0).c();
        com.apm.insight.k.a();
        c = r3;
    L11:
        com.apm.insight.k.a("Npth.initAsync-EventUploadQueue");
        com.apm.insight.k.g.a().b();
        com.apm.insight.k.a();
        com.apm.insight.k.a("Npth.initAsync-BlockMonitor");
        com.apm.insight.k.a();
        com.apm.insight.k.a("Npth.initAsync-OriginExceptionMonitor");
        com.apm.insight.k.a();
        NativeImpl.f();
        com.apm.insight.j.a();
        com.apm.insight.k.k.d();
        NativeImpl.j();
        r.a("afterNpthInitAsync", "noValue");
        return;
    L6:
        if (r1 >= 0) goto L8;
        r2 = com.apm.insight.c.a();
        r4 = "createCallbackThread faild";
        goto L5
    }

    public static boolean h() {
        if (a == false) goto L10;
        if (d == true) goto L10;
        boolean r0 = NativeImpl.a(com.apm.insight.i.g());
        d = r0;
        if (r0 == true) goto L10;
        e = true;
    L10:
        return d;
    }

    public static boolean i() {
        return com.apm.insight.b.c.c();
    }

    public static void j() {
        if (a == false) goto L6;
        com.apm.insight.b.g.a(com.apm.insight.i.g()).d();
        c = false;
        return;
    }

    public static boolean k() {
        if (com.apm.insight.g.a.b() == false) goto L5;
    L8:
        return true;
    L5:
        if (NativeImpl.d() == true) goto L8;
        return false;
    }

    public static boolean l() {
        if (com.apm.insight.g.a.c() == false) goto L5;
    L8:
        return true;
    L5:
        if (NativeImpl.d() == true) goto L8;
        return false;
    }

    public static boolean m() {
        return com.apm.insight.g.a.b();
    }

    public static boolean n() {
        return h;
    }

    public static void o() {
        h = true;
    }

    static /* synthetic */ boolean p() {
        return g;
    }

    private static boolean q() {
        return false;
    }
}
