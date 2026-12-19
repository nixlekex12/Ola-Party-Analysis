package com.google.android.gms.internal.consent_sdk;

import android.app.Application;
import android.os.Handler;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class zzv implements zzdn {
    private final zzdr zza;
    private final zzdr zzb;
    private final zzdr zzc;
    private final zzdr zzd;
    private final zzdr zze;
    private final zzdr zzf;
    private final zzdr zzg;
    private final zzdr zzh;
    private final zzdr zzi;

    public zzv(zzdr r1, zzdr r2, zzdr r3, zzdr r4, zzdr r5, zzdr r6, zzdr r7, zzdr r8, zzdr r9) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
        this.zzf = r6;
        this.zzg = r7;
        this.zzh = r8;
        this.zzi = r9;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzdr
    public final /* bridge */ /* synthetic */ Object zza() {
        return zzb();
    }

    public final zzu zzb() {
        Application r2 = (Application) this.zza.zza();
        zzab r3 = (zzab) this.zzb.zza();
        Handler r4 = zzcr.zza;
        zzdp.zza(r4);
        Executor r5 = zzcr.zzb;
        zzdp.zza(r5);
        return new zzu(r2, r3, r4, r5, (zzap) this.zze.zza(), (zzbn) this.zzf.zza(), ((zzo) this.zzg).zzb(), ((zzaa) this.zzh).zzb(), (zze) this.zzi.zza());
    }
}
