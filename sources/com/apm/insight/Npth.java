package com.apm.insight;

import android.app.Application;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.apm.insight.l.r;
import com.apm.insight.runtime.ConfigManager;
import com.apm.insight.runtime.o;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class Npth {
    private static boolean sInit;

    public Npth() {
    }

    public static void addAttachLongUserData(AttachUserData r1, CrashType r2) {
        if (r1 == null) goto L5;
        i.b().b(r1, r2);
        return;
    }

    public static void addAttachUserData(AttachUserData r1, CrashType r2) {
        if (r1 == null) goto L5;
        i.b().a(r1, r2);
        return;
    }

    public static void addTags(Map<? extends String, ? extends String> r1) {
        if (r1 != null) goto L4;
        return;
    L4:
        if (r1.isEmpty() == true) goto L8;
        i.b().a(r1);
        return;
    }

    public static void checkInnerNpth(boolean r0) {
        o.c(r0);
    }

    public static void dumpHprof(String r0) {
        o.c(r0);
    }

    public static void enableALogCollector(String r0, com.apm.insight.a.b r1, com.apm.insight.a.c r2) {
        o.a(r0, r1, r2);
    }

    public static void enableAnrInfo(boolean r0) {
        o.b(r0);
    }

    public static void enableLoopMonitor(boolean r0) {
        o.a(r0);
    }

    public static void enableNativeDump(boolean r0) {
        o.d(r0);
    }

    public static void enableThreadsBoost() {
        i.a(1);
    }

    public static ConfigManager getConfigManager() {
        return i.i();
    }

    public static boolean hasCrash() {
        return o.k();
    }

    public static boolean hasCrashWhenJavaCrash() {
        return o.l();
    }

    public static boolean hasCrashWhenNativeCrash() {
        return o.m();
    }

    public static synchronized void init(@NonNull Application r10, @NonNull Context r11, @NonNull ICommonParams r12, boolean r13, boolean r14, boolean r15, boolean r16, long r17) {
        monitor-enter(Npth.class);
    L14:
        th = move-exception;
        throw th;
    L5:
        if (sInit == false) goto L9;
        monitor-exit(Npth.class);
        return;
    L9:
        sInit = true;     // Catch: Throwable -> L14
        o.a(r10, r11, true, true, true, true, r17);     // Catch: Throwable -> L14
        i.a(r10, r11, r12);     // Catch: Throwable -> L14
        Map<String, Object> r0 = i.a().a();     // Catch: Throwable -> L14
        int r2 = r.a(r0.get("update_version_code"), 0);     // Catch: Throwable -> L14
        int r3 = r.a(r0.get("aid"), 4444);     // Catch: Throwable -> L14
        MonitorCrash r4 = MonitorCrash.init(r11, String.valueOf(r3), r2, String.valueOf(r0.get("app_version")));     // Catch: Throwable -> L14
        if (r4 == null) goto L12;
        r4.config().setDeviceId(i.a().d()).setChannel(String.valueOf(r0.get("channel")));     // Catch: Throwable -> L14
    L12:
        monitor-exit(Npth.class);
    }

    public static synchronized void init(@NonNull Context r3, @NonNull ICommonParams r4) {
        monitor-enter(Npth.class);
        init(r3, r4, true, false, false);     // Catch: Throwable -> L8
        monitor-exit(Npth.class);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public static synchronized void init(@NonNull Context r7, @NonNull ICommonParams r8, boolean r9, boolean r10, boolean r11) {
        monitor-enter(Npth.class);
        init(r7, r8, r9, r9, r10, r11);     // Catch: Throwable -> L8
        monitor-exit(Npth.class);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public static synchronized void init(@NonNull Context r9, @NonNull ICommonParams r10, boolean r11, boolean r12, boolean r13, boolean r14) {
        monitor-enter(Npth.class);
        init(r9, r10, r11, r12, r13, r14, 0);     // Catch: Throwable -> L8
        monitor-exit(Npth.class);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public static synchronized void init(@NonNull Context r12, @NonNull ICommonParams r13, boolean r14, boolean r15, boolean r16, boolean r17, long r18) {
        Context r0 = r12;
        monitor-enter(Npth.class);
    L27:
        th = move-exception;
        throw th;
    L5:
        if (i.h() == null) goto L9;
        Application r2 = i.h();     // Catch: Throwable -> L27
    L20:
        init(r2, r0, r13, r14, r15, r16, r17, r18);     // Catch: Throwable -> L27
        monitor-exit(Npth.class);
        return;
    L9:
        if ((r0 instanceof Application) == false) goto L30;
        r2 = (Application) r0;     // Catch: Throwable -> L27
        if (r2.getBaseContext() != null) goto L20;
        throw new IllegalArgumentException("The Application passed in when init has not been attached, please pass a attachBaseContext as param and call Npth.setApplication(Application) before init.");     // Catch: Throwable -> L27
    L30:
        r2 = (Application) r12.getApplicationContext();     // Catch: Throwable -> L25
        if (r2 == null) goto L24;
        if (r2.getBaseContext() == null) goto L20;
        r0 = r2.getBaseContext();     // Catch: Throwable -> L27
        goto L20
    L24:
        throw new IllegalArgumentException("Can not get the Application instance since a baseContext was passed in when init, please call Npth.setApplication(Application) before init.");     // Catch: Throwable -> L27
    L26:
        throw new IllegalArgumentException("Can not get the Application instance since a baseContext was passed in when init, please call Npth.setApplication(Application) before init.");     // Catch: Throwable -> L27
    }

    public static synchronized void initMiniApp(@NonNull Context r8, @NonNull ICommonParams r9) {
        monitor-enter(Npth.class);
        i.a(true);     // Catch: Throwable -> L8
        init(r8, r9, true, false, true, true);     // Catch: Throwable -> L8
        monitor-exit(Npth.class);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public static synchronized void initMiniApp(@NonNull Context r8, @NonNull ICommonParams r9, int r10, String r11) {
        monitor-enter(Npth.class);
        i.a(true);     // Catch: Throwable -> L8
        i.b(r10, r11);     // Catch: Throwable -> L8
        init(r8, r9, true, true, true, true);     // Catch: Throwable -> L8
        monitor-exit(Npth.class);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public static boolean isANREnable() {
        return o.c();
    }

    public static boolean isInit() {
        return sInit;
    }

    public static boolean isJavaCrashEnable() {
        return o.b();
    }

    public static boolean isNativeCrashEnable() {
        return o.d();
    }

    public static boolean isRunning() {
        return o.i();
    }

    public static boolean isStopUpload() {
        return o.n();
    }

    public static void openANRMonitor() {
        o.g();
    }

    public static void openJavaCrashMonitor() {
        o.f();
    }

    public static boolean openNativeCrashMonitor() {
        return o.h();
    }

    public static void registerCrashCallback(ICrashCallback r0, CrashType r1) {
        o.a(r0, r1);
    }

    public static void registerOOMCallback(IOOMCallback r0) {
        o.a(r0);
    }

    public static void registerSdk(int r0, String r1) {
        i.a(r0, r1);
    }

    public static void removeAttachLongUserData(AttachUserData r1, CrashType r2) {
        if (r1 == null) goto L5;
        i.b().b(r2, r1);
        return;
    }

    public static void removeAttachUserData(AttachUserData r1, CrashType r2) {
        if (r1 == null) goto L5;
        i.b().a(r2, r1);
        return;
    }

    public static void reportDartError(String r0) {
        o.a(r0);
    }

    public static void reportDartError(String r0, @Nullable Map<? extends String, ? extends String> r1, @Nullable Map<String, String> r2, @Nullable g r3) {
        o.a(r0, r1, r2, r3);
    }

    public static void reportDartError(String r0, @Nullable Map<? extends String, ? extends String> r1, @Nullable Map<String, String> r2, @Nullable Map<String, String> r3, @Nullable g r4) {
        o.a(r0, r1, r2, r3, r4);
    }

    @Deprecated
    public static void reportError(String r0) {
        o.b(r0);
    }

    @Deprecated
    public static void reportError(@NonNull Throwable r0) {
        o.a(r0);
    }

    public static void setAlogFlushAddr(long r0) {
        o.a(r0);
    }

    public static void setAlogFlushV2Addr(long r0) {
        o.b(r0);
    }

    public static void setAlogLogDirAddr(long r0) {
        o.c(r0);
    }

    public static void setAlogWriteAddr(long r0) {
    }

    public static void setAnrInfoFileObserver(String r0, f r1) {
        o.a(r0, r1);
    }

    public static void setApplication(Application r0) {
        i.a(r0);
    }

    @Deprecated
    public static void setAttachUserData(AttachUserData r1, CrashType r2) {
        if (r1 == null) goto L5;
        i.b().a(r1, r2);
        return;
    }

    public static void setBusiness(String r0) {
        if (r0 == null) goto L5;
        i.a(r0);
        return;
    }

    public static void setCrashFilter(ICrashFilter r1) {
        i.b().a(r1);
    }

    public static void setCurProcessName(String r0) {
        com.apm.insight.l.a.a(r0);
    }

    public static void setEncryptImpl(@NonNull e r0) {
        o.a(r0);
    }

    public static void setLogcatImpl(com.apm.insight.runtime.j r0) {
        o.a(r0);
    }

    public static void setRequestIntercept(com.apm.insight.k.h r0) {
        o.a(r0);
    }

    public static void stopAnr() {
        o.j();
    }

    public static void stopUpload() {
        o.o();
    }

    public static void unregisterCrashCallback(ICrashCallback r0, CrashType r1) {
        o.b(r0, r1);
    }

    public static void unregisterOOMCallback(IOOMCallback r0, CrashType r1) {
        o.a(r0, r1);
    }
}
