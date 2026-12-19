package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
final class zzchk implements com.google.android.gms.ads.internal.overlay.zzp {
    private final zzchd zza;

    @Nullable
    private final com.google.android.gms.ads.internal.overlay.zzp zzb;

    public zzchk(zzchd r1, @Nullable com.google.android.gms.ads.internal.overlay.zzp r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzp
    public final void zzdH() {
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzp
    public final void zzdk() {
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzp
    public final void zzdq() {
        com.google.android.gms.ads.internal.overlay.zzp r0 = this.zzb;
        if (r0 == null) goto L6;
        r0.zzdq();
        return;
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzp
    public final void zzdr() {
        com.google.android.gms.ads.internal.overlay.zzp r0 = this.zzb;
        if (r0 == null) goto L5;
        r0.zzdr();
    L5:
        this.zza.zzaa();
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzp
    public final void zzdt() {
        com.google.android.gms.ads.internal.overlay.zzp r0 = this.zzb;
        if (r0 == null) goto L6;
        r0.zzdt();
        return;
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzp
    public final void zzdu(int r2) {
        com.google.android.gms.ads.internal.overlay.zzp r0 = this.zzb;
        if (r0 == null) goto L5;
        r0.zzdu(r2);
    L5:
        this.zza.zzY();
    }
}
