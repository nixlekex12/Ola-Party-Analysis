package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.util.Clock;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class zzccc implements zzbbg {

    @VisibleForTesting
    final zzcbz zza;

    @VisibleForTesting
    final HashSet zzb;

    @VisibleForTesting
    final HashSet zzc;
    private final Object zzd;
    private final com.google.android.gms.ads.internal.util.zzg zze;
    private final zzcca zzf;
    private boolean zzg;

    public zzccc(String r2, com.google.android.gms.ads.internal.util.zzg r3) {
        this.zzd = new Object();
        this.zzb = new HashSet();
        this.zzc = new HashSet();
        this.zzg = false;
        this.zza = new zzcbz(r2, r3);
        this.zze = r3;
        this.zzf = new zzcca();
    }

    @Override // com.google.android.gms.internal.ads.zzbbg
    public final void zza(boolean r5) {
        long r0 = com.google.android.gms.ads.internal.zzu.zzB().currentTimeMillis();
        if (r5 == false) goto L10;
        long r1 = r0 - this.zze.zzd();
        zzbeg r6 = zzbep.zzaU;
        if (r1 <= ((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r6)).longValue()) goto L7;
        zzcbz r7 = this.zza;
        int r2 = -1;
    L8:
        r7.zzd = r2;
        this.zzg = true;
        return;
    L7:
        r7 = this.zza;
        r2 = this.zze.zzc();
        goto L8
    L10:
        this.zze.zzu(r0);
        this.zze.zzL(this.zza.zzd);
    }

    public final int zzb() {
        Object r0 = this.zzd;
        monitor-enter(r0);
        int r1 = this.zza.zza();     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    public final zzcbr zzc(Clock r3, String r4) {
        return new zzcbr(r3, this, this.zzf.zza(), r4);
    }

    public final String zzd() {
        return this.zzf.zzb();
    }

    public final void zze(zzcbr r3) {
        Object r0 = this.zzd;
        monitor-enter(r0);
        this.zzb.add(r3);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final void zzf() {
        Object r0 = this.zzd;
        monitor-enter(r0);
        this.zza.zzc();     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final void zzg() {
        Object r0 = this.zzd;
        monitor-enter(r0);
        this.zza.zzd();     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final void zzh() {
        Object r0 = this.zzd;
        monitor-enter(r0);
        this.zza.zze();     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final void zzi() {
        Object r0 = this.zzd;
        monitor-enter(r0);
        this.zza.zzf();     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final void zzj(com.google.android.gms.ads.internal.client.zzl r3, long r4) {
        Object r0 = this.zzd;
        monitor-enter(r0);
        this.zza.zzg(r3, r4);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final void zzk() {
        Object r0 = this.zzd;
        monitor-enter(r0);
        this.zza.zzh();     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final void zzl(HashSet r3) {
        Object r0 = this.zzd;
        monitor-enter(r0);
        this.zzb.addAll(r3);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final boolean zzm() {
        return this.zzg;
    }

    public final Bundle zzn(Context r5, zzfiw r6) {
        HashSet r0 = new HashSet();
        Object r1 = this.zzd;
        monitor-enter(r1);
        r0.addAll(this.zzb);     // Catch: Throwable -> L16
        this.zzb.clear();     // Catch: Throwable -> L16
        monitor-exit(r1);     // Catch: Throwable -> L16
        Bundle r2 = new Bundle();
        r2.putBundle("app", this.zza.zzb(r5, this.zzf.zzb()));
        Bundle r7 = new Bundle();
        Iterator r3 = this.zzc.iterator();
        if (r3.hasNext() == true) goto L14;
        r2.putBundle("slots", r7);
        ArrayList<? extends Parcelable> r8 = new ArrayList();
        Iterator r4 = r0.iterator();
    L10:
        if (r4.hasNext() == false) goto L12;
        r8.add(((zzcbr) r4.next()).zza());
        goto L10
    L12:
        r2.putParcelableArrayList("ads", r8);
        r6.zzc(r0);
        return r2;
    L14:
        zzccb r9 = (zzccb) r3.next();
        throw null;
    L16:
        th = move-exception;
        throw th;
    }
}
