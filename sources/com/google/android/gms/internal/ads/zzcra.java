package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;
import com.google.android.gms.common.util.Clock;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcra implements zzban, zzdag, com.google.android.gms.ads.internal.overlay.zzp, zzdaf {
    private final zzcqv zza;
    private final zzcqw zzb;
    private final Set zzc;
    private final zzbqt zzd;
    private final Executor zze;
    private final Clock zzf;
    private final AtomicBoolean zzg;
    private final zzcqz zzh;
    private boolean zzi;
    private WeakReference zzj;

    public zzcra(zzbqq r3, zzcqw r4, Executor r5, zzcqv r6, Clock r7) {
        this.zzc = new HashSet();
        this.zzg = new AtomicBoolean(false);
        this.zzh = new zzcqz();
        this.zzi = false;
        this.zzj = new WeakReference(this);
        this.zza = r6;
        zzbqb r8 = zzbqe.zza;
        this.zzd = r3.zza("google.afma.activeView.handleUpdate", r8, r8);
        this.zzb = r4;
        this.zze = r5;
        this.zzf = r7;
    }

    private final void zzk() {
        Iterator r0 = this.zzc.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        zzchd r1 = (zzchd) r0.next();
        this.zza.zzf(r1);
        goto L4
    L6:
        this.zza.zze();
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzp
    public final synchronized void zzdH() {
        monitor-enter(this);
        this.zzh.zzb = false;     // Catch: Throwable -> L6
        zzg();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzdag
    public final synchronized void zzdj(@Nullable Context r2) {
        monitor-enter(this);
        this.zzh.zze = "u";     // Catch: Throwable -> L6
        zzg();     // Catch: Throwable -> L6
        zzk();     // Catch: Throwable -> L6
        this.zzi = true;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzp
    public final synchronized void zzdk() {
        monitor-enter(this);
        this.zzh.zzb = true;     // Catch: Throwable -> L6
        zzg();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzdag
    public final synchronized void zzdl(@Nullable Context r2) {
        monitor-enter(this);
        this.zzh.zzb = true;     // Catch: Throwable -> L6
        zzg();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzdag
    public final synchronized void zzdm(@Nullable Context r2) {
        monitor-enter(this);
        this.zzh.zzb = false;     // Catch: Throwable -> L6
        zzg();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzban
    public final synchronized void zzdp(zzbam r3) {
        monitor-enter(this);
        zzcqz r0 = this.zzh;     // Catch: Throwable -> L6
        r0.zza = r3.zzj;     // Catch: Throwable -> L6
        r0.zzf = r3;     // Catch: Throwable -> L6
        zzg();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzp
    public final void zzdq() {
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzp
    public final void zzdr() {
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzp
    public final void zzdt() {
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzp
    public final void zzdu(int r1) {
    }

    public final synchronized void zzg() {
        monitor-enter(this);
    L25:
        th = move-exception;
        throw th;
    L4:
        if (this.zzj.get() != null) goto L6;
        zzj();     // Catch: Throwable -> L25
        monitor-exit(this);
        return;
    L6:
        if (this.zzi == false) goto L8;
    L20:
        monitor-exit(this);
        return;
    L8:
        if (this.zzg.get() == false) goto L20;
        zzcqz r0 = this.zzh;     // Catch: Exception -> L16 Throwable -> L25
        r0.zzd = this.zzf.elapsedRealtime();     // Catch: Exception -> L16 Throwable -> L25
        final JSONObject r1 = this.zzb.zza(this.zzh);     // Catch: Exception -> L16 Throwable -> L25
        Iterator r2 = this.zzc.iterator();     // Catch: Exception -> L16 Throwable -> L25
    L11:
        if (r2.hasNext() == false) goto L13;
        final zzchd r3 = (zzchd) r2.next();     // Catch: Exception -> L16 Throwable -> L25
        this.zze.execute(new zzcqy(r3, r1));     // Catch: Exception -> L16 Throwable -> L25
        goto L11
    L13:
        zzccl.zzb(this.zzd.zzb(r1), "ActiveViewListener.callActiveViewJs");     // Catch: Exception -> L16 Throwable -> L25
        monitor-exit(this);
        return;
    L16:
        e = move-exception;
        com.google.android.gms.ads.internal.util.zze.zzb("Failed to call ActiveViewJS", e);     // Catch: Throwable -> L25
    }

    public final synchronized void zzh(zzchd r2) {
        monitor-enter(this);
        this.zzc.add(r2);     // Catch: Throwable -> L6
        this.zza.zzd(r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final void zzi(Object r2) {
        this.zzj = new WeakReference(r2);
    }

    public final synchronized void zzj() {
        monitor-enter(this);
        zzk();     // Catch: Throwable -> L6
        this.zzi = true;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzdaf
    public final synchronized void zzr() {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (this.zzg.compareAndSet(false, true) == false) goto L8;
        this.zza.zzc(this);     // Catch: Throwable -> L10
        zzg();     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L8:
        monitor-exit(this);
    }
}
