package com.google.android.gms.internal.ads;

import android.os.Bundle;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzelb extends zzeku {
    private final zzcjd zza;
    private final zzcyt zzb;
    private final zzdfc zzc;
    private final zzelf zzd;

    @Nullable
    private final zzfhg zze;
    private final zzehq zzf;

    public zzelb(zzcjd r1, zzcyt r2, zzdfc r3, @Nullable zzfhg r4, zzelf r5, zzehq r6) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zze = r4;
        this.zzd = r5;
        this.zzf = r6;
    }

    @Override // com.google.android.gms.internal.ads.zzeku
    protected final com.google.common.util.concurrent.m zzc(zzfho r2, Bundle r3, zzfgt r4, zzfhf r5) {
        zzcyt r0 = this.zzb;
        r0.zzi(r2);
        r0.zzf(r3);
        r0.zzg(new zzcyn(r5, r4, this.zzd));
        zzbeg r6 = zzbep.zzdz;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r6)).booleanValue() == false) goto L7;
        zzfhg r7 = this.zze;
        if (r7 == null) goto L7;
        this.zzb.zzh(r7);
    L7:
        zzbeg r8 = zzbep.zzdA;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r8)).booleanValue() == false) goto L10;
        this.zzb.zzd(this.zzf);
    L10:
        zzcjd r9 = this.zza;
        zzcyt r10 = this.zzb;
        zzdrl r11 = r9.zzi();
        r11.zzd(r10.zzj());
        r11.zzc(this.zzc);
        zzcvx r12 = r11.zze().zzb();
        return r12.zzi(r12.zzj());
    }
}
