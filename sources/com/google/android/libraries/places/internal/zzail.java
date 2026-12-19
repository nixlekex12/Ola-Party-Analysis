package com.google.android.libraries.places.internal;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class zzail extends zzaij {
    zzail() {
    }

    @Override // com.google.android.libraries.places.internal.zzaij
    final /* synthetic */ int zza(Object r1) {
        return ((zzaik) r1).zza();
    }

    @Override // com.google.android.libraries.places.internal.zzaij
    final /* synthetic */ int zzb(Object r1) {
        return ((zzaik) r1).zzb();
    }

    @Override // com.google.android.libraries.places.internal.zzaij
    final /* synthetic */ Object zzc(Object r1) {
        return ((zzafz) r1).zzc;
    }

    @Override // com.google.android.libraries.places.internal.zzaij
    final /* bridge */ /* synthetic */ Object zzd(Object r2, Object r3) {
        if (zzaik.zzc().equals(r3) == true) goto L9;
        zzaik r4 = (zzaik) r3;
        if (zzaik.zzc().equals(r2) == true) goto L10;
        ((zzaik) r2).zzd(r4);
        return r2;
    L10:
        return zzaik.zze((zzaik) r2, r4);
    L9:
        return r2;
    }

    @Override // com.google.android.libraries.places.internal.zzaij
    final void zze(Object r1) {
        ((zzafz) r1).zzc.zzf();
    }

    @Override // com.google.android.libraries.places.internal.zzaij
    final /* synthetic */ void zzf(Object r1, Object r2) {
        zzaik r3 = (zzaik) r2;
        ((zzafz) r1).zzc = r3;
    }

    @Override // com.google.android.libraries.places.internal.zzaij
    final /* synthetic */ void zzg(Object r1, zzaja r2) throws IOException {
    }
}
