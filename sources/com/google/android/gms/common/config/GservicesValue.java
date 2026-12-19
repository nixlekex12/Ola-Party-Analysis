package com.google.android.gms.common.config;

import android.os.Binder;
import android.os.StrictMode;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.errorprone.annotations.InlineMe;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public abstract class GservicesValue<T> {
    private static final Object zzc = null;

    @NonNull
    protected final String zza;

    @NonNull
    protected final Object zzb;

    @Nullable
    private Object zzd;

    static {
        zzc = new Object();
    }

    protected GservicesValue(@NonNull String r1, @NonNull Object r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @ResultIgnorabilityUnspecified
    @KeepForSdk
    public static boolean isInitialized() {
        Object r0 = zzc;
        monitor-enter(r0);
        monitor-exit(r0);     // Catch: Throwable -> L7
        return false;
    L7:
        th = move-exception;
        throw th;
    }

    @NonNull
    @KeepForSdk
    public static GservicesValue<Float> value(@NonNull String r1, @NonNull Float r2) {
        return new zzd(r1, r2);
    }

    @NonNull
    @KeepForSdk
    public static GservicesValue<Integer> value(@NonNull String r1, @NonNull Integer r2) {
        return new zzc(r1, r2);
    }

    @NonNull
    @KeepForSdk
    public static GservicesValue<Long> value(@NonNull String r1, @NonNull Long r2) {
        return new zzb(r1, r2);
    }

    @NonNull
    @KeepForSdk
    public static GservicesValue<String> value(@NonNull String r1, @NonNull String r2) {
        return new zze(r1, r2);
    }

    @NonNull
    @KeepForSdk
    public static GservicesValue<Boolean> value(@NonNull String r1, boolean r2) {
        return new zza(r1, Boolean.valueOf(r2));
    }

    @NonNull
    @ResultIgnorabilityUnspecified
    @KeepForSdk
    public final T get() {
        T r0 = (T) this.zzd;
        if (r0 == null) goto L5;
        return r0;
    L5:
        StrictMode.ThreadPolicy r1 = StrictMode.allowThreadDiskReads();
        Object r2 = zzc;
        monitor-enter(r2);
        monitor-exit(r2);     // Catch: Throwable -> L28
        monitor-enter(r2);
        monitor-exit(r2);     // Catch: Throwable -> L25
        T r3 = (T) zza(this.zza);
    L18:
        StrictMode.setThreadPolicy(r1);
        return r3;
    L14:
        long r4 = Binder.clearCallingIdentity();     // Catch: Throwable -> L12
        Object r5 = zza(this.zza);     // Catch: Throwable -> L20
        Binder.restoreCallingIdentity(r4);     // Catch: Throwable -> L12
        r3 = (T) r5;
        goto L18
    L20:
        th = move-exception;
        Binder.restoreCallingIdentity(r4);     // Catch: Throwable -> L12
        throw th;     // Catch: Throwable -> L12
    L25:
        th = move-exception;
        throw th;
    L12:
        th = move-exception;
        StrictMode.setThreadPolicy(r1);
        throw th;
    L28:
        th = move-exception;
        throw th;
    }

    @NonNull
    @Deprecated
    @InlineMe
    @KeepForSdk
    public final T getBinderSafe() {
        return get();
    }

    @KeepForSdk
    @VisibleForTesting
    public void override(@NonNull T r3) {
        Log.w("GservicesValue", "GservicesValue.override(): test should probably call initForTests() first");
        this.zzd = r3;
        Object r4 = zzc;
        monitor-enter(r4);
        monitor-enter(r4);     // Catch: Throwable -> L11
        monitor-exit(r4);     // Catch: Throwable -> L8
        monitor-exit(r4);     // Catch: Throwable -> L11
        return;
    L8:
        th = move-exception;
        throw th;     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    }

    @KeepForSdk
    @VisibleForTesting
    public void resetOverride() {
        this.zzd = null;
    }

    @NonNull
    protected abstract Object zza(@NonNull String r1);
}
