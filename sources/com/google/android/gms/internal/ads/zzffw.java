package com.google.android.gms.internal.ads;

import androidx.annotation.NonNull;
import com.google.android.gms.ads.rewarded.OnAdMetadataChangedListener;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class zzffw implements OnAdMetadataChangedListener, zzdaz, zzczo, zzczl, zzdab, zzdbw, zzfeh, zzdhi {
    private final zzfiy zza;
    private final AtomicReference zzb;
    private final AtomicReference zzc;
    private final AtomicReference zzd;
    private final AtomicReference zze;
    private final AtomicReference zzf;
    private final AtomicReference zzg;
    private final AtomicReference zzh;

    public zzffw(zzfiy r2) {
        this.zzb = new AtomicReference();
        this.zzc = new AtomicReference();
        this.zzd = new AtomicReference();
        this.zze = new AtomicReference();
        this.zzf = new AtomicReference();
        this.zzg = new AtomicReference();
        this.zzh = new AtomicReference();
        this.zza = r2;
    }

    @Override // com.google.android.gms.ads.rewarded.OnAdMetadataChangedListener
    public final void onAdMetadataChanged() {
        zzfdx r0 = new zzffk();
        zzfdy.zza(this.zzb, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzczl
    public final void zza() {
        this.zza.zza();
        zzfdx r0 = new zzffs();
        zzfdy.zza(this.zzd, r0);
        zzfdx r1 = new zzfft();
        zzfdy.zza(this.zze, r1);
    }

    @Override // com.google.android.gms.internal.ads.zzczl
    public final void zzb() {
        zzfdx r0 = new zzffu();
        zzfdy.zza(this.zze, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzczl
    public final void zzc() {
        zzfdx r0 = new zzffe();
        zzfdy.zza(this.zzd, r0);
        zzfdx r1 = new zzfff();
        zzfdy.zza(this.zze, r1);
        zzfdx r2 = new zzffg();
        zzfdy.zza(this.zzd, r2);
    }

    @Override // com.google.android.gms.internal.ads.zzczo
    public final void zzdB(final com.google.android.gms.ads.internal.client.zze r3) {
        final int r0 = r3.zza;
        zzfdx r1 = new zzffp(r3);
        zzfdy.zza(this.zzc, r1);
        zzfdx r4 = new zzffq(r0);
        zzfdy.zza(this.zzc, r4);
        zzfdx r5 = new zzffr(r0);
        zzfdy.zza(this.zze, r5);
    }

    @Override // com.google.android.gms.internal.ads.zzdhi
    public final void zzdG() {
        zzfdx r0 = new zzffl();
        zzfdy.zza(this.zzd, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzdhi
    public final void zzdf() {
    }

    @Override // com.google.android.gms.internal.ads.zzczl
    public final void zzds(final zzbyh r3, final String r4, final String r5) {
        zzfdx r0 = new zzffv(r3);
        zzfdy.zza(this.zzd, r0);
        zzfdx r1 = new zzffb(r3, r4, r5);
        zzfdy.zza(this.zzf, r1);
        zzfdx r2 = new zzffc(r3);
        zzfdy.zza(this.zze, r2);
        zzfdx r6 = new zzffd(r3, r4, r5);
        zzfdy.zza(this.zzg, r6);
    }

    @Override // com.google.android.gms.internal.ads.zzczl
    public final void zze() {
        zzfdx r0 = new zzffo();
        zzfdy.zza(this.zze, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzczl
    public final void zzf() {
        zzfdx r0 = new zzffa();
        zzfdy.zza(this.zze, r0);
    }

    public final void zzg(OnAdMetadataChangedListener r2) {
        this.zzb.set(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzdbw
    public final void zzh(@NonNull final com.google.android.gms.ads.internal.client.zzs r2) {
        zzfdx r0 = new zzffh(r2);
        zzfdy.zza(this.zzh, r0);
    }

    public final void zzi(com.google.android.gms.ads.internal.client.zzdg r2) {
        this.zzh.set(r2);
    }

    public final void zzj(zzbzd r2) {
        this.zzd.set(r2);
    }

    public final void zzk(zzbzh r2) {
        this.zzc.set(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzfeh
    public final void zzl(zzfeh r1) {
        throw null;
    }

    @Deprecated
    public final void zzm(zzbyn r2) {
        this.zze.set(r2);
    }

    @Deprecated
    public final void zzn(zzbyi r2) {
        this.zzg.set(r2);
    }

    public final void zzo(zzbzi r2) {
        this.zzf.set(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzdab
    public final void zzq(final com.google.android.gms.ads.internal.client.zze r3) {
        zzfdx r0 = new zzffm(r3);
        zzfdy.zza(this.zzd, r0);
        zzfdx r1 = new zzffn(r3);
        zzfdy.zza(this.zzd, r1);
    }

    @Override // com.google.android.gms.internal.ads.zzdaz
    public final void zzs() {
        zzfdx r0 = new zzffi();
        zzfdy.zza(this.zzc, r0);
        zzfdx r1 = new zzffj();
        zzfdy.zza(this.zze, r1);
    }
}
