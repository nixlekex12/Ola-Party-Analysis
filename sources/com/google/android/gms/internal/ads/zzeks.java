package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* JADX INFO: loaded from: classes3.dex */
public final class zzeks extends zzeku {
    private final zzcjd zza;
    private final zzdjy zzb;
    private final zzcyt zzc;
    private final zzdfc zzd;
    private final zzelf zze;
    private final zzehq zzf;

    public zzeks(zzcjd r1, zzdjy r2, zzcyt r3, zzdfc r4, zzelf r5, zzehq r6) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
        this.zzf = r6;
    }

    @Override // com.google.android.gms.internal.ads.zzeku
    protected final com.google.common.util.concurrent.m zzc(zzfho r2, Bundle r3, zzfgt r4, zzfhf r5) {
        zzcyt r0 = this.zzc;
        r0.zzi(r2);
        r0.zzf(r3);
        r0.zzg(new zzcyn(r5, r4, this.zze));
        zzbeg r6 = zzbep.zzdA;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r6)).booleanValue() == false) goto L5;
        this.zzc.zzd(this.zzf);
    L5:
        zzcjd r7 = this.zza;
        zzcyt r8 = this.zzc;
        zzdkc r9 = r7.zzh();
        r9.zzf(r8.zzj());
        r9.zze(this.zzd);
        r9.zzd(this.zzb);
        r9.zzc(new zzcsc(null));
        zzcvx r10 = r9.zzg().zza();
        return r10.zzi(r10.zzj());
    }
}
