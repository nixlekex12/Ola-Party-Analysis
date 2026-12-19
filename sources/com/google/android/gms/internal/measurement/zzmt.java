package com.google.android.gms.internal.measurement;

import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes3.dex */
final class zzmt extends zzmu {
    zzmt(Unsafe r1) {
        super(r1);
    }

    @Override // com.google.android.gms.internal.measurement.zzmu
    public final double zza(Object r1, long r2) {
        return Double.longBitsToDouble(zzk(r1, r2));
    }

    @Override // com.google.android.gms.internal.measurement.zzmu
    public final float zzb(Object r1, long r2) {
        return Float.intBitsToFloat(zzj(r1, r2));
    }

    @Override // com.google.android.gms.internal.measurement.zzmu
    public final void zzc(Object r2, long r3, boolean r5) {
        if (zzmv.zzb == false) goto L6;
        zzmv.zzi(r2, r3, r5);
        return;
    L6:
        zzmv.zzj(r2, r3, r5);
    }

    @Override // com.google.android.gms.internal.measurement.zzmu
    public final void zzd(Object r2, long r3, byte r5) {
        if (zzmv.zzb == false) goto L6;
        zzmv.zzk(r2, r3, r5);
        return;
    L6:
        zzmv.zzl(r2, r3, r5);
    }

    @Override // com.google.android.gms.internal.measurement.zzmu
    public final void zze(Object r7, long r8, double r10) {
        zzo(r7, r8, Double.doubleToLongBits(r10));
    }

    @Override // com.google.android.gms.internal.measurement.zzmu
    public final void zzf(Object r1, long r2, float r4) {
        zzn(r1, r2, Float.floatToIntBits(r4));
    }

    @Override // com.google.android.gms.internal.measurement.zzmu
    public final boolean zzg(Object r2, long r3) {
        if (zzmv.zzb == false) goto L7;
        return zzmv.zzt(r2, r3);
    L7:
        return zzmv.zzu(r2, r3);
    }
}
