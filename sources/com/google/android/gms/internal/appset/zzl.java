package com.google.android.gms.internal.appset;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.appset.AppSetIdClient;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.DefaultClock;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.yy.base.taskexecutor.hook.a;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class zzl implements AppSetIdClient {

    @Nullable
    @GuardedBy
    private static AppSetIdClient zza;
    private final Context zzb;
    private boolean zzc;
    private final ScheduledExecutorService zzd;
    private final ExecutorService zze;

    static {
    }

    zzl(Context r10) {
        ScheduledExecutorService r2 = a.j("\u200bcom.google.android.gms.internal.appset.zzl", "com.google.android.gms.internal.appset.zzl#<init>");
        this.zzd = r2;
        this.zze = a.h("\u200bcom.google.android.gms.internal.appset.zzl", "com.google.android.gms.internal.appset.zzl#<init>");
        this.zzb = r10;
        if (this.zzc == true) goto L6;
        r2.scheduleAtFixedRate(new zzj(this, null), 0, 86400, TimeUnit.SECONDS);
        this.zzc = true;
        return;
    }

    static /* bridge */ /* synthetic */ Context zzb(zzl r0) {
        return r0.zzb;
    }

    @NonNull
    static synchronized AppSetIdClient zzc(@NonNull Context r2) {
        monitor-enter(zzl.class);
        Preconditions.checkNotNull(r2, "Context must not be null");     // Catch: Throwable -> L10
        if (zza != null) goto L7;
        zza = new zzl(r2.getApplicationContext());     // Catch: Throwable -> L10
    L7:
        AppSetIdClient r3 = zza;     // Catch: Throwable -> L10
        monitor-exit(zzl.class);
        return r3;
    L10:
        th = move-exception;
        throw th;
    }

    @VisibleForTesting
    protected static final void zze(Context r4) {
        if (zzf(r4).edit().remove("app_set_id").commit() == true) goto L10;
        String r0 = String.valueOf(r4.getPackageName());
        if (r0.length() == 0) goto L7;
        String r1 = "Failed to clear app set ID generated for App ".concat(r0);
    L8:
        Log.e("AppSet", r1);
        goto L10
    L7:
        r1 = new String("Failed to clear app set ID generated for App ");
    L10:
        if (zzf(r4).edit().remove("app_set_id_last_used_time").commit() == true) goto L17;
        String r5 = String.valueOf(r4.getPackageName());
        if (r5.length() == 0) goto L14;
        String r6 = "Failed to clear app set ID last used time for App ".concat(r5);
    L15:
        Log.e("AppSet", r6);
        return;
    L14:
        r6 = new String("Failed to clear app set ID last used time for App ");
        goto L15
    }

    private static final SharedPreferences zzf(Context r2) {
        return r2.getSharedPreferences("app_set_id_storage", 0);
    }

    private static final void zzg(Context r4) throws zzk {
        SharedPreferences r0 = zzf(r4);
        long r1 = DefaultClock.getInstance().currentTimeMillis();
        if (r0.edit().putLong("app_set_id_last_used_time", r1).commit() == true) goto L10;
        String r5 = String.valueOf(r4.getPackageName());
        if (r5.length() == 0) goto L7;
        String r6 = "Failed to store app set ID last used time for App ".concat(r5);
    L8:
        Log.e("AppSet", r6);
        throw new zzk("Failed to store the app set ID last used time.");
    L7:
        r6 = new String("Failed to store app set ID last used time for App ");
        goto L8
    }

    @Override // com.google.android.gms.appset.AppSetIdClient
    public final Task<AppSetIdInfo> getAppSetIdInfo() {
        final TaskCompletionSource r0 = new TaskCompletionSource();
        this.zze.execute(new zzh(this, r0));
        return r0.getTask();
    }

    @VisibleForTesting
    protected final long zza() {
        long r0 = zzf(this.zzb).getLong("app_set_id_last_used_time", -1);
        if (r0 != (-1)) goto L5;
        return -1;
    L5:
        return r0 + 33696000000L;
    }

    final /* synthetic */ void zzd(TaskCompletionSource r8) {
        String r0 = zzf(this.zzb).getString("app_set_id", null);
        long r2 = zza();
        if (r0 != null) goto L5;
    L12:
        r0 = UUID.randomUUID().toString();
        Context r3 = this.zzb;     // Catch: zzk -> L32
        if (zzf(r3).edit().putString("app_set_id", r0).commit() == true) goto L22;
        String r1 = String.valueOf(r3.getPackageName());     // Catch: zzk -> L32
        if (r1.length() == 0) goto L19;
        String r4 = "Failed to store app set ID generated for App ".concat(r1);     // Catch: zzk -> L32
    L20:
        Log.e("AppSet", r4);     // Catch: zzk -> L32
        throw new zzk("Failed to store the app set ID.");     // Catch: zzk -> L32
    L19:
        r4 = new String("Failed to store app set ID generated for App ");     // Catch: zzk -> L32
        goto L20
    L22:
        zzg(r3);     // Catch: zzk -> L32
        Context r5 = this.zzb;     // Catch: zzk -> L32
        SharedPreferences r6 = zzf(r5);     // Catch: zzk -> L32
        long r7 = DefaultClock.getInstance().currentTimeMillis();     // Catch: zzk -> L32
        if (r6.edit().putLong("app_set_id_creation_time", r7).commit() == true) goto L30;
        String r9 = String.valueOf(r5.getPackageName());     // Catch: zzk -> L32
        if (r9.length() == 0) goto L27;
        String r10 = "Failed to store app set ID creation time for App ".concat(r9);     // Catch: zzk -> L32
    L28:
        Log.e("AppSet", r10);     // Catch: zzk -> L32
        throw new zzk("Failed to store the app set ID creation time.");     // Catch: zzk -> L32
    L27:
        r10 = new String("Failed to store app set ID creation time for App ");     // Catch: zzk -> L32
    L30:
        r8.setResult(new AppSetIdInfo(r0, 1));
        return;
    L32:
        e = move-exception;
        r8.setException(e);
        return;
    L5:
        if (DefaultClock.getInstance().currentTimeMillis() > r2) goto L12;
        zzg(this.zzb);     // Catch: zzk -> L9
    L9:
        e = move-exception;
        r8.setException(e);
    }
}
