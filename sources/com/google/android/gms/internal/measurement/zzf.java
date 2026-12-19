package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
public final class zzf {
    final zzax zza;
    final zzg zzb;
    final zzg zzc;
    final zzj zzd;

    public zzf() {
        zzax r0 = new zzax();
        this.zza = r0;
        zzg r1 = new zzg(null, r0);
        this.zzc = r1;
        this.zzb = r1.zza();
        zzj r2 = new zzj();
        this.zzd = r2;
        r1.zzg("require", new zzw(r2));
        r2.zza("internal.platform", zze.zza);
        r1.zzg("runtime.counter", new zzah(Double.valueOf(0.0d)));
    }

    public final zzap zza(zzg r5, zzgx... r6) {
        zzap r0 = zzap.zzf;
        int r1 = r6.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L10;
        r0 = zzi.zza(r6[r2]);
        zzh.zzc(this.zzc);
        if ((r0 instanceof zzaq) == false) goto L7;
    L8:
        r0 = this.zza.zza(r5, r0);
    L9:
        r2 = r2 + 1;
        goto L3
    L7:
        if ((r0 instanceof zzao) == false) goto L9;
    L10:
        return r0;
    }
}
