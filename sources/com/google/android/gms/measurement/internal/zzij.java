package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes3.dex */
final class zzij implements Runnable {
    final /* synthetic */ boolean zza;
    final /* synthetic */ zzin zzb;

    zzij(zzin r1, boolean r2) {
        this.zzb = r1;
        this.zza = r2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean r0 = this.zzb.zzs.zzJ();
        boolean r1 = this.zzb.zzs.zzI();
        this.zzb.zzs.zzF(this.zza);
        if (r1 != this.zza) goto L6;
        this.zzb.zzs.zzaz().zzj().zzb("Default data collection state already set to", Boolean.valueOf(this.zza));
    L6:
        if (this.zzb.zzs.zzJ() != r0) goto L8;
    L9:
        this.zzb.zzs.zzaz().zzl().zzc("Default data collection is different than actual status", Boolean.valueOf(this.zza), Boolean.valueOf(r0));
    L10:
        zzin.zzy(this.zzb);
        return;
    L8:
        if (this.zzb.zzs.zzJ() == this.zzb.zzs.zzI()) goto L10;
        goto L9
    }
}
