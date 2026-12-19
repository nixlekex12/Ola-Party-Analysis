package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdtc implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;
    private final zzhlg zzc;
    private final zzhlg zzd;
    private final zzhlg zze;

    public zzdtc(zzhlg r1, zzhlg r2, zzhlg r3, zzhlg r4, zzhlg r5) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        Context r0 = ((zzcjj) this.zza).zza();
        final String r1 = ((zzdzv) this.zzb).zza();
        VersionInfoParcel r2 = ((zzcjv) this.zzc).zza();
        final zzbdv.zza.EnumC0351zza r3 = (zzbdv.zza.EnumC0351zza) this.zzd.zzb();
        final String r4 = (String) this.zze.zzb();
        zzbdm r5 = new zzbdm(new zzbdu(r0));
        zzbdv.zzar.zza r6 = zzbdv.zzar.zzd();
        r6.zzg(r2.buddyApkVersion);
        r6.zzi(r2.clientJarVersion);
        if (true == r2.isClientJar) goto L5;
        int r7 = 2;
    L6:
        r6.zzh(r7);
        final zzbdv.zzar r8 = r6.zzbn();
        r5.zzc(new zzdtb(r3, r1, r8, r4));
        return r5;
    L5:
        r7 = 0;
        goto L6
    }
}
