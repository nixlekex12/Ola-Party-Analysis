package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class zzeia implements zzehr {
    private final Context zza;
    private final zzcrt zzb;
    private final Executor zzc;

    zzeia(Context r1, zzcrt r2, Executor r3) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    @Override // com.google.android.gms.internal.ads.zzehr
    public final /* bridge */ /* synthetic */ Object zza(zzfhf r4, zzfgt r5, final zzeho r6) throws zzfhv, zzelj {
        zzcvf r0 = new zzcvf(r4, r5, r6.zza);
        zzdik r7 = new zzdik(new zzehz(r6), null);
        zzcrr r1 = new zzcrr(r5.zzab);
        zzcrq r8 = this.zzb.zza(r0, r7, r1);
        r8.zzd().zzo(new zzcpt((zzfim) r6.zzb), this.zzc);
        ((zzejh) r6.zzc).zzc(r8.zzk());
        return r8.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzehr
    public final void zzb(zzfhf r3, zzfgt r4, zzeho r5) throws zzfhv {
        zzfim r0 = (zzfim) r5.zzb;
        zzfho r6 = r3.zza.zza;
        String r7 = r4.zzw.toString();
        r0.zzl(this.zza, r6.zzd, r7, (zzbrl) r5.zzc);
    }
}
