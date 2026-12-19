package com.google.android.gms.internal.ads;

import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
final class zzfgd implements zzgfp {
    final /* synthetic */ zzepr zza;
    final /* synthetic */ zzfmn zzb;
    final /* synthetic */ zzfmc zzc;
    final /* synthetic */ zzfgf zzd;
    final /* synthetic */ zzfgg zze;

    zzfgd(zzfgg r1, zzepr r2, zzfmn r3, zzfmc r4, zzfgf r5) {
        this.zza = r2;
        this.zzb = r3;
        this.zzc = r4;
        this.zzd = r5;
        this.zze = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final void zza(Throwable r6) {
        zzdrm r0 = (zzdrm) zzfgg.zze(this.zze).zzd();
        if (r0 != null) goto L5;
        final com.google.android.gms.ads.internal.client.zze r1 = zzfiq.zzb(r6, null);
    L6:
        zzfgg r2 = this.zze;
        monitor-enter(r2);
        if (r0 == null) goto L10;
        r0.zza().zzdB(r1);     // Catch: Throwable -> L19
        zzfgg.zzh(this.zze).execute(new zzfgb(this, r1));     // Catch: Throwable -> L19
    L11:
        zzfil.zzb(r1.zza, r6, "RewardedAdLoader.onFailure");     // Catch: Throwable -> L19
        this.zza.zza();     // Catch: Throwable -> L19
        if (((Boolean) zzbgd.zzc.zze()).booleanValue() == false) goto L16;
        zzfmn r3 = this.zzb;     // Catch: Throwable -> L19
        if (r3 == null) goto L16;
        r3.zzc(r1);     // Catch: Throwable -> L19
        zzfmc r4 = this.zzc;     // Catch: Throwable -> L19
        r4.zzi(r6);     // Catch: Throwable -> L19
        r4.zzh(false);     // Catch: Throwable -> L19
        r3.zza(r4);     // Catch: Throwable -> L19
        r3.zzi();     // Catch: Throwable -> L19
    L17:
        monitor-exit(r2);     // Catch: Throwable -> L19
        return;
    L16:
        zzfmq r5 = zzfgg.zzg(this.zze);     // Catch: Throwable -> L19
        zzfmc r7 = this.zzc;     // Catch: Throwable -> L19
        r7.zza(r1);     // Catch: Throwable -> L19
        r7.zzi(r6);     // Catch: Throwable -> L19
        r7.zzh(false);     // Catch: Throwable -> L19
        r5.zzb(r7.zzn());     // Catch: Throwable -> L19
        goto L17
    L10:
        zzfgg.zzf(this.zze).zzdB(r1);     // Catch: Throwable -> L19
        zzfgg.zzd(this.zze, this.zzd).zze().zzb().zzc().zzh();     // Catch: Throwable -> L19
    L19:
        th = move-exception;
        throw th;
    L5:
        r1 = r0.zzb().zza(r6);
        goto L6
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final /* bridge */ /* synthetic */ void zzb(Object r6) {
        zzfgg r0 = this.zze;
        zzdrh r7 = (zzdrh) r6;
        monitor-enter(r0);
        r7.zzn().zzd(zzfgg.zzf(this.zze));     // Catch: Throwable -> L12
        this.zza.zzb(r7);     // Catch: Throwable -> L12
        zzfgg r1 = this.zze;     // Catch: Throwable -> L12
        Executor r2 = zzfgg.zzh(r1);     // Catch: Throwable -> L12
        final zzffw r3 = zzfgg.zzf(r1);     // Catch: Throwable -> L12
        Objects.requireNonNull(r3);     // Catch: Throwable -> L12
        r2.execute(new zzfgc(r3));     // Catch: Throwable -> L12
        zzfgg.zzf(this.zze).onAdMetadataChanged();     // Catch: Throwable -> L12
        if (((Boolean) zzbgd.zzc.zze()).booleanValue() == false) goto L9;
        zzfmn r4 = this.zzb;     // Catch: Throwable -> L12
        if (r4 == null) goto L9;
        r4.zzh(r7.zzp().zzb);     // Catch: Throwable -> L12
        r4.zzf(r7.zzl().zzg());     // Catch: Throwable -> L12
        zzfmc r8 = this.zzc;     // Catch: Throwable -> L12
        r8.zzh(true);     // Catch: Throwable -> L12
        r4.zza(r8);     // Catch: Throwable -> L12
        r4.zzi();     // Catch: Throwable -> L12
    L10:
        monitor-exit(r0);     // Catch: Throwable -> L12
        return;
    L9:
        zzfmq r5 = zzfgg.zzg(this.zze);     // Catch: Throwable -> L12
        zzfmc r9 = this.zzc;     // Catch: Throwable -> L12
        r9.zzb(r7.zzp().zzb);     // Catch: Throwable -> L12
        r9.zze(r7.zzl().zzg());     // Catch: Throwable -> L12
        r9.zzh(true);     // Catch: Throwable -> L12
        r5.zzb(r9.zzn());     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        throw th;
    }
}
