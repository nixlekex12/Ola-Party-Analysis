package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzcne implements com.google.android.gms.ads.nonagon.signalgeneration.zzq {
    private final zzcla zza;
    private zzcyv zzb;
    private com.google.android.gms.ads.nonagon.signalgeneration.zzao zzc;

    /* synthetic */ zzcne(zzcla r1, zzcnd r2) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.ads.nonagon.signalgeneration.zzq
    public final /* synthetic */ com.google.android.gms.ads.nonagon.signalgeneration.zzq zza(zzcyv r1) {
        this.zzb = r1;
        return this;
    }

    @Override // com.google.android.gms.ads.nonagon.signalgeneration.zzq
    public final /* synthetic */ com.google.android.gms.ads.nonagon.signalgeneration.zzq zzb(com.google.android.gms.ads.nonagon.signalgeneration.zzao r1) {
        this.zzc = r1;
        return this;
    }

    @Override // com.google.android.gms.ads.nonagon.signalgeneration.zzq
    public final com.google.android.gms.ads.nonagon.signalgeneration.zzr zzc() {
        zzhkx.zzc(this.zzb, zzcyv.class);
        zzhkx.zzc(this.zzc, com.google.android.gms.ads.nonagon.signalgeneration.zzao.class);
        com.google.android.gms.ads.nonagon.signalgeneration.zzao r4 = this.zzc;
        zzcvz r5 = new zzcvz();
        zzcxy r6 = new zzcxy();
        zzdvq r7 = new zzdvq();
        zzcyv r8 = this.zzb;
        return new zzcng(this.zza, r4, r5, r6, r7, r8, null, null, null);
    }
}
