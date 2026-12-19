package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes3.dex */
final class zzjl extends zzao {
    final /* synthetic */ zzkb zza;

    zzjl(zzkb r1, zzhd r2) {
        this.zza = r1;
        super(r2);
    }

    @Override // com.google.android.gms.measurement.internal.zzao
    public final void zzc() {
        zzkb r0 = this.zza;
        r0.zzg();
        if (r0.zzL() == true) goto L5;
        return;
    L5:
        r0.zzs.zzaz().zzj().zza("Inactivity, disconnecting from the service");
        r0.zzs();
    }
}
