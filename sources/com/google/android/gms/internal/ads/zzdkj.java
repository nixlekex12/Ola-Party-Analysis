package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdkj implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;
    private final zzhlg zzc;
    private final zzhlg zzd;
    private final zzhlg zze;
    private final zzhlg zzf;

    public zzdkj(zzhlg r1, zzhlg r2, zzhlg r3, zzhlg r4, zzhlg r5, zzhlg r6) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
        this.zzf = r6;
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzcjd r0 = (zzcjd) this.zza.zzb();
        zzcyt r1 = ((zzczd) this.zzb).zza();
        zzdfc r2 = ((zzdfw) this.zzc).zza();
        zzdjy r3 = ((zzdka) this.zzd).zza();
        zzdca r4 = ((zzcse) this.zze).zza();
        zzelf r5 = (zzelf) this.zzf.zzb();
        zzctf r6 = r0.zze();
        r6.zzi(r1.zzj());
        r6.zzf(r2);
        r6.zzd(r3);
        r6.zze(new zzenl(null));
        r6.zzg(new zzcuh(r4, null));
        r6.zzc(new zzcsc(null));
        zzbeg r7 = zzbep.zzdD;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r7)).booleanValue() == false) goto L5;
        r6.zzj(zzelo.zzb(r5));
    L5:
        zzcus r8 = r6.zzk().zzc();
        zzhkx.zzb(r8);
        return r8;
    }
}
