package com.google.android.gms.ads.nonagon.signalgeneration;

import com.google.android.gms.internal.ads.zzbep;
import com.google.android.gms.internal.ads.zzcci;
import com.google.android.gms.internal.ads.zzcyp;
import com.google.android.gms.internal.ads.zzcyq;
import com.google.android.gms.internal.ads.zzdhx;
import com.google.android.gms.internal.ads.zzfky;
import com.google.android.gms.internal.ads.zzfln;
import com.google.android.gms.internal.ads.zzflt;
import com.google.android.gms.internal.ads.zzgft;
import com.google.android.gms.internal.ads.zzhkp;
import com.google.android.gms.internal.ads.zzhlg;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class zzat implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;
    private final zzhlg zzc;
    private final zzhlg zzd;

    public zzat(zzhlg r1, zzhlg r2, zzhlg r3, zzhlg r4) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzflt r0 = (zzflt) this.zza.zzb();
        zzav r1 = ((zzaw) this.zzb).zza();
        zzcyp r2 = ((zzcyq) this.zzc).zza();
        zzdhx r3 = (zzdhx) this.zzd.zzb();
        zzfky r4 = r0.zzb(zzfln.zzw, r2.zzc()).zzf(r1).zzi(((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzfF)).intValue(), TimeUnit.SECONDS).zza();
        zzgft.zzr(r4, new zzal(r3), zzcci.zza);
        return r4;
    }
}
