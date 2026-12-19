package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.StrictMode;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import androidx.collection.a;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzhz implements zzhj {

    @GuardedBy
    private static final Map zza = null;
    private final SharedPreferences zzb;
    private final SharedPreferences.OnSharedPreferenceChangeListener zzc;

    static {
        zza = new a();
    }

    @Nullable
    static zzhz zza(Context r1, String r2) {
        if (zzha.zza() == false) goto L5;
        throw null;
    L5:
        monitor-enter(zzhz.class);
        zzhz r0 = (zzhz) zza.get(null);     // Catch: Throwable -> L15
        if (r0 == null) goto L10;
        monitor-exit(zzhz.class);     // Catch: Throwable -> L15
        return r0;
    L10:
        StrictMode.ThreadPolicy r3 = StrictMode.allowThreadDiskReads();     // Catch: Throwable -> L15
        throw null;     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        StrictMode.setThreadPolicy(r3);     // Catch: Throwable -> L15
        throw th;     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        throw th;
    }

    static synchronized void zzc() {
        monitor-enter(zzhz.class);
        Map r1 = zza;     // Catch: Throwable -> L11
        Iterator r2 = r1.values().iterator();     // Catch: Throwable -> L11
        if (r2.hasNext() == true) goto L9;
        r1.clear();     // Catch: Throwable -> L11
        monitor-exit(zzhz.class);
        return;
    L9:
        SharedPreferences r3 = ((zzhz) r2.next()).zzb;     // Catch: Throwable -> L11
        throw null;     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.measurement.zzhj
    @Nullable
    public final Object zzb(String r1) {
        throw null;
    }
}
