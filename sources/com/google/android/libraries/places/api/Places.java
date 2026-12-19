package com.google.android.libraries.places.api;

import android.content.Context;
import androidx.annotation.Nullable;
import androidx.annotation.RecentlyNonNull;
import com.google.android.libraries.places.api.net.PlacesClient;
import com.google.android.libraries.places.internal.zzgg;
import com.google.android.libraries.places.internal.zzgh;
import com.google.android.libraries.places.internal.zzgi;
import com.google.android.libraries.places.internal.zzgk;
import com.google.android.libraries.places.internal.zzgr;
import com.google.android.libraries.places.internal.zzgt;
import com.google.android.libraries.places.internal.zziy;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public final class Places {
    private static final zzgk zza = null;

    @Nullable
    private static volatile zzgi zzb;

    static {
        zza = new zzgk();
    }

    private Places() {
    }

    @RecentlyNonNull
    public static synchronized PlacesClient createClient(@RecentlyNonNull Context r2) {
        monitor-enter(Places.class);
        zziy.zzc(r2, "Context must not be null.");     // Catch: Throwable -> L7 Throwable -> L9 Error -> L11
        PlacesClient r3 = zza(r2, zzgr.zzd(r2).zze());     // Catch: Throwable -> L7 Throwable -> L9 Error -> L11
        monitor-exit(Places.class);
        return r3;
    L7:
        th = move-exception;
        throw th;
    L9:
        e = move-exception;
        zzgt.zzb(e);     // Catch: Throwable -> L7
        throw e;     // Catch: Throwable -> L7
    }

    public static synchronized void deinitialize() {
        monitor-enter(Places.class);
        zza.zzc();     // Catch: Throwable -> L7
        monitor-exit(Places.class);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public static void initialize(@RecentlyNonNull Context r2, @RecentlyNonNull String r3) {
        zzb(r2, r3, null, false);     // Catch: Throwable -> L5 Error -> L7
        return;
    L5:
        e = move-exception;
        zzgt.zzb(e);
        throw e;
    }

    public static synchronized void initialize(@RecentlyNonNull Context r2, @RecentlyNonNull String r3, @Nullable Locale r4) {
        monitor-enter(Places.class);
        zzb(r2, r3, r4, false);     // Catch: Throwable -> L8 RuntimeException -> L10 Throwable -> L12
        monitor-exit(Places.class);
        return;
    L8:
        th = move-exception;
        throw th;
    L12:
        e = move-exception;
        zzgt.zzb(e);     // Catch: Throwable -> L8
        throw e;     // Catch: Throwable -> L8
    }

    public static synchronized boolean isInitialized() {
        monitor-enter(Places.class);
        boolean r1 = zza.zzf();     // Catch: Throwable -> L7 RuntimeException -> L9 Throwable -> L11
        monitor-exit(Places.class);
        return r1;
    L7:
        th = move-exception;
        throw th;
    L11:
        e = move-exception;
        zzgt.zzb(e);     // Catch: Throwable -> L7
        throw e;     // Catch: Throwable -> L7
    }

    public static synchronized PlacesClient zza(Context r3, zzgr r4) {
        monitor-enter(Places.class);
        zziy.zzc(r3, "Context must not be null.");     // Catch: Throwable -> L7 RuntimeException -> L9 Throwable -> L11
        zziy.zzk(isInitialized(), "Places must be initialized first.");     // Catch: Throwable -> L7 RuntimeException -> L9 Throwable -> L11
        zzgh r1 = zzgg.zza();     // Catch: Throwable -> L7 RuntimeException -> L9 Throwable -> L11
        r1.zzc(r3);     // Catch: Throwable -> L7 RuntimeException -> L9 Throwable -> L11
        r1.zza(zza);     // Catch: Throwable -> L7 RuntimeException -> L9 Throwable -> L11
        r1.zzb(r4);     // Catch: Throwable -> L7 RuntimeException -> L9 Throwable -> L11
        PlacesClient r5 = r1.zzd().zza();     // Catch: Throwable -> L7 RuntimeException -> L9 Throwable -> L11
        monitor-exit(Places.class);
        return r5;
    L7:
        th = move-exception;
        throw th;
    L11:
        e = move-exception;
        zzgt.zzb(e);     // Catch: Throwable -> L7
        throw e;     // Catch: Throwable -> L7
    }

    public static synchronized void zzb(@RecentlyNonNull Context r2, @RecentlyNonNull String r3, @Nullable Locale r4, boolean r5) {
        monitor-enter(Places.class);
        zziy.zzc(r2, "Application context must not be null.");     // Catch: Throwable -> L7 RuntimeException -> L9 Throwable -> L11
        zziy.zzc(r3, "API Key must not be null.");     // Catch: Throwable -> L7 RuntimeException -> L9 Throwable -> L11
        zziy.zze(!r3.isEmpty(), "API Key must not be empty.");     // Catch: Throwable -> L7 RuntimeException -> L9 Throwable -> L11
        zzgt.zza(r2.getApplicationContext(), false);     // Catch: Throwable -> L7 RuntimeException -> L9 Throwable -> L11
        zza.zzd(r3, r4, false);     // Catch: Throwable -> L7 RuntimeException -> L9 Throwable -> L11
        monitor-exit(Places.class);
        return;
    L7:
        th = move-exception;
        throw th;
    L11:
        e = move-exception;
        zzgt.zzb(e);     // Catch: Throwable -> L7
        throw e;     // Catch: Throwable -> L7
    }

    public static synchronized zzgk zzc() {
        monitor-enter(Places.class);
        zzgk r1 = zza;     // Catch: Throwable -> L7
        monitor-exit(Places.class);
        return r1;
    L7:
        th = move-exception;
        throw th;
    }
}
