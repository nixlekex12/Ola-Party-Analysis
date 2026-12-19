package com.google.android.gms.ads.internal.util;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import androidx.annotation.GuardedBy;
import com.google.android.gms.internal.ads.zzbeg;
import com.google.android.gms.internal.ads.zzbep;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcf {

    @GuardedBy
    private final Map zza;

    @GuardedBy
    private final List zzb;
    private final Context zzc;

    zzcf(Context r2) {
        this.zza = new HashMap();
        this.zzb = new ArrayList();
        this.zzc = r2;
    }

    static /* bridge */ /* synthetic */ List zza(zzcf r0) {
        return r0.zzb;
    }

    final synchronized void zzb(String r4) {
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
        zzce r1 = new zzce(this, r4);     // Catch: Throwable -> L14
        this.zza.put(r4, r1);     // Catch: Throwable -> L14
        r0.registerOnSharedPreferenceChangeListener(r1);     // Catch: Throwable -> L14
        monitor-exit(this);
        return;
    L10:
        r0 = this.zzc.getSharedPreferences(r4, 0);     // Catch: Throwable -> L14
        goto L11
    }

    public final void zzc() {
        zzbeg r0 = zzbep.zzkt;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == true) goto L5;
        return;
    L5:
        com.google.android.gms.ads.internal.zzu.zzp();
        zzbeg r1 = zzbep.zzky;
        Map r2 = zzt.zzv((String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1));
        Iterator r3 = r2.keySet().iterator();
    L7:
        if (r3.hasNext() == false) goto L9;
        zzb((String) r3.next());
        goto L7
    L9:
        zzd(new zzcd(r2));
    }

    final synchronized void zzd(zzcd r2) {
        monitor-enter(this);
        this.zzb.add(r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
