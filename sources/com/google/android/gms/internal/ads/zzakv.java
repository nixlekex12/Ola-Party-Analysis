package com.google.android.gms.internal.ads;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes3.dex */
final class zzakv implements zzaet {
    final /* synthetic */ zzakw zza;

    /* synthetic */ zzakv(zzakw r1, zzaku r2) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzaet
    public final long zza() {
        zzakw r0 = this.zza;
        return zzakw.zzf(r0).zzf(zzakw.zzc(r0));
    }

    @Override // com.google.android.gms.internal.ads.zzaet
    public final zzaer zzg(long r10) {
        zzakw r0 = this.zza;
        long r1 = zzakw.zzf(r0).zzg(r10);
        long r3 = zzakw.zzb(r0);
        BigInteger r2 = BigInteger.valueOf(r1);
        zzakw r4 = this.zza;
        long r5 = r3 + r2.multiply(BigInteger.valueOf(zzakw.zza(r4) - zzakw.zzb(r4))).divide(BigInteger.valueOf(zzakw.zzc(this.zza))).longValue();
        zzakw r6 = this.zza;
        zzaeu r7 = new zzaeu(r10, Math.max(zzakw.zzb(r6), Math.min(r5 - 30000, zzakw.zza(r6) - 1)));
        return new zzaer(r7, r7);
    }

    @Override // com.google.android.gms.internal.ads.zzaet
    public final boolean zzh() {
        return true;
    }
}
