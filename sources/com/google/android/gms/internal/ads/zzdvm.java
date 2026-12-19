package com.google.android.gms.internal.ads;

import androidx.annotation.GuardedBy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdvm {
    private final com.google.android.gms.ads.internal.util.zzg zza;

    @GuardedBy
    private final List zzb;

    @GuardedBy
    private boolean zzc;

    @GuardedBy
    private boolean zzd;
    private final String zze;
    private final zzdvh zzf;

    public zzdvm(String r2, zzdvh r3) {
        this.zzb = new ArrayList();
        this.zzc = false;
        this.zzd = false;
        this.zze = r2;
        this.zzf = r3;
        this.zza = com.google.android.gms.ads.internal.zzu.zzo().zzi();
    }

    private final Map zzg() {
        Map r0 = this.zzf.zza();
        r0.put("tms", Long.toString(com.google.android.gms.ads.internal.zzu.zzB().elapsedRealtime(), 10));
        if (this.zza.zzS() == false) goto L5;
        String r1 = "";
    L6:
        r0.put("tid", r1);
        return r0;
    L5:
        r1 = this.zze;
        goto L6
    }

    public final synchronized void zza(String r3) {
        monitor-enter(this);
        zzbeg r4 = zzbep.zzca;     // Catch: Throwable -> L10
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r4)).booleanValue() == true) goto L7;
        monitor-exit(this);
        return;
    L7:
        Map r5 = zzg();     // Catch: Throwable -> L10
        r5.put("action", "aaia");     // Catch: Throwable -> L10
        r5.put("aair", "MalformedJson");     // Catch: Throwable -> L10
        this.zzb.add(r5);     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzb(String r4, String r5) {
        monitor-enter(this);
        zzbeg r0 = zzbep.zzca;     // Catch: Throwable -> L10
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == true) goto L7;
        monitor-exit(this);
        return;
    L7:
        Map r1 = zzg();     // Catch: Throwable -> L10
        r1.put("action", "adapter_init_finished");     // Catch: Throwable -> L10
        r1.put("ancn", r4);     // Catch: Throwable -> L10
        r1.put("rqe", r5);     // Catch: Throwable -> L10
        this.zzb.add(r1);     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzc(String r4) {
        monitor-enter(this);
        zzbeg r0 = zzbep.zzca;     // Catch: Throwable -> L10
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == true) goto L7;
        monitor-exit(this);
        return;
    L7:
        Map r1 = zzg();     // Catch: Throwable -> L10
        r1.put("action", "adapter_init_started");     // Catch: Throwable -> L10
        r1.put("ancn", r4);     // Catch: Throwable -> L10
        this.zzb.add(r1);     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzd(String r4) {
        monitor-enter(this);
        zzbeg r0 = zzbep.zzca;     // Catch: Throwable -> L10
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == true) goto L7;
        monitor-exit(this);
        return;
    L7:
        Map r1 = zzg();     // Catch: Throwable -> L10
        r1.put("action", "adapter_init_finished");     // Catch: Throwable -> L10
        r1.put("ancn", r4);     // Catch: Throwable -> L10
        this.zzb.add(r1);     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    public final synchronized void zze() {
        monitor-enter(this);
        zzbeg r0 = zzbep.zzca;     // Catch: Throwable -> L17
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == true) goto L7;
    L15:
        monitor-exit(this);
        return;
    L7:
        if (this.zzd == true) goto L15;
        Map r1 = zzg();     // Catch: Throwable -> L17
        r1.put("action", "init_finished");     // Catch: Throwable -> L17
        this.zzb.add(r1);     // Catch: Throwable -> L17
        Iterator r2 = this.zzb.iterator();     // Catch: Throwable -> L17
    L10:
        if (r2.hasNext() == false) goto L12;
        Map r3 = (Map) r2.next();     // Catch: Throwable -> L17
        this.zzf.zzf(r3);     // Catch: Throwable -> L17
        goto L10
    L12:
        this.zzd = true;     // Catch: Throwable -> L17
        monitor-exit(this);
        return;
    L17:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzf() {
        monitor-enter(this);
        zzbeg r0 = zzbep.zzca;     // Catch: Throwable -> L13
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == true) goto L7;
    L11:
        monitor-exit(this);
        return;
    L7:
        if (this.zzc == true) goto L11;
        Map r1 = zzg();     // Catch: Throwable -> L13
        r1.put("action", "init_started");     // Catch: Throwable -> L13
        this.zzb.add(r1);     // Catch: Throwable -> L13
        this.zzc = true;     // Catch: Throwable -> L13
        monitor-exit(this);
        return;
    L13:
        th = move-exception;
        throw th;
    }
}
