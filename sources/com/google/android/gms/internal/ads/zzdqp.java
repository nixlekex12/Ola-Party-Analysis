package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdqp implements Callable {
    private final com.google.android.gms.ads.internal.zza zza;
    private final zzchq zzb;
    private final Context zzc;
    private final zzdvc zzd;
    private final zzefz zze;
    private final Executor zzf;
    private final zzaxd zzg;
    private final VersionInfoParcel zzh;
    private final zzfoe zzi;
    private final zzegk zzj;
    private final zzfhs zzk;

    public zzdqp(Context r1, Executor r2, zzaxd r3, VersionInfoParcel r4, com.google.android.gms.ads.internal.zza r5, zzchq r6, zzefz r7, zzfoe r8, zzdvc r9, zzegk r10, zzfhs r11) {
        this.zzc = r1;
        this.zzf = r2;
        this.zzg = r3;
        this.zzh = r4;
        this.zza = r5;
        this.zzb = r6;
        this.zze = r7;
        this.zzi = r8;
        this.zzd = r9;
        this.zzj = r10;
        this.zzk = r11;
    }

    static /* bridge */ /* synthetic */ Context zza(zzdqp r0) {
        return r0.zzc;
    }

    static /* bridge */ /* synthetic */ zzaxd zzb(zzdqp r0) {
        return r0.zzg;
    }

    static /* bridge */ /* synthetic */ com.google.android.gms.ads.internal.zza zzc(zzdqp r0) {
        return r0.zza;
    }

    static /* bridge */ /* synthetic */ VersionInfoParcel zzd(zzdqp r0) {
        return r0.zzh;
    }

    static /* bridge */ /* synthetic */ zzchq zze(zzdqp r0) {
        return r0.zzb;
    }

    static /* bridge */ /* synthetic */ zzdvc zzf(zzdqp r0) {
        return r0.zzd;
    }

    static /* bridge */ /* synthetic */ zzefz zzg(zzdqp r0) {
        return r0.zze;
    }

    static /* bridge */ /* synthetic */ zzegk zzh(zzdqp r0) {
        return r0.zzj;
    }

    static /* bridge */ /* synthetic */ zzfhs zzi(zzdqp r0) {
        return r0.zzk;
    }

    static /* bridge */ /* synthetic */ zzfoe zzj(zzdqp r0) {
        return r0.zzi;
    }

    static /* bridge */ /* synthetic */ Executor zzk(zzdqp r0) {
        return r0.zzf;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() throws Exception {
        zzdqs r0 = new zzdqs(this);
        r0.zzk();
        return r0;
    }
}
