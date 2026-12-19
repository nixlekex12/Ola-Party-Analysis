package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcws implements com.google.android.gms.ads.internal.client.zza {
    private final zzcww zza;
    private final zzfho zzb;

    zzcws(zzcww r1, zzfho r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // com.google.android.gms.ads.internal.client.zza
    public final void onAdClicked() {
        zzfho r0 = this.zzb;
        this.zza.zzc(r0.zzf);
    }
}
