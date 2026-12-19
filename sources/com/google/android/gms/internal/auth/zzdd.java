package com.google.android.gms.internal.auth;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.StrictMode;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import androidx.collection.a;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdd implements zzcl {

    @GuardedBy
    private static final Map zza = null;
    private final SharedPreferences zzb;
    private final SharedPreferences.OnSharedPreferenceChangeListener zzc;

    static {
        zza = new a();
    }

    @Nullable
    static zzdd zza(Context r0, String r1, Runnable r2) {
        if (zzcc.zzb() == false) goto L5;
        throw null;
    L5:
        monitor-enter(zzdd.class);
        zzdd r3 = (zzdd) zza.get(null);     // Catch: Throwable -> L15
        if (r3 == null) goto L10;
        monitor-exit(zzdd.class);     // Catch: Throwable -> L15
        return r3;
    L10:
        StrictMode.ThreadPolicy r4 = StrictMode.allowThreadDiskReads();     // Catch: Throwable -> L15
        throw null;     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        StrictMode.setThreadPolicy(r4);     // Catch: Throwable -> L15
        throw th;     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        throw th;
    }

    static synchronized void zzc() {
        monitor-enter(zzdd.class);
        Map r1 = zza;     // Catch: Throwable -> L11
        Iterator r2 = r1.values().iterator();     // Catch: Throwable -> L11
        if (r2.hasNext() == true) goto L9;
        r1.clear();     // Catch: Throwable -> L11
        monitor-exit(zzdd.class);
        return;
    L9:
        SharedPreferences r3 = ((zzdd) r2.next()).zzb;     // Catch: Throwable -> L11
        throw null;     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.auth.zzcl
    @Nullable
    public final Object zzb(String r1) {
        throw null;
    }
}
