package com.google.android.gms.internal.ads;

import androidx.annotation.NonNull;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfcr implements zzczo, zzdbk, zzfeh, com.google.android.gms.ads.internal.overlay.zzp, zzdbw, zzdab, zzdhi {
    private final zzfiy zza;
    private final AtomicReference zzb;
    private final AtomicReference zzc;
    private final AtomicReference zzd;
    private final AtomicReference zze;
    private final AtomicReference zzf;
    private final AtomicReference zzg;
    private zzfcr zzh;

    public zzfcr(zzfiy r2) {
        this.zzb = new AtomicReference();
        this.zzc = new AtomicReference();
        this.zzd = new AtomicReference();
        this.zze = new AtomicReference();
        this.zzf = new AtomicReference();
        this.zzg = new AtomicReference();
        this.zzh = null;
        this.zza = r2;
    }

    public static zzfcr zzi(zzfcr r2) {
        zzfcr r0 = new zzfcr(r2.zza);
        r0.zzh = r2;
        return r0;
    }

    @Override // com.google.android.gms.internal.ads.zzczo
    public final void zzdB(final com.google.android.gms.ads.internal.client.zze r3) {
        zzfcr r0 = this.zzh;
        if (r0 == null) goto L6;
        r0.zzdB(r3);
        return;
    L6:
        zzfdy.zza(this.zzb, new zzfcm(r3));
        zzfdy.zza(this.zzb, new zzfcn(r3));
    }

    @Override // com.google.android.gms.internal.ads.zzdhi
    public final void zzdG() {
        zzfcr r0 = this.zzh;
        if (r0 == null) goto L6;
        r0.zzdG();
        return;
    L6:
        zzfdy.zza(this.zzd, new zzfci());
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzp
    public final void zzdH() {
    }

    @Override // com.google.android.gms.internal.ads.zzdhi
    public final void zzdf() {
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzp
    public final void zzdk() {
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzp
    public final void zzdq() {
        zzfcr r0 = this.zzh;
        if (r0 == null) goto L6;
        r0.zzdq();
        return;
    L6:
        zzfdy.zza(this.zzf, new zzfcf());
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzp
    public final void zzdr() {
        zzfcr r0 = this.zzh;
        if (r0 == null) goto L6;
        r0.zzdr();
        return;
    L6:
        zzfdy.zza(this.zzf, new zzfcq());
        zzfdy.zza(this.zzd, new zzfcd());
        zzfdy.zza(this.zzd, new zzfce());
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzp
    public final void zzdt() {
        zzfcr r0 = this.zzh;
        if (r0 == null) goto L6;
        r0.zzdt();
        return;
    L6:
        zzfdy.zza(this.zzf, new zzfcp());
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzp
    public final void zzdu(final int r3) {
        zzfcr r0 = this.zzh;
        if (r0 == null) goto L6;
        r0.zzdu(r3);
        return;
    L6:
        zzfdy.zza(this.zzf, new zzfcl(r3));
    }

    @Override // com.google.android.gms.internal.ads.zzdbk
    public final void zzg() {
        zzfcr r0 = this.zzh;
        if (r0 == null) goto L6;
        r0.zzg();
        return;
    L6:
        zzfdy.zza(this.zze, new zzfco());
    }

    @Override // com.google.android.gms.internal.ads.zzdbw
    public final void zzh(@NonNull final com.google.android.gms.ads.internal.client.zzs r3) {
        zzfcr r0 = this.zzh;
        if (r0 == null) goto L6;
        r0.zzh(r3);
        return;
    L6:
        zzfdy.zza(this.zzg, new zzfcc(r3));
    }

    public final void zzj() {
        zzfcr r0 = this.zzh;
        if (r0 == null) goto L6;
        r0.zzj();
        return;
    L6:
        this.zza.zza();
        zzfdy.zza(this.zzc, new zzfcj());
        zzfdy.zza(this.zzd, new zzfck());
    }

    public final void zzk(final zzbcg r3) {
        zzfcr r0 = this.zzh;
        if (r0 == null) goto L6;
        r0.zzk(r3);
        return;
    L6:
        zzfdy.zza(this.zzb, new zzfch(r3));
    }

    @Override // com.google.android.gms.internal.ads.zzfeh
    public final void zzl(zzfeh r1) {
        this.zzh = (zzfcr) r1;
    }

    public final void zzm(com.google.android.gms.ads.internal.overlay.zzp r2) {
        this.zzf.set(r2);
    }

    public final void zzn(com.google.android.gms.ads.internal.client.zzdg r2) {
        this.zzg.set(r2);
    }

    public final void zzo(zzbcj r2) {
        this.zzb.set(r2);
    }

    public final void zzp(zzbcn r2) {
        this.zzd.set(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzdab
    public final void zzq(final com.google.android.gms.ads.internal.client.zze r3) {
        zzfcr r0 = this.zzh;
        if (r0 == null) goto L6;
        r0.zzq(r3);
        return;
    L6:
        zzfdy.zza(this.zzd, new zzfcg(r3));
    }
}
