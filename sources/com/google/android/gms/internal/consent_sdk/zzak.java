package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: loaded from: classes3.dex */
final class zzak implements zzav {
    private final zzag zza;
    private zzbp zzb;

    /* synthetic */ zzak(zzag r1, zzaj r2) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzav
    public final /* synthetic */ zzav zza(zzbp r1) {
        this.zzb = r1;
        return this;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzav
    public final zzaw zzb() {
        zzdp.zzb(this.zzb, zzbp.class);
        return new zzam(this.zza, this.zzb, null);
    }
}
