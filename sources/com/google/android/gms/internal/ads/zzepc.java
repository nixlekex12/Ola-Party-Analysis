package com.google.android.gms.internal.ads;

import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.ads.admanager.AppEventListener;
import java.util.Iterator;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class zzepc implements AppEventListener, zzdcg, zzdaz, zzczo, zzdaf, com.google.android.gms.ads.internal.client.zza, zzczl, zzdbw, zzdab, zzdhi {

    @Nullable
    final zzdvc zza;

    @VisibleForTesting
    final BlockingQueue zzb;
    private final AtomicReference zzc;
    private final AtomicReference zzd;
    private final AtomicReference zze;
    private final AtomicReference zzf;
    private final AtomicReference zzg;
    private final AtomicBoolean zzh;
    private final AtomicBoolean zzi;
    private final AtomicBoolean zzj;

    public zzepc(@Nullable zzdvc r4) {
        this.zzc = new AtomicReference();
        this.zzd = new AtomicReference();
        this.zze = new AtomicReference();
        this.zzf = new AtomicReference();
        this.zzg = new AtomicReference();
        this.zzh = new AtomicBoolean(true);
        this.zzi = new AtomicBoolean(false);
        this.zzj = new AtomicBoolean(false);
        zzbeg r1 = zzbep.zziR;
        this.zzb = new ArrayBlockingQueue(((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).intValue());
        this.zza = r4;
    }

    private final void zzo() {
        if (this.zzi.get() == true) goto L5;
        return;
    L5:
        if (this.zzj.get() == false) goto L15;
        Iterator r0 = this.zzb.iterator();
    L9:
        if (r0.hasNext() == false) goto L11;
        final Pair r1 = (Pair) r0.next();
        zzfdy.zza(this.zzd, new zzeon(r1));
        goto L9
    L11:
        this.zzb.clear();
        this.zzh.set(false);
        return;
    }

    @Override // com.google.android.gms.ads.internal.client.zza
    public final void onAdClicked() {
        zzbeg r0 = zzbep.zzkM;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == true) goto L6;
        zzfdy.zza(this.zzc, new zzepa());
        return;
    }

    @Override // com.google.android.gms.ads.admanager.AppEventListener
    public final synchronized void onAppEvent(final String r4, final String r5) {
        monitor-enter(this);
    L17:
        th = move-exception;
        throw th;
    L4:
        if (this.zzh.get() == true) goto L6;
        zzfdy.zza(this.zzd, new zzeou(r4, r5));     // Catch: Throwable -> L17
        monitor-exit(this);
        return;
    L6:
        if (this.zzb.offer(new Pair(r4, r5)) == true) goto L12;
        com.google.android.gms.ads.internal.util.client.zzm.zze("The queue for app events is full, dropping the new event.");     // Catch: Throwable -> L17
        zzdvc r0 = this.zza;     // Catch: Throwable -> L17
        if (r0 == null) goto L12;
        zzdvb r1 = r0.zza();     // Catch: Throwable -> L17
        r1.zzb("action", "dae_action");     // Catch: Throwable -> L17
        r1.zzb("dae_name", r4);     // Catch: Throwable -> L17
        r1.zzb("dae_data", r5);     // Catch: Throwable -> L17
        r1.zzf();     // Catch: Throwable -> L17
        monitor-exit(this);
        return;
    L12:
        monitor-exit(this);
    }

    @Override // com.google.android.gms.internal.ads.zzczl
    public final void zza() {
        zzfdx r0 = new zzeok();
        zzfdy.zza(this.zzc, r0);
        zzfdx r1 = new zzeol();
        zzfdy.zza(this.zzg, r1);
    }

    @Override // com.google.android.gms.internal.ads.zzczl
    public final void zzb() {
        zzfdx r0 = new zzeov();
        zzfdy.zza(this.zzc, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzczl
    public final void zzc() {
        zzfdx r0 = new zzeox();
        zzfdy.zza(this.zzc, r0);
        zzfdx r1 = new zzeoy();
        zzfdy.zza(this.zzg, r1);
        zzfdx r2 = new zzeoz();
        zzfdy.zza(this.zzg, r2);
    }

    @Override // com.google.android.gms.internal.ads.zzczo
    public final void zzdB(final com.google.android.gms.ads.internal.client.zze r3) {
        zzfdx r0 = new zzeoo(r3);
        zzfdy.zza(this.zzc, r0);
        zzfdx r1 = new zzeop(r3);
        zzfdy.zza(this.zzc, r1);
        zzfdx r2 = new zzeoq(r3);
        zzfdy.zza(this.zzf, r2);
        this.zzh.set(false);
        this.zzb.clear();
    }

    @Override // com.google.android.gms.internal.ads.zzdhi
    public final void zzdG() {
        zzbeg r0 = zzbep.zzkM;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L5;
        zzfdy.zza(this.zzc, new zzepa());
    L5:
        zzfdy.zza(this.zzg, new zzeom());
    }

    @Override // com.google.android.gms.internal.ads.zzdhi
    public final void zzdf() {
        zzfdx r0 = new zzeow();
        zzfdy.zza(this.zzc, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzdcg
    public final void zzdn(zzbxu r1) {
    }

    @Override // com.google.android.gms.internal.ads.zzdcg
    public final void zzdo(zzfhf r2) {
        this.zzh.set(true);
        this.zzj.set(false);
    }

    @Override // com.google.android.gms.internal.ads.zzczl
    public final void zzds(zzbyh r1, String r2, String r3) {
    }

    @Override // com.google.android.gms.internal.ads.zzczl
    public final void zze() {
    }

    @Override // com.google.android.gms.internal.ads.zzczl
    public final void zzf() {
    }

    public final synchronized com.google.android.gms.ads.internal.client.zzbh zzg() {
        monitor-enter(this);
        com.google.android.gms.ads.internal.client.zzbh r0 = (com.google.android.gms.ads.internal.client.zzbh) this.zzc.get();     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzdbw
    public final void zzh(@NonNull final com.google.android.gms.ads.internal.client.zzs r2) {
        zzfdx r0 = new zzepb(r2);
        zzfdy.zza(this.zze, r0);
    }

    public final synchronized com.google.android.gms.ads.internal.client.zzcb zzi() {
        monitor-enter(this);
        com.google.android.gms.ads.internal.client.zzcb r0 = (com.google.android.gms.ads.internal.client.zzcb) this.zzd.get();     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public final void zzj(com.google.android.gms.ads.internal.client.zzbh r2) {
        this.zzc.set(r2);
    }

    public final void zzk(com.google.android.gms.ads.internal.client.zzbk r2) {
        this.zzf.set(r2);
    }

    public final void zzl(com.google.android.gms.ads.internal.client.zzdg r2) {
        this.zze.set(r2);
    }

    public final void zzm(com.google.android.gms.ads.internal.client.zzcb r2) {
        this.zzd.set(r2);
        this.zzi.set(true);
        zzo();
    }

    public final void zzn(com.google.android.gms.ads.internal.client.zzci r2) {
        this.zzg.set(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzdab
    public final void zzq(final com.google.android.gms.ads.internal.client.zze r2) {
        zzfdx r0 = new zzeot(r2);
        zzfdy.zza(this.zzg, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzdaf
    public final void zzr() {
        zzfdx r0 = new zzeoj();
        zzfdy.zza(this.zzc, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzdaz
    public final synchronized void zzs() {
        monitor-enter(this);
        zzfdx r0 = new zzeor();     // Catch: Throwable -> L6
        zzfdy.zza(this.zzc, r0);     // Catch: Throwable -> L6
        zzfdx r1 = new zzeos();     // Catch: Throwable -> L6
        zzfdy.zza(this.zzf, r1);     // Catch: Throwable -> L6
        this.zzj.set(true);     // Catch: Throwable -> L6
        zzo();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
