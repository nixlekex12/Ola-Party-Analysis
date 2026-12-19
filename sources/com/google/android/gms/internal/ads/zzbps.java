package com.google.android.gms.internal.ads;

import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbps extends zzccu {
    private final Object zza;
    private final com.google.android.gms.ads.internal.util.zzbd zzb;
    private boolean zzc;
    private int zzd;

    public zzbps(com.google.android.gms.ads.internal.util.zzbd r2) {
        this.zza = new Object();
        this.zzb = r2;
        this.zzc = false;
        this.zzd = 0;
    }

    public final zzbpn zza() {
        zzbpn r0 = new zzbpn(this);
        com.google.android.gms.ads.internal.util.zze.zza("createNewReference: Trying to acquire lock");
        Object r1 = this.zza;
        monitor-enter(r1);
        com.google.android.gms.ads.internal.util.zze.zza("createNewReference: Lock acquired");     // Catch: Throwable -> L12
        zzj(new zzbpo(this, r0), new zzbpp(this, r0));     // Catch: Throwable -> L12
        if (this.zzd < 0) goto L7;
        boolean r2 = true;
    L8:
        Preconditions.checkState(r2);     // Catch: Throwable -> L12
        this.zzd++;     // Catch: Throwable -> L12
        monitor-exit(r1);     // Catch: Throwable -> L12
        com.google.android.gms.ads.internal.util.zze.zza("createNewReference: Lock released");
        return r0;
    L7:
        r2 = false;
    L12:
        th = move-exception;
        throw th;
    }

    public final void zzb() {
        com.google.android.gms.ads.internal.util.zze.zza("markAsDestroyable: Trying to acquire lock");
        Object r0 = this.zza;
        monitor-enter(r0);
        com.google.android.gms.ads.internal.util.zze.zza("markAsDestroyable: Lock acquired");     // Catch: Throwable -> L12
        if (this.zzd < 0) goto L7;
        boolean r1 = true;
    L8:
        Preconditions.checkState(r1);     // Catch: Throwable -> L12
        com.google.android.gms.ads.internal.util.zze.zza("Releasing root reference. JS Engine will be destroyed once other references are released.");     // Catch: Throwable -> L12
        this.zzc = true;     // Catch: Throwable -> L12
        zzc();     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L12
        com.google.android.gms.ads.internal.util.zze.zza("markAsDestroyable: Lock released");
        return;
    L7:
        r1 = false;
    L12:
        th = move-exception;
        throw th;
    }

    protected final void zzc() {
        com.google.android.gms.ads.internal.util.zze.zza("maybeDestroy: Trying to acquire lock");
        Object r0 = this.zza;
        monitor-enter(r0);
        com.google.android.gms.ads.internal.util.zze.zza("maybeDestroy: Lock acquired");     // Catch: Throwable -> L17
        if (this.zzd < 0) goto L7;
        boolean r1 = true;
    L8:
        Preconditions.checkState(r1);     // Catch: Throwable -> L17
        if (this.zzc == true) goto L11;
    L13:
        com.google.android.gms.ads.internal.util.zze.zza("There are still references to the engine. Not destroying.");     // Catch: Throwable -> L17
    L14:
        monitor-exit(r0);     // Catch: Throwable -> L17
        com.google.android.gms.ads.internal.util.zze.zza("maybeDestroy: Lock released");
        return;
    L11:
        if (this.zzd != 0) goto L13;
        com.google.android.gms.ads.internal.util.zze.zza("No reference is left (including root). Cleaning up engine.");     // Catch: Throwable -> L17
        zzj(new zzbpr(this), new zzccq());     // Catch: Throwable -> L17
        goto L14
    L7:
        r1 = false;
    L17:
        th = move-exception;
        throw th;
    }

    protected final void zzd() {
        com.google.android.gms.ads.internal.util.zze.zza("releaseOneReference: Trying to acquire lock");
        Object r0 = this.zza;
        monitor-enter(r0);
        com.google.android.gms.ads.internal.util.zze.zza("releaseOneReference: Lock acquired");     // Catch: Throwable -> L12
        if (this.zzd <= 0) goto L7;
        boolean r1 = true;
    L8:
        Preconditions.checkState(r1);     // Catch: Throwable -> L12
        com.google.android.gms.ads.internal.util.zze.zza("Releasing 1 reference for JS Engine");     // Catch: Throwable -> L12
        this.zzd--;     // Catch: Throwable -> L12
        zzc();     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L12
        com.google.android.gms.ads.internal.util.zze.zza("releaseOneReference: Lock released");
        return;
    L7:
        r1 = false;
    L12:
        th = move-exception;
        throw th;
    }
}
