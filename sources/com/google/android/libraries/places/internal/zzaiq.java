package com.google.android.libraries.places.internal;

import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes3.dex */
final class zzaiq extends zzais {
    zzaiq(Unsafe r1) {
        super(r1);
    }

    @Override // com.google.android.libraries.places.internal.zzais
    public final double zza(Object r2, long r3) {
        return Double.longBitsToDouble(this.zza.getLong(r2, r3));
    }

    @Override // com.google.android.libraries.places.internal.zzais
    public final float zzb(Object r2, long r3) {
        return Float.intBitsToFloat(this.zza.getInt(r2, r3));
    }

    @Override // com.google.android.libraries.places.internal.zzais
    public final void zzc(Object r2, long r3, boolean r5) {
        if (zzait.zzb == false) goto L6;
        zzait.zzi(r2, r3, r5);
        return;
    L6:
        zzait.zzj(r2, r3, r5);
    }

    @Override // com.google.android.libraries.places.internal.zzais
    public final void zzd(Object r2, long r3, byte r5) {
        if (zzait.zzb == false) goto L6;
        zzait.zzk(r2, r3, r5);
        return;
    L6:
        zzait.zzl(r2, r3, r5);
    }

    @Override // com.google.android.libraries.places.internal.zzais
    public final void zze(Object r7, long r8, double r10) {
        long r4 = Double.doubleToLongBits(r10);
        this.zza.putLong(r7, r8, r4);
    }

    @Override // com.google.android.libraries.places.internal.zzais
    public final void zzf(Object r2, long r3, float r5) {
        int r6 = Float.floatToIntBits(r5);
        this.zza.putInt(r2, r3, r6);
    }

    @Override // com.google.android.libraries.places.internal.zzais
    public final boolean zzg(Object r2, long r3) {
        if (zzait.zzb == false) goto L7;
        return zzait.zzt(r2, r3);
    L7:
        return zzait.zzu(r2, r3);
    }
}
