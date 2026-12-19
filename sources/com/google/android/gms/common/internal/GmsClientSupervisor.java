package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.HandlerThread;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import com.yy.base.taskexecutor.hook.b;
import com.yy.base.taskexecutor.hook.f;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public abstract class GmsClientSupervisor {

    @Nullable
    @VisibleForTesting
    static HandlerThread zza;
    private static final Object zzb = null;

    @Nullable
    private static zzs zzc;

    @Nullable
    private static Executor zzd;
    private static boolean zze;

    static {
        zzb = new Object();
    }

    public GmsClientSupervisor() {
    }

    @KeepForSdk
    public static int getDefaultBindFlags() {
        return 4225;
    }

    @NonNull
    @KeepForSdk
    public static GmsClientSupervisor getInstance(@NonNull Context r4) {
        Object r0 = zzb;
        monitor-enter(r0);
    L14:
        th = move-exception;
        throw th;
    L5:
        if (zzc != null) goto L11;
        Context r2 = r4.getApplicationContext();     // Catch: Throwable -> L14
        if (zze == false) goto L9;
        Looper r5 = getOrStartHandlerThread().getLooper();     // Catch: Throwable -> L14
    L10:
        zzc = new zzs(r2, r5, zzd);     // Catch: Throwable -> L14
        goto L11
    L9:
        r5 = r4.getMainLooper();     // Catch: Throwable -> L14
    L11:
        monitor-exit(r0);     // Catch: Throwable -> L14
        return zzc;
    }

    @NonNull
    @KeepForSdk
    public static HandlerThread getOrStartHandlerThread() {
        Object r0 = zzb;
        monitor-enter(r0);
        HandlerThread r1 = zza;     // Catch: Throwable -> L11
        if (r1 == null) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L11
        return r1;
    L8:
        b r2 = new b("GoogleApiHandler", 9, "\u200bcom.google.android.gms.common.internal.GmsClientSupervisor", "com.google.android.gms.common.internal.GmsClientSupervisor#getOrStartHandlerThread");     // Catch: Throwable -> L11
        zza = r2;     // Catch: Throwable -> L11
        f.h(r2, "\u200bcom.google.android.gms.common.internal.GmsClientSupervisor").start();     // Catch: Throwable -> L11
        HandlerThread r3 = zza;     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
        return r3;
    L11:
        th = move-exception;
        throw th;
    }

    @NonNull
    @KeepForSdk
    public static HandlerThread getOrStartHandlerThread(int r5) {
        Object r0 = zzb;
        monitor-enter(r0);
        HandlerThread r1 = zza;     // Catch: Throwable -> L11
        if (r1 == null) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L11
        return r1;
    L8:
        b r2 = new b("GoogleApiHandler", r5, "\u200bcom.google.android.gms.common.internal.GmsClientSupervisor", "com.google.android.gms.common.internal.GmsClientSupervisor#getOrStartHandlerThread");     // Catch: Throwable -> L11
        zza = r2;     // Catch: Throwable -> L11
        f.h(r2, "\u200bcom.google.android.gms.common.internal.GmsClientSupervisor").start();     // Catch: Throwable -> L11
        HandlerThread r6 = zza;     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
        return r6;
    L11:
        th = move-exception;
        throw th;
    }

    @KeepForSdk
    public static void setDefaultBindExecutor(@Nullable Executor r2) {
        Object r0 = zzb;
        monitor-enter(r0);
        zzs r1 = zzc;     // Catch: Throwable -> L10
        if (r1 == null) goto L7;
        r1.zzi(r2);     // Catch: Throwable -> L10
    L7:
        zzd = r2;     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @KeepForSdk
    public static void setUseHandlerThreadForCallbacks() {
        Object r0 = zzb;
        monitor-enter(r0);
        zzs r1 = zzc;     // Catch: Throwable -> L12
        if (r1 != null) goto L7;
    L9:
        zze = true;     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L12
        return;
    L7:
        if (zze == true) goto L9;
        r1.zzj(getOrStartHandlerThread().getLooper());     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        throw th;
    }

    @KeepForSdk
    public boolean bindService(@NonNull ComponentName r3, @NonNull ServiceConnection r4, @NonNull String r5) {
        return zzc(new zzo(r3, 4225), r4, r5, null);
    }

    @KeepForSdk
    public boolean bindService(@NonNull ComponentName r3, @NonNull ServiceConnection r4, @NonNull String r5, @Nullable Executor r6) {
        return zzc(new zzo(r3, 4225), r4, r5, r6);
    }

    @ResultIgnorabilityUnspecified
    @KeepForSdk
    public boolean bindService(@NonNull String r4, @NonNull ServiceConnection r5, @NonNull String r6) {
        return zzc(new zzo(r4, 4225, false), r5, r6, null);
    }

    @KeepForSdk
    public void unbindService(@NonNull ComponentName r3, @NonNull ServiceConnection r4, @NonNull String r5) {
        zza(new zzo(r3, 4225), r4, r5);
    }

    @KeepForSdk
    public void unbindService(@NonNull String r4, @NonNull ServiceConnection r5, @NonNull String r6) {
        zza(new zzo(r4, 4225, false), r5, r6);
    }

    protected abstract void zza(zzo r1, ServiceConnection r2, String r3);

    public final void zzb(@NonNull String r2, @NonNull String r3, int r4, @NonNull ServiceConnection r5, @NonNull String r6, boolean r7) {
        zza(new zzo(r2, r3, 4225, r7), r5, r6);
    }

    protected abstract boolean zzc(zzo r1, ServiceConnection r2, String r3, @Nullable Executor r4);
}
