package com.google.android.gms.internal.ads;

import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdpn {
    private final Executor zza;
    private final zzcrk zzb;
    private final zzdhc zzc;
    private final zzcqd zzd;

    zzdpn(Executor r1, zzcrk r2, zzdhc r3, zzcqd r4) {
        this.zza = r1;
        this.zzc = r3;
        this.zzb = r2;
        this.zzd = r4;
    }

    public final void zza(final zzchd r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        this.zzc.zza(r4.zzF());
        this.zzc.zzo(new zzdpj(r4), this.zza);
        this.zzc.zzo(new zzdpk(r4), this.zza);
        this.zzc.zzo(this.zzb, this.zza);
        this.zzb.zzf(r4);
        zzciv r0 = r4.zzN();
        zzbeg r1 = zzbep.zzkf;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).booleanValue() == false) goto L8;
        if (r0 == null) goto L8;
        r0.zzJ(this.zzd);
        r0.zzK(this.zzd, null, null);
    L8:
        r4.zzag("/trackActiveViewUnit", new zzdpl(this));
        r4.zzag("/untrackActiveViewUnit", new zzdpm(this));
    }

    final /* synthetic */ void zzb(zzchd r1, Map r2) {
        this.zzb.zzb();
    }

    final /* synthetic */ void zzc(zzchd r1, Map r2) {
        this.zzb.zza();
    }
}
