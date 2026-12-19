package com.google.android.gms.internal.auth;

/* JADX INFO: loaded from: classes3.dex */
final class zzfi extends zzfk {
    private zzfi() {
        super(null);
    }

    /* synthetic */ zzfi(zzfh r1) {
        super(null);
    }

    @Override // com.google.android.gms.internal.auth.zzfk
    final void zza(Object r1, long r2) {
        ((zzey) zzhi.zzf(r1, r2)).zzb();
    }

    @Override // com.google.android.gms.internal.auth.zzfk
    final void zzb(Object r5, Object r6, long r7) {
        zzey r0 = (zzey) zzhi.zzf(r5, r7);
        zzey r8 = (zzey) zzhi.zzf(r6, r7);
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
        zzhi.zzp(r5, r7, r8);
    }
}
