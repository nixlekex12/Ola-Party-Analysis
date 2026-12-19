package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.admanager.AppEventListener;
import com.google.android.gms.ads.rewarded.OnAdMetadataChangedListener;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdds implements AppEventListener, OnAdMetadataChangedListener, zzczl, com.google.android.gms.ads.internal.client.zza, zzdbw, zzdaf, zzdbk, com.google.android.gms.ads.internal.overlay.zzp, zzdab, zzdhi {
    private final zzddq zza;

    @Nullable
    private zzepc zzb;

    @Nullable
    private zzepg zzc;

    @Nullable
    private zzfcr zzd;

    @Nullable
    private zzffw zze;

    public zzdds() {
        this.zza = new zzddq(this, null);
    }

    static /* bridge */ /* synthetic */ void zzj(zzdds r0, zzepc r1) {
        r0.zzb = r1;
    }

    static /* bridge */ /* synthetic */ void zzk(zzdds r0, zzfcr r1) {
        r0.zzd = r1;
    }

    static /* bridge */ /* synthetic */ void zzl(zzdds r0, zzepg r1) {
        r0.zzc = r1;
    }

    static /* bridge */ /* synthetic */ void zzm(zzdds r0, zzffw r1) {
        r0.zze = r1;
    }

    private static void zzn(Object r0, zzddr r1) {
        if (r0 == null) goto L5;
        r1.zza(r0);
        return;
    }

    @Override // com.google.android.gms.ads.internal.client.zza
    public final void onAdClicked() {
        zzn(this.zzb, new zzdci());
        zzn(this.zzc, new zzdcj());
    }

    @Override // com.google.android.gms.ads.rewarded.OnAdMetadataChangedListener
    public final void onAdMetadataChanged() {
        zzn(this.zze, new zzdco());
    }

    @Override // com.google.android.gms.ads.admanager.AppEventListener
    public final void onAppEvent(final String r3, final String r4) {
        zzn(this.zzb, new zzdcu(r3, r4));
    }

    @Override // com.google.android.gms.internal.ads.zzczl
    public final void zza() {
        zzn(this.zzb, new zzddn());
        zzn(this.zze, new zzddo());
    }

    @Override // com.google.android.gms.internal.ads.zzczl
    public final void zzb() {
        zzn(this.zzb, new zzddg());
        zzn(this.zze, new zzddh());
    }

    @Override // com.google.android.gms.internal.ads.zzczl
    public final void zzc() {
        zzn(this.zzb, new zzdcp());
        zzn(this.zze, new zzdcq());
    }

    @Override // com.google.android.gms.internal.ads.zzdhi
    public final void zzdG() {
        zzn(this.zzb, new zzddd());
        zzn(this.zzc, new zzddi());
        zzn(this.zze, new zzddj());
        zzn(this.zzd, new zzddk());
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzp
    public final void zzdH() {
        zzn(this.zzd, new zzddb());
    }

    @Override // com.google.android.gms.internal.ads.zzdhi
    public final void zzdf() {
        zzn(this.zzb, new zzdcv());
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzp
    public final void zzdk() {
        zzn(this.zzd, new zzdcn());
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzp
    public final void zzdq() {
        zzn(this.zzd, new zzdda());
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzp
    public final void zzdr() {
        zzn(this.zzd, new zzdcw());
    }

    @Override // com.google.android.gms.internal.ads.zzczl
    public final void zzds(final zzbyh r3, final String r4, final String r5) {
        zzn(this.zzb, new zzdcr(r3, r4, r5));
        zzn(this.zze, new zzdct(r3, r4, r5));
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzp
    public final void zzdt() {
        zzn(this.zzd, new zzddc());
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzp
    public final void zzdu(final int r3) {
        zzn(this.zzd, new zzdde(r3));
    }

    @Override // com.google.android.gms.internal.ads.zzczl
    public final void zze() {
        zzn(this.zzb, new zzdch());
        zzn(this.zze, new zzdcs());
    }

    @Override // com.google.android.gms.internal.ads.zzczl
    public final void zzf() {
        zzn(this.zzb, new zzdck());
        zzn(this.zze, new zzdcl());
    }

    @Override // com.google.android.gms.internal.ads.zzdbk
    public final void zzg() {
        zzn(this.zzd, new zzddf());
    }

    @Override // com.google.android.gms.internal.ads.zzdbw
    public final void zzh(final com.google.android.gms.ads.internal.client.zzs r3) {
        zzn(this.zzb, new zzdcx(r3));
        zzn(this.zze, new zzdcy(r3));
        zzn(this.zzd, new zzdcz(r3));
    }

    public final zzddq zzi() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzdab
    public final void zzq(final com.google.android.gms.ads.internal.client.zze r3) {
        zzn(this.zze, new zzddl(r3));
        zzn(this.zzb, new zzddm(r3));
    }

    @Override // com.google.android.gms.internal.ads.zzdaf
    public final void zzr() {
        zzn(this.zzb, new zzdcm());
    }
}
