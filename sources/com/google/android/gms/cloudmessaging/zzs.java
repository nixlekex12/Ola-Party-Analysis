package com.google.android.gms.cloudmessaging;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.util.concurrent.NamedThreadFactory;
import com.google.android.gms.tasks.Task;
import com.yy.base.taskexecutor.hook.a;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes2.dex */
public final class zzs {

    @Nullable
    @GuardedBy
    private static zzs zza;
    private final Context zzb;
    private final ScheduledExecutorService zzc;

    @GuardedBy
    private zzm zzd;

    @GuardedBy
    private int zze;

    @VisibleForTesting
    zzs(Context r3, ScheduledExecutorService r4) {
        this.zzd = new zzm(this, null);
        this.zze = 1;
        this.zzc = r4;
        this.zzb = r3.getApplicationContext();
    }

    static /* bridge */ /* synthetic */ Context zza(zzs r0) {
        return r0.zzb;
    }

    public static synchronized zzs zzb(Context r6) {
        monitor-enter(zzs.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (zza != null) goto L7;
        com.google.android.gms.internal.cloudmessaging.zze.zza();     // Catch: Throwable -> L10
        zza = new zzs(r6, Executors.unconfigurableScheduledExecutorService(a.g(1, new NamedThreadFactory("MessengerIpcClient"), "\u200bcom.google.android.gms.cloudmessaging.zzs", "com.google.android.gms.cloudmessaging.zzs#zzb")));     // Catch: Throwable -> L10
    L7:
        zzs r7 = zza;     // Catch: Throwable -> L10
        monitor-exit(zzs.class);
        return r7;
    }

    static /* bridge */ /* synthetic */ ScheduledExecutorService zze(zzs r0) {
        return r0.zzc;
    }

    private final synchronized int zzf() {
        monitor-enter(this);
        int r0 = this.zze;     // Catch: Throwable -> L6
        this.zze = r0 + 1;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    private final synchronized <T> Task<T> zzg(zzp<T> r3) {
        monitor-enter(this);
    L12:
        th = move-exception;
        throw th;
    L4:
        if (Log.isLoggable("MessengerIpcClient", 3) == false) goto L7;
        new StringBuilder(String.valueOf(r3).length() + 9);     // Catch: Throwable -> L12
    L7:
        if (this.zzd.zzg(r3) == true) goto L9;
        zzm r0 = new zzm(this, null);     // Catch: Throwable -> L12
        this.zzd = r0;     // Catch: Throwable -> L12
        r0.zzg(r3);     // Catch: Throwable -> L12
    L9:
        Task<T> r4 = r3.zzb.getTask();     // Catch: Throwable -> L12
        monitor-exit(this);
        return r4;
    }

    public final Task<Void> zzc(int r3, Bundle r4) {
        return zzg(new zzo(zzf(), 2, r4));
    }

    public final Task<Bundle> zzd(int r3, Bundle r4) {
        return zzg(new zzr(zzf(), 1, r4));
    }
}
