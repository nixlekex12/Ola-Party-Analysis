package com.google.android.gms.common.api.internal;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.errorprone.annotations.concurrent.GuardedBy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public final class BackgroundDetector implements Application.ActivityLifecycleCallbacks, ComponentCallbacks2 {
    private static final BackgroundDetector zza = null;
    private final AtomicBoolean zzb;
    private final AtomicBoolean zzc;

    @GuardedBy
    private final ArrayList zzd;

    @GuardedBy
    private boolean zze;

    @KeepForSdk
    public interface BackgroundStateChangeListener {
        @KeepForSdk
        void onBackgroundStateChanged(boolean r1);
    }

    static {
        zza = new BackgroundDetector();
    }

    @KeepForSdk
    private BackgroundDetector() {
        this.zzb = new AtomicBoolean();
        this.zzc = new AtomicBoolean();
        this.zzd = new ArrayList();
        this.zze = false;
    }

    @NonNull
    @KeepForSdk
    public static BackgroundDetector getInstance() {
        return zza;
    }

    @KeepForSdk
    public static void initialize(@NonNull Application r2) {
        BackgroundDetector r0 = zza;
        monitor-enter(r0);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (r0.zze == true) goto L7;
        r2.registerActivityLifecycleCallbacks(r0);     // Catch: Throwable -> L9
        r2.registerComponentCallbacks(r0);     // Catch: Throwable -> L9
        r0.zze = true;     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
    }

    private final void zza(boolean r4) {
        BackgroundDetector r0 = zza;
        monitor-enter(r0);
        Iterator r1 = this.zzd.iterator();     // Catch: Throwable -> L10
    L6:
        if (r1.hasNext() == false) goto L8;
        ((BackgroundStateChangeListener) r1.next()).onBackgroundStateChanged(r4);     // Catch: Throwable -> L10
        goto L6
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @KeepForSdk
    public void addListener(@NonNull BackgroundStateChangeListener r3) {
        BackgroundDetector r0 = zza;
        monitor-enter(r0);
        this.zzd.add(r3);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @KeepForSdk
    public boolean isInBackground() {
        return this.zzb.get();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(@NonNull Activity r3, @Nullable Bundle r4) {
        AtomicBoolean r5 = this.zzc;
        boolean r6 = this.zzb.compareAndSet(true, false);
        r5.set(true);
        if (r6 == false) goto L6;
        zza(false);
        return;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(@NonNull Activity r1) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(@NonNull Activity r1) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(@NonNull Activity r4) {
        AtomicBoolean r5 = this.zzc;
        boolean r0 = this.zzb.compareAndSet(true, false);
        r5.set(true);
        if (r0 == false) goto L6;
        zza(false);
        return;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(@NonNull Activity r1, @NonNull Bundle r2) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(@NonNull Activity r1) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(@NonNull Activity r1) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(@NonNull Configuration r1) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int r3) {
        if (r3 == 20) goto L5;
        return;
    L5:
        if (this.zzb.compareAndSet(false, true) == false) goto L9;
        this.zzc.set(true);
        zza(true);
        return;
    }

    @KeepForSdk
    @TargetApi(16)
    public boolean readCurrentStateIfPossible(boolean r3) {
        if (this.zzc.get() == true) goto L13;
        if (PlatformVersion.isAtLeastJellyBean() == false) goto L11;
        ActivityManager.RunningAppProcessInfo r4 = new ActivityManager.RunningAppProcessInfo();
        ActivityManager.getMyMemoryState(r4);
        if (this.zzc.getAndSet(true) == true) goto L13;
        if (r4.importance <= 100) goto L13;
        this.zzb.set(true);
        goto L13
    L11:
        return r3;
    L13:
        return isInBackground();
    }
}
