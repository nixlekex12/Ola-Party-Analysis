package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzclw {
    private zzcjg zza;
    private zzcnj zzb;
    private zzflx zzc;
    private zzcnv zzd;
    private zzfir zze;

    private zzclw() {
        throw null;
    }

    /* synthetic */ zzclw(zzclv r1) {
    }

    public final zzcjd zza() {
        zzhkx.zzc(this.zza, zzcjg.class);
        zzhkx.zzc(this.zzb, zzcnj.class);
        if (this.zzc != null) goto L6;
        this.zzc = new zzflx();
    L6:
        if (this.zzd != null) goto L9;
        this.zzd = new zzcnv();
    L9:
        if (this.zze != null) goto L12;
        this.zze = new zzfir();
    L12:
        return new zzcla(this.zza, this.zzb, this.zzc, this.zzd, this.zze, null);
    }

    public final zzclw zzb(zzcjg r1) {
        this.zza = r1;
        return this;
    }

    public final zzclw zzc(zzcnj r1) {
        this.zzb = r1;
        return this;
    }
}
