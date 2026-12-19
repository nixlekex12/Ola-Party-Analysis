package com.google.android.gms.internal.ads;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcyq implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;
    private final zzhlg zzc;
    private final zzhlg zzd;
    private final zzhlg zze;
    private final zzhlg zzf;
    private final zzhlg zzg;
    private final zzhlg zzh;
    private final zzhlg zzi;
    private final zzhlg zzj;
    private final zzhlg zzk;
    private final zzhlg zzl;

    public zzcyq(zzhlg r1, zzhlg r2, zzhlg r3, zzhlg r4, zzhlg r5, zzhlg r6, zzhlg r7, zzhlg r8, zzhlg r9, zzhlg r10, zzhlg r11, zzhlg r12) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
        this.zzf = r6;
        this.zzg = r7;
        this.zzh = r8;
        this.zzi = r9;
        this.zzj = r10;
        this.zzk = r11;
        this.zzl = r12;
    }

    public final zzcyp zza() {
        zzflt r2 = (zzflt) this.zza.zzb();
        VersionInfoParcel r3 = ((zzcjv) this.zzb).zza();
        ApplicationInfo r4 = ((zzdzq) this.zzc).zza();
        String r5 = ((zzdzv) this.zzd).zza();
        zzbeg r0 = zzbep.zza;
        return new zzcyp(r2, r3, r4, r5, com.google.android.gms.ads.internal.client.zzba.zza().zza(), (PackageInfo) this.zzf.zzb(), zzhko.zza(zzhla.zza(this.zzg)), ((zzcjh) this.zzh).zza(), (String) this.zzi.zzb(), ((zzeya) this.zzj).zza(), ((zzczc) this.zzk).zza(), (zzdeu) this.zzl.zzb());
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        return zza();
    }
}
