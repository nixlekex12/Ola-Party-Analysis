package com.google.android.gms.internal.auth;

/* JADX INFO: loaded from: classes3.dex */
final class zzha extends zzgy {
    zzha() {
    }

    @Override // com.google.android.gms.internal.auth.zzgy
    final /* synthetic */ Object zza(Object r1) {
        return ((zzeu) r1).zzc;
    }

    @Override // com.google.android.gms.internal.auth.zzgy
    final /* bridge */ /* synthetic */ Object zzb(Object r2, Object r3) {
        zzgz r4 = (zzgz) r3;
        if (r4.equals(zzgz.zza()) == false) goto L6;
        return r2;
    L6:
        return zzgz.zzb((zzgz) r2, r4);
    }

    @Override // com.google.android.gms.internal.auth.zzgy
    final /* synthetic */ Object zzc() {
        return zzgz.zzc();
    }

    @Override // com.google.android.gms.internal.auth.zzgy
    final /* bridge */ /* synthetic */ void zzd(Object r1, int r2, long r3) {
        zzgz r4 = (zzgz) r1;
        int r5 = r2 << 3;
        r4.zzf(r5, Long.valueOf(r3));
    }

    @Override // com.google.android.gms.internal.auth.zzgy
    final void zze(Object r1) {
        ((zzeu) r1).zzc.zzd();
    }

    @Override // com.google.android.gms.internal.auth.zzgy
    final /* synthetic */ void zzf(Object r1, Object r2) {
        ((zzeu) r1).zzc = (zzgz) r2;
    }
}
