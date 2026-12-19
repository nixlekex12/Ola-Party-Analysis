package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.ads.formats.AdManagerAdViewOptions;
import com.google.android.gms.ads.formats.PublisherAdViewOptions;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class zzeof extends com.google.android.gms.ads.internal.client.zzbp {

    @VisibleForTesting
    final zzfhm zza;

    @VisibleForTesting
    final zzdmc zzb;
    private final Context zzc;
    private final zzcjd zzd;
    private com.google.android.gms.ads.internal.client.zzbh zze;

    public zzeof(zzcjd r3, Context r4, String r5) {
        zzfhm r0 = new zzfhm();
        this.zza = r0;
        this.zzb = new zzdmc();
        this.zzd = r3;
        r0.zzt(r5);
        this.zzc = r4;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbq
    public final com.google.android.gms.ads.internal.client.zzbn zze() {
        zzdme r5 = this.zzb.zzg();
        ArrayList r0 = r5.zzi();
        this.zza.zzE(r0);
        ArrayList r1 = r5.zzh();
        this.zza.zzF(r1);
        zzfhm r2 = this.zza;
        if (r2.zzh() != null) goto L6;
        r2.zzs(com.google.android.gms.ads.internal.client.zzq.zzc());
    L6:
        return new zzeog(this.zzc, this.zzd, this.zza, r5, this.zze);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbq
    public final void zzf(zzbit r2) {
        this.zzb.zza(r2);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbq
    public final void zzg(zzbiw r2) {
        this.zzb.zzb(r2);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbq
    public final void zzh(String r2, zzbjc r3, @Nullable zzbiz r4) {
        this.zzb.zzc(r2, r3, r4);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbq
    public final void zzi(zzboi r2) {
        this.zzb.zzd(r2);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbq
    public final void zzj(zzbjg r2, com.google.android.gms.ads.internal.client.zzq r3) {
        this.zzb.zze(r2);
        this.zza.zzs(r3);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbq
    public final void zzk(zzbjj r2) {
        this.zzb.zzf(r2);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbq
    public final void zzl(com.google.android.gms.ads.internal.client.zzbh r1) {
        this.zze = r1;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbq
    public final void zzm(AdManagerAdViewOptions r2) {
        this.zza.zzr(r2);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbq
    public final void zzn(zzbnz r2) {
        this.zza.zzw(r2);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbq
    public final void zzo(zzbhk r2) {
        this.zza.zzD(r2);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbq
    public final void zzp(PublisherAdViewOptions r2) {
        this.zza.zzG(r2);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbq
    public final void zzq(com.google.android.gms.ads.internal.client.zzcf r2) {
        this.zza.zzU(r2);
    }
}
