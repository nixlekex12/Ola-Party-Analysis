package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.common.util.Clock;

/* JADX INFO: loaded from: classes3.dex */
final class zzcap extends zzcav {
    private final Clock zzb;
    private final zzcap zzc;
    private final zzhky zzd;
    private final zzhky zze;
    private final zzhky zzf;
    private final zzhky zzg;
    private final zzhky zzh;
    private final zzhky zzi;
    private final zzhky zzj;
    private final zzhky zzk;

    /* synthetic */ zzcap(Context r1, Clock r2, com.google.android.gms.ads.internal.util.zzg r3, zzcau r4, zzcao r5) {
        this.zzc = this;
        this.zzb = r2;
        zzhkp r6 = zzhkq.zza(r1);
        this.zzd = r6;
        zzhkp r7 = zzhkq.zza(r3);
        this.zze = r7;
        this.zzf = zzhko.zzc(new zzcah(r6, r7));
        zzhkp r8 = zzhkq.zza(r2);
        this.zzg = r8;
        zzhkp r9 = zzhkq.zza(r4);
        this.zzh = r9;
        zzhky r10 = zzhko.zzc(new zzcaj(r8, r7, r9));
        this.zzi = r10;
        zzcal r11 = new zzcal(r8, r10);
        this.zzj = r11;
        this.zzk = zzhko.zzc(new zzcba(r6, r11));
    }

    @Override // com.google.android.gms.internal.ads.zzcav
    final zzcag zza() {
        return (zzcag) this.zzf.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzcav
    final zzcak zzb() {
        zzcai r0 = (zzcai) this.zzi.zzb();
        return new zzcak(this.zzb, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzcav
    final zzcaz zzc() {
        return (zzcaz) this.zzk.zzb();
    }
}
