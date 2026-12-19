package com.google.android.gms.internal.ads;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcvk implements com.google.android.gms.ads.internal.overlay.zzp {
    private final zzdas zza;
    private final AtomicBoolean zzb;
    private final AtomicBoolean zzc;

    public zzcvk(zzdas r3) {
        this.zzb = new AtomicBoolean(false);
        this.zzc = new AtomicBoolean(false);
        this.zza = r3;
    }

    private final void zzh() {
        if (this.zzc.get() == true) goto L6;
        this.zzc.set(true);
        this.zza.zza();
        return;
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzp
    public final void zzdH() {
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzp
    public final void zzdk() {
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzp
    public final void zzdq() {
        zzh();
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzp
    public final void zzdr() {
        this.zza.zzc();
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzp
    public final void zzdt() {
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzp
    public final void zzdu(int r2) {
        this.zzb.set(true);
        zzh();
    }

    public final boolean zzg() {
        return this.zzb.get();
    }
}
