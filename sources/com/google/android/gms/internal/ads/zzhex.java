package com.google.android.gms.internal.ads;

import libcore.io.Memory;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes3.dex */
final class zzhex extends zzhez {
    zzhex(Unsafe r1) {
        super(r1);
    }

    @Override // com.google.android.gms.internal.ads.zzhez
    public final byte zza(long r1) {
        return Memory.peekByte((int) r1);
    }

    @Override // com.google.android.gms.internal.ads.zzhez
    public final double zzb(Object r2, long r3) {
        return Double.longBitsToDouble(this.zza.getLong(r2, r3));
    }

    @Override // com.google.android.gms.internal.ads.zzhez
    public final float zzc(Object r2, long r3) {
        return Float.intBitsToFloat(this.zza.getInt(r2, r3));
    }

    @Override // com.google.android.gms.internal.ads.zzhez
    public final void zzd(long r1, byte[] r3, long r4, long r6) {
        int r2 = (int) r1;
        Memory.peekByteArray(r2, r3, (int) r4, (int) r6);
    }

    @Override // com.google.android.gms.internal.ads.zzhez
    public final void zze(Object r2, long r3, boolean r5) {
        if (zzhfa.zzb == false) goto L6;
        zzhfa.zzk(r2, r3, r5);
        return;
    L6:
        zzhfa.zzl(r2, r3, r5);
    }

    @Override // com.google.android.gms.internal.ads.zzhez
    public final void zzf(Object r2, long r3, byte r5) {
        if (zzhfa.zzb == false) goto L6;
        zzhfa.zzm(r2, r3, r5);
        return;
    L6:
        zzhfa.zzn(r2, r3, r5);
    }

    @Override // com.google.android.gms.internal.ads.zzhez
    public final void zzg(Object r7, long r8, double r10) {
        long r4 = Double.doubleToLongBits(r10);
        this.zza.putLong(r7, r8, r4);
    }

    @Override // com.google.android.gms.internal.ads.zzhez
    public final void zzh(Object r2, long r3, float r5) {
        int r6 = Float.floatToIntBits(r5);
        this.zza.putInt(r2, r3, r6);
    }

    @Override // com.google.android.gms.internal.ads.zzhez
    public final boolean zzi(Object r2, long r3) {
        if (zzhfa.zzb == false) goto L7;
        return zzhfa.zzw(r2, r3);
    L7:
        return zzhfa.zzx(r2, r3);
    }
}
