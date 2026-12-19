package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdsd {
    private final zzchq zza;
    private final Context zzb;
    private final zzaxd zzc;
    private final zzbfs zzd;
    private final VersionInfoParcel zze;
    private final com.google.android.gms.ads.internal.zza zzf;
    private final zzbdm zzg;
    private final zzdca zzh;
    private final zzegk zzi;
    private final zzfhs zzj;

    public zzdsd(zzchq r1, Context r2, zzaxd r3, zzbfs r4, VersionInfoParcel r5, com.google.android.gms.ads.internal.zza r6, zzbdm r7, zzdca r8, zzegk r9, zzfhs r10) {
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
    }

    static /* bridge */ /* synthetic */ zzdca zzb(zzdsd r0) {
        return r0.zzh;
    }

    public final zzchd zza(com.google.android.gms.ads.internal.client.zzq r18, zzfgt r19, zzfgw r20) throws zzchp {
        zzcix r2 = zzcix.zzc(r18);
        String r3 = r18.zza;
        zzdrs r10 = new zzdrs(this);
        zzegk r15 = this.zzi;
        zzfhs r14 = this.zzj;
        com.google.android.gms.ads.internal.zza r11 = this.zzf;
        zzbdm r12 = this.zzg;
        zzaxd r6 = this.zzc;
        zzbfs r7 = this.zzd;
        VersionInfoParcel r8 = this.zze;
        return zzchq.zza(this.zzb, r2, r3, false, false, r6, r7, r8, null, r10, r11, r12, r19, r20, r15, r14);
    }
}
