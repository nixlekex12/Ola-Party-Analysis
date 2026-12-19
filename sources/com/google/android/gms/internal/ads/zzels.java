package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class zzels implements zzehr {
    private final Context zza;
    private final Executor zzb;
    private final zzdrm zzc;

    public zzels(Context r1, Executor r2, zzdrm r3) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    @Override // com.google.android.gms.internal.ads.zzehr
    public final /* bridge */ /* synthetic */ Object zza(zzfhf r3, zzfgt r4, final zzeho r5) throws zzfhv, zzelj {
        zzcvf r0 = new zzcvf(r3, r4, r5.zza);
        zzdrj r6 = new zzdrj(new zzelr(r5));
        zzdri r7 = this.zzc.zze(r0, r6);
        r7.zzd().zzo(new zzcpt((zzfim) r5.zzb), this.zzb);
        ((zzejh) r5.zzc).zzc(r7.zzn());
        return r7.zzi();
    }

    @Override // com.google.android.gms.internal.ads.zzehr
    public final void zzb(zzfhf r4, zzfgt r5, zzeho r6) throws zzfhv {
        zzfho r7 = r4.zza.zza;     // Catch: Exception -> L8
        if (r7.zzo.zza != 3) goto L6;
        ((zzfim) r6.zzb).zzr(this.zza, r7.zzd, r5.zzw.toString(), (zzbrl) r6.zzc);     // Catch: Exception -> L8
        return;
    L6:
        ((zzfim) r6.zzb).zzq(this.zza, r7.zzd, r5.zzw.toString(), (zzbrl) r6.zzc);     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzk("Fail to load ad from adapter ".concat(String.valueOf(r6.zza)), e);
    }
}
