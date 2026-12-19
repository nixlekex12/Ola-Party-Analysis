package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzcku implements zzezl {
    private final zzcla zza;
    private zzeza zzb;

    /* synthetic */ zzcku(zzcla r1, zzckt r2) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzezl
    public final /* synthetic */ zzezl zza(zzeza r1) {
        this.zzb = r1;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzezl
    public final zzezm zzb() {
        zzhkx.zzc(this.zzb, zzeza.class);
        return new zzckw(this.zza, this.zzb, null);
    }
}
