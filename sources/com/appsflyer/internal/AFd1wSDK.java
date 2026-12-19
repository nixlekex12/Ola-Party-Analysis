package com.appsflyer.internal;

import android.net.TrafficStats;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public abstract class AFd1wSDK<Result> implements Comparable<AFd1wSDK<?>>, Callable<AFc1bSDK> {
    private static final AtomicInteger afInfoLog = null;
    public volatile int AFInAppEventParameterName;

    @NonNull
    public final Set<AFd1tSDK> AFInAppEventType;

    @Nullable
    public AFc1bSDK AFKeystoreWrapper;

    @Nullable
    private Throwable AFLogger;
    private final int afDebugLog;
    private long afErrorLog;
    private final String afRDLog;
    private boolean getLevel;

    @NonNull
    public final AFd1tSDK valueOf;

    @NonNull
    public final Set<AFd1tSDK> values;

    static {
        afInfoLog = new AtomicInteger();
    }

    public AFd1wSDK(@NonNull AFd1tSDK r4, @NonNull AFd1tSDK[] r5, @Nullable String r6) {
        HashSet r0 = new HashSet();
        this.AFInAppEventType = r0;
        this.values = new HashSet();
        int r1 = afInfoLog.incrementAndGet();
        this.afDebugLog = r1;
        this.getLevel = false;
        this.AFInAppEventParameterName = 0;
        this.valueOf = r4;
        Collections.addAll(r0, r5);
        if (r6 == null) goto L6;
        this.afRDLog = r6;
        return;
    L6:
        this.afRDLog = String.valueOf(r1);
    }

    @WorkerThread
    protected abstract boolean AFInAppEventParameterName();

    protected abstract long AFInAppEventType();

    @WorkerThread
    protected void AFInAppEventType(Throwable r1) {
    }

    @WorkerThread
    protected void AFKeystoreWrapper() {
    }

    @Nullable
    public final Throwable AFLogger() {
        return this.AFLogger;
    }

    public final AFc1bSDK afInfoLog() throws Exception {
        TrafficStats.setThreadStatsTag("AppsFlyer".hashCode());
        this.AFKeystoreWrapper = null;
        this.AFLogger = null;
        long r0 = System.currentTimeMillis();
        this.AFInAppEventParameterName++;
        AFc1bSDK r2 = valueOf();     // Catch: Throwable -> L6
        this.AFKeystoreWrapper = r2;     // Catch: Throwable -> L6
        this.afErrorLog = System.currentTimeMillis() - r0;
        AFKeystoreWrapper();
        return r2;
    L6:
        th = move-exception;
        this.AFLogger = th;     // Catch: Throwable -> L9
        this.AFKeystoreWrapper = AFc1bSDK.values;     // Catch: Throwable -> L9
        AFInAppEventType(th);     // Catch: Throwable -> L9
        throw th;     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        this.afErrorLog = System.currentTimeMillis() - r0;
        AFKeystoreWrapper();
        throw th;
    }

    protected final boolean afRDLog() {
        return this.getLevel;
    }

    @Override // java.util.concurrent.Callable
    public /* synthetic */ AFc1bSDK call() throws Exception {
        return afInfoLog();
    }

    @Override // java.lang.Comparable
    public /* synthetic */ int compareTo(AFd1wSDK<?> r1) {
        return values(r1);
    }

    public final boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if (r4 != null) goto L8;
    L15:
        return false;
    L8:
        if (getClass() != r4.getClass()) goto L15;
        AFd1wSDK r5 = (AFd1wSDK) r4;
        if (this.valueOf == r5.valueOf) goto L14;
        return false;
    L14:
        return this.afRDLog.equals(r5.afRDLog);
    }

    public final int hashCode() {
        return (this.valueOf.hashCode() * 31) + this.afRDLog.hashCode();
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder();
        r0.append(this.valueOf);
        r0.append("-");
        r0.append(this.afRDLog);
        String r1 = r0.toString();
        if (String.valueOf(this.afDebugLog).equals(this.afRDLog) == true) goto L6;
        StringBuilder r2 = new StringBuilder();
        r2.append(r1);
        r2.append("-");
        r2.append(this.afDebugLog);
        return r2.toString();
    L6:
        return r1;
    }

    @NonNull
    @WorkerThread
    protected abstract AFc1bSDK valueOf() throws Exception;

    public final int values(AFd1wSDK<?> r3) {
        int r0 = this.valueOf.onAppOpenAttributionNative - r3.valueOf.onAppOpenAttributionNative;
        if (r0 == 0) goto L5;
        return r0;
    L5:
        if (this.afRDLog.equals(r3.afRDLog) == false) goto L9;
        return 0;
    L9:
        return this.afDebugLog - r3.afDebugLog;
    }

    @CallSuper
    @WorkerThread
    public void values() {
        this.getLevel = true;
    }
}
