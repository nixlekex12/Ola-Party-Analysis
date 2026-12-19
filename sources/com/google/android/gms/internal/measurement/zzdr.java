package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes3.dex */
final class zzdr extends zzdt {
    final /* synthetic */ Long zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ Bundle zzd;
    final /* synthetic */ boolean zze;
    final /* synthetic */ boolean zzf;
    final /* synthetic */ zzee zzg;

    zzdr(zzee r1, Long r2, String r3, String r4, Bundle r5, boolean r6, boolean r7) {
        this.zzg = r1;
        this.zza = r2;
        this.zzb = r3;
        this.zzc = r4;
        this.zzd = r5;
        this.zze = r6;
        this.zzf = r7;
        super(r1, true);
    }

    @Override // com.google.android.gms.internal.measurement.zzdt
    final void zza() throws RemoteException {
        Long r0 = this.zza;
        if (r0 != null) goto L5;
        long r1 = this.zzh;
    L6:
        long r8 = r1;
        ((zzcc) Preconditions.checkNotNull(zzee.zze(this.zzg))).logEvent(this.zzb, this.zzc, this.zzd, this.zze, this.zzf, r8);
        return;
    L5:
        r1 = r0.longValue();
        goto L6
    }
}
