package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbpn extends zzccu {
    private final Object zza;
    private final zzbps zzb;
    private boolean zzc;

    public zzbpn(zzbps r2) {
        this.zza = new Object();
        this.zzb = r2;
    }

    static /* bridge */ /* synthetic */ zzbps zza(zzbpn r0) {
        return r0.zzb;
    }

    public final void zzb() {
        com.google.android.gms.ads.internal.util.zze.zza("release: Trying to acquire lock");
        Object r0 = this.zza;
        monitor-enter(r0);
        com.google.android.gms.ads.internal.util.zze.zza("release: Lock acquired");     // Catch: Throwable -> L13
        if (this.zzc == false) goto L9;
        com.google.android.gms.ads.internal.util.zze.zza("release: Lock already released");     // Catch: Throwable -> L13
        monitor-exit(r0);     // Catch: Throwable -> L13
        return;
    L9:
        this.zzc = true;     // Catch: Throwable -> L13
        zzj(new zzbpk(this), new zzccq());     // Catch: Throwable -> L13
        zzj(new zzbpl(this), new zzbpm(this));     // Catch: Throwable -> L13
        monitor-exit(r0);     // Catch: Throwable -> L13
        com.google.android.gms.ads.internal.util.zze.zza("release: Lock released");
        return;
    L13:
        th = move-exception;
        throw th;
    }
}
