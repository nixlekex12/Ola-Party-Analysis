package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
final class zzagt extends zzagv {
    private zzagt() {
        super(null);
    }

    /* synthetic */ zzagt(zzags r1) {
        super(null);
    }

    @Override // com.google.android.libraries.places.internal.zzagv
    final void zza(Object r1, long r2) {
        ((zzagh) zzait.zzf(r1, r2)).zzb();
    }

    @Override // com.google.android.libraries.places.internal.zzagv
    final void zzb(Object r5, Object r6, long r7) {
        zzagh r0 = (zzagh) zzait.zzf(r5, r7);
        zzagh r8 = (zzagh) zzait.zzf(r6, r7);
        int r1 = r0.size();
        int r2 = r8.size();
        if (r1 <= 0) goto L9;
        if (r2 <= 0) goto L9;
        if (r0.zzc() == true) goto L8;
        r0 = r0.zzf(r2 + r1);
    L8:
        r0.addAll(r8);
    L9:
        if (r1 <= 0) goto L12;
        r8 = r0;
    L12:
        zzait.zzs(r5, r7, r8);
    }
}
