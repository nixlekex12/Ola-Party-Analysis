package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class zzmn extends zzml {
    zzmn() {
    }

    @Override // com.google.android.gms.internal.measurement.zzml
    final /* synthetic */ int zza(Object r1) {
        return ((zzmm) r1).zza();
    }

    @Override // com.google.android.gms.internal.measurement.zzml
    final /* synthetic */ int zzb(Object r1) {
        return ((zzmm) r1).zzb();
    }

    @Override // com.google.android.gms.internal.measurement.zzml
    final /* synthetic */ Object zzc(Object r1) {
        return ((zzkc) r1).zzc;
    }

    @Override // com.google.android.gms.internal.measurement.zzml
    final /* bridge */ /* synthetic */ Object zzd(Object r2, Object r3) {
        zzmm r4 = (zzmm) r3;
        if (r4.equals(zzmm.zzc()) == false) goto L6;
        return r2;
    L6:
        return zzmm.zzd((zzmm) r2, r4);
    }

    @Override // com.google.android.gms.internal.measurement.zzml
    final /* synthetic */ Object zze() {
        return zzmm.zze();
    }

    @Override // com.google.android.gms.internal.measurement.zzml
    final /* bridge */ /* synthetic */ void zzf(Object r1, int r2, long r3) {
        zzmm r4 = (zzmm) r1;
        int r5 = r2 << 3;
        r4.zzh(r5, Long.valueOf(r3));
    }

    @Override // com.google.android.gms.internal.measurement.zzml
    final void zzg(Object r1) {
        ((zzkc) r1).zzc.zzf();
    }

    @Override // com.google.android.gms.internal.measurement.zzml
    final /* synthetic */ void zzh(Object r1, Object r2) {
        ((zzkc) r1).zzc = (zzmm) r2;
    }

    @Override // com.google.android.gms.internal.measurement.zzml
    final /* synthetic */ void zzi(Object r1, zznd r2) throws IOException {
        ((zzmm) r1).zzi(r2);
    }
}
