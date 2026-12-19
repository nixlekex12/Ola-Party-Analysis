package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class zzape implements zzadd {
    private final zzgb zza;
    private final zzfu zzb;
    private final int zzc;

    public zzape(int r1, zzgb r2, int r3) {
        this.zzc = r1;
        this.zza = r2;
        this.zzb = new zzfu();
    }

    @Override // com.google.android.gms.internal.ads.zzadd
    public final zzadc zza(zzadv r17, long r18) throws IOException {
        long r1 = r17.zzf();
        int r4 = (int) Math.min(112800, r17.zzd() - r1);
        this.zzb.zzH(r4);
        ((zzadi) r17).zzm(this.zzb.zzM(), 0, r4, false);
        zzfu r3 = this.zzb;
        int r5 = r3.zze();
        long r7 = -1;
        long r11 = -9223372036854775807L;
        long r9 = -1;
    L4:
        if (r3.zzb() < 188) goto L21;
        int r13 = zzapq.zza(r3.zzM(), r3.zzd(), r5);
        int r14 = r13 + 188;
        if (r14 > r5) goto L21;
        long r8 = zzapq.zzb(r3, r13, this.zzc);
        if (r8 == (-9223372036854775807L)) goto L19;
        long r10 = this.zza.zzb(r8);
        if (r10 > r18) goto L13;
        r9 = r13;
        if ((100000 + r10) > r18) goto L32;
        r11 = r10;
    L32:
        return zzadc.zze(r1 + r9);
    L13:
        if (r11 != (-9223372036854775807L)) goto L32;
        return zzadc.zzd(r10, r1);
    L19:
        r3.zzK(r14);
        r7 = r14;
    L21:
        if (r11 == (-9223372036854775807L)) goto L24;
        return zzadc.zzf(r11, r1 + r7);
    L24:
        return zzadc.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzadd
    public final void zzb() {
        byte[] r0 = zzgd.zzf;
        int r1 = r0.length;
        this.zzb.zzI(r0, 0);
    }
}
