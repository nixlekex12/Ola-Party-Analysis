package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.view.ViewGroup;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzekx extends zzeku {
    private final zzcjd zza;
    private final zzcyt zzb;
    private final zzenl zzc;
    private final zzdfc zzd;
    private final zzdjy zze;
    private final zzdca zzf;
    private final ViewGroup zzg;
    private final zzdeh zzh;
    private final zzelf zzi;
    private final zzehq zzj;

    public zzekx(zzcjd r1, zzcyt r2, zzenl r3, zzdfc r4, zzdjy r5, zzdca r6, @Nullable ViewGroup r7, @Nullable zzdeh r8, zzelf r9, zzehq r10) {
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

    @Override // com.google.android.gms.internal.ads.zzeku
    protected final com.google.common.util.concurrent.m zzc(zzfho r2, Bundle r3, zzfgt r4, zzfhf r5) {
        zzcyt r0 = this.zzb;
        r0.zzi(r2);
        r0.zzf(r3);
        r0.zzg(new zzcyn(r5, r4, this.zzi));
        zzbeg r6 = zzbep.zzdA;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r6)).booleanValue() == false) goto L5;
        this.zzb.zzd(this.zzj);
    L5:
        zzcjd r7 = this.zza;
        zzcyt r8 = this.zzb;
        zzctf r9 = r7.zze();
        r9.zzi(r8.zzj());
        r9.zzf(this.zzd);
        r9.zze(this.zzc);
        r9.zzd(this.zze);
        r9.zzg(new zzcuh(this.zzf, this.zzh));
        r9.zzc(new zzcsc(this.zzg));
        zzcvx r10 = r9.zzk().zzd();
        return r10.zzi(r10.zzj());
    }
}
