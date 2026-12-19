package com.google.android.gms.internal.play_billing;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class zzei extends zzeg {
    zzei() {
    }

    @Override // com.google.android.gms.internal.play_billing.zzeg
    final /* synthetic */ int zza(Object r1) {
        return ((zzeh) r1).zza();
    }

    @Override // com.google.android.gms.internal.play_billing.zzeg
    final /* synthetic */ int zzb(Object r1) {
        return ((zzeh) r1).zzb();
    }

    @Override // com.google.android.gms.internal.play_billing.zzeg
    final /* bridge */ /* synthetic */ Object zzc(Object r3) {
        zzcb r4 = (zzcb) r3;
        zzeh r0 = r4.zzc;
        if (r0 != zzeh.zzc()) goto L6;
        zzeh r1 = zzeh.zzf();
        r4.zzc = r1;
        return r1;
    L6:
        return r0;
    }

    @Override // com.google.android.gms.internal.play_billing.zzeg
    final /* synthetic */ Object zzd(Object r1) {
        return ((zzcb) r1).zzc;
    }

    @Override // com.google.android.gms.internal.play_billing.zzeg
    final /* bridge */ /* synthetic */ Object zze(Object r2, Object r3) {
        if (zzeh.zzc().equals(r3) == true) goto L9;
        zzeh r4 = (zzeh) r3;
        if (zzeh.zzc().equals(r2) == true) goto L10;
        ((zzeh) r2).zzd(r4);
        return r2;
    L10:
        return zzeh.zze((zzeh) r2, r4);
    L9:
        return r2;
    }

    @Override // com.google.android.gms.internal.play_billing.zzeg
    final /* bridge */ /* synthetic */ void zzf(Object r1, int r2, long r3) {
        zzeh r4 = (zzeh) r1;
        r4.zzj(r2 << 3, Long.valueOf(r3));
    }

    @Override // com.google.android.gms.internal.play_billing.zzeg
    final void zzg(Object r1) {
        ((zzcb) r1).zzc.zzh();
    }

    @Override // com.google.android.gms.internal.play_billing.zzeg
    final /* synthetic */ void zzh(Object r1, Object r2) {
        zzeh r3 = (zzeh) r2;
        ((zzcb) r1).zzc = r3;
    }

    @Override // com.google.android.gms.internal.play_billing.zzeg
    final /* synthetic */ void zzi(Object r1, zzey r2) throws IOException {
        ((zzeh) r1).zzk(r2);
    }
}
