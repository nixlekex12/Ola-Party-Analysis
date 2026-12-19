package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes3.dex */
final class zzcr extends zzct {
    private zzcr() {
        super(null);
    }

    /* synthetic */ zzcr(zzcq r1) {
        super(null);
    }

    @Override // com.google.android.gms.internal.play_billing.zzct
    final void zza(Object r1, long r2) {
        ((zzcf) zzeq.zzf(r1, r2)).zzb();
    }

    @Override // com.google.android.gms.internal.play_billing.zzct
    final void zzb(Object r5, Object r6, long r7) {
        zzcf r0 = (zzcf) zzeq.zzf(r5, r7);
        zzcf r8 = (zzcf) zzeq.zzf(r6, r7);
        int r1 = r0.size();
        int r2 = r8.size();
        if (r1 <= 0) goto L9;
        if (r2 <= 0) goto L9;
        if (r0.zzc() == true) goto L8;
        r0 = r0.zzd(r2 + r1);
    L8:
        r0.addAll(r8);
    L9:
        if (r1 <= 0) goto L12;
        r8 = r0;
    L12:
        zzeq.zzs(r5, r7, r8);
    }
}
