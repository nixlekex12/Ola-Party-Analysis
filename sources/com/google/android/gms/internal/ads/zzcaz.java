package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import androidx.annotation.GuardedBy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
final class zzcaz {

    @GuardedBy
    private final Map zza;

    @GuardedBy
    private final List zzb;
    private final Context zzc;
    private final zzcak zzd;

    zzcaz(Context r2, zzcak r3) {
        this.zza = new HashMap();
        this.zzb = new ArrayList();
        this.zzc = r2;
        this.zzd = r3;
    }

    static /* bridge */ /* synthetic */ List zza(zzcaz r0) {
        return r0.zzb;
    }

    final /* synthetic */ void zzb(Map r1, SharedPreferences r2, String r3, String r4) {
        if (r1.containsKey(r3) == true) goto L6;
        return;
    L6:
        if (((Set) r1.get(r3)).contains(r4) == false) goto L9;
        this.zzd.zzd();
        return;
    }

    final synchronized void zzc(String r4) {
        monitor-enter(this);
    L14:
        th = move-exception;
        throw th;
    L4:
        if (this.zza.containsKey(r4) == false) goto L8;
        monitor-exit(this);
        return;
    L8:
        if (Objects.equals(r4, "__default__") == false) goto L10;
        SharedPreferences r0 = PreferenceManager.getDefaultSharedPreferences(this.zzc);     // Catch: Throwable -> L14
    L11:
        zzcay r1 = new zzcay(this, r4);     // Catch: Throwable -> L14
        this.zza.put(r4, r1);     // Catch: Throwable -> L14
        r0.registerOnSharedPreferenceChangeListener(r1);     // Catch: Throwable -> L14
        monitor-exit(this);
        return;
    L10:
        r0 = this.zzc.getSharedPreferences(r4, 0);     // Catch: Throwable -> L14
        goto L11
    }

    final synchronized void zzd(zzcax r2) {
        monitor-enter(this);
        this.zzb.add(r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
