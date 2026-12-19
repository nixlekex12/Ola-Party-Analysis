package com.google.android.gms.internal.ads;

import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
final class zzfde implements zzgfp {
    final /* synthetic */ zzepr zza;
    final /* synthetic */ zzfmn zzb;
    final /* synthetic */ zzfmc zzc;
    final /* synthetic */ zzctg zzd;
    final /* synthetic */ zzfdf zze;

    zzfde(zzfdf r1, zzepr r2, zzfmn r3, zzfmc r4, zzctg r5) {
        this.zza = r2;
        this.zzb = r3;
        this.zzc = r4;
        this.zzd = r5;
        this.zze = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final void zza(Throwable r6) {
        final com.google.android.gms.ads.internal.client.zze r0 = this.zzd.zzd().zza(r6);
        zzfdf r1 = this.zze;
        monitor-enter(r1);
        zzfdf.zzl(this.zze, null);     // Catch: Throwable -> L15
        this.zzd.zzf().zzdB(r0);     // Catch: Throwable -> L15
        zzbeg r2 = zzbep.zzik;     // Catch: Throwable -> L15
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r2)).booleanValue() == false) goto L7;
        zzfdf.zzk(this.zze).execute(new zzfdc(this, r0));     // Catch: Throwable -> L15
    L7:
        zzfdf r3 = this.zze;     // Catch: Throwable -> L15
        zzfdf.zze(r3).zzd(zzfdf.zzf(r3).zzc());     // Catch: Throwable -> L15
        zzfil.zzb(r0.zza, r6, "BannerAdLoader.onFailure");     // Catch: Throwable -> L15
        this.zza.zza();     // Catch: Throwable -> L15
        if (((Boolean) zzbgd.zzc.zze()).booleanValue() == false) goto L12;
        zzfmn r4 = this.zzb;     // Catch: Throwable -> L15
        if (r4 == null) goto L12;
        r4.zzc(r0);     // Catch: Throwable -> L15
        zzfmc r5 = this.zzc;     // Catch: Throwable -> L15
        r5.zzi(r6);     // Catch: Throwable -> L15
        r5.zzh(false);     // Catch: Throwable -> L15
        r4.zza(r5);     // Catch: Throwable -> L15
        r4.zzi();     // Catch: Throwable -> L15
    L13:
        monitor-exit(r1);     // Catch: Throwable -> L15
        return;
    L12:
        zzfmq r7 = zzfdf.zzj(this.zze);     // Catch: Throwable -> L15
        zzfmc r8 = this.zzc;     // Catch: Throwable -> L15
        r8.zza(r0);     // Catch: Throwable -> L15
        r8.zzi(r6);     // Catch: Throwable -> L15
        r8.zzh(false);     // Catch: Throwable -> L15
        r7.zzb(r8.zzn());     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final /* bridge */ /* synthetic */ void zzb(Object r6) {
        zzcsf r7 = (zzcsf) r6;
        zzfdf r0 = this.zze;
        monitor-enter(r0);
        zzfdf.zzl(this.zze, null);     // Catch: Throwable -> L26
        zzfdf.zzc(this.zze).removeAllViews();     // Catch: Throwable -> L26
        if (r7.zzc() == null) goto L12;
        ViewParent r1 = r7.zzc().getParent();     // Catch: Throwable -> L26
        if ((r1 instanceof ViewGroup) == false) goto L12;
        String r2 = "";
        if (r7.zzl() == null) goto L11;
        r2 = r7.zzl().zzg();     // Catch: Throwable -> L26
    L11:
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Banner view provided from " + r2 + " already has a parent view. Removing its old parent.");     // Catch: Throwable -> L26
        ((ViewGroup) r1).removeView(r7.zzc());     // Catch: Throwable -> L26
    L12:
        zzbeg r3 = zzbep.zzik;     // Catch: Throwable -> L26
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r3)).booleanValue() == false) goto L15;
        zzddq r4 = r7.zzn();     // Catch: Throwable -> L26
        r4.zza(zzfdf.zzg(this.zze));     // Catch: Throwable -> L26
        r4.zzc(zzfdf.zzh(this.zze));     // Catch: Throwable -> L26
    L15:
        zzfdf.zzc(this.zze).addView(r7.zzc());     // Catch: Throwable -> L26
        this.zza.zzb(r7);     // Catch: Throwable -> L26
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r3)).booleanValue() == false) goto L18;
        zzfdf r5 = this.zze;     // Catch: Throwable -> L26
        Executor r8 = zzfdf.zzk(r5);     // Catch: Throwable -> L26
        final zzepc r9 = zzfdf.zzg(r5);     // Catch: Throwable -> L26
        Objects.requireNonNull(r9);     // Catch: Throwable -> L26
        r8.execute(new zzfdd(r9));     // Catch: Throwable -> L26
    L18:
        zzfdf.zze(this.zze).zzd(r7.zza());     // Catch: Throwable -> L26
        if (((Boolean) zzbgd.zzc.zze()).booleanValue() == false) goto L23;
        zzfmn r10 = this.zzb;     // Catch: Throwable -> L26
        if (r10 == null) goto L23;
        r10.zzh(r7.zzp().zzb);     // Catch: Throwable -> L26
        r10.zzf(r7.zzl().zzg());     // Catch: Throwable -> L26
        zzfmc r11 = this.zzc;     // Catch: Throwable -> L26
        r11.zzh(true);     // Catch: Throwable -> L26
        r10.zza(r11);     // Catch: Throwable -> L26
        r10.zzi();     // Catch: Throwable -> L26
    L24:
        monitor-exit(r0);     // Catch: Throwable -> L26
        return;
    L23:
        zzfmq r12 = zzfdf.zzj(this.zze);     // Catch: Throwable -> L26
        zzfmc r13 = this.zzc;     // Catch: Throwable -> L26
        r13.zzb(r7.zzp().zzb);     // Catch: Throwable -> L26
        r13.zze(r7.zzl().zzg());     // Catch: Throwable -> L26
        r13.zzh(true);     // Catch: Throwable -> L26
        r12.zzb(r13.zzn());     // Catch: Throwable -> L26
    L26:
        th = move-exception;
        throw th;
    }
}
