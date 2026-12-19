package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class zzaov implements zzadd {
    private final zzgb zza;
    private final zzfu zzb;

    /* synthetic */ zzaov(zzgb r1, zzaou r2) {
        this.zza = r1;
        this.zzb = new zzfu();
    }

    @Override // com.google.android.gms.internal.ads.zzadd
    public final zzadc zza(zzadv r17, long r18) throws IOException {
        long r1 = r17.zzf();
        int r4 = (int) Math.min(20000, r17.zzd() - r1);
        this.zzb.zzH(r4);
        ((zzadi) r17).zzm(this.zzb.zzM(), 0, r4, false);
        int r3 = -1;
        long r7 = -9223372036854775807L;
        int r6 = -1;
    L3:
        zzfu r9 = this.zzb;
        if (r9.zzb() < 4) goto L51;
        if (zzaow.zzh(r9.zzM(), r9.zzd()) != 442) goto L7;
        r9.zzL(4);
        long r14 = zzaox.zzc(r9);
        if (r14 == (-9223372036854775807L)) goto L21;
        long r15 = this.zza.zzb(r14);
        if (r15 > r18) goto L13;
        if ((100000 + r15) > r18) goto L18;
        r6 = r9.zzd();
        r7 = r15;
        goto L21
    L18:
        long r5 = r9.zzd();
    L70:
        return zzadc.zze(r1 + r5);
    L13:
        if (r7 == (-9223372036854775807L)) goto L69;
        r5 = r6;
        goto L70
    L69:
        return zzadc.zzd(r15, r1);
    L21:
        int r8 = r9.zze();
        if (r9.zzb() >= 10) goto L24;
    L23:
        r9.zzK(r8);
    L49:
        r3 = r9.zzd();
        goto L3
    L24:
        r9.zzL(9);
        int r10 = r9.zzm() & 7;
        if (r9.zzb() < r10) goto L23;
        r9.zzL(r10);
        if (r9.zzb() < 4) goto L23;
        if (zzaow.zzh(r9.zzM(), r9.zzd()) != 443) goto L38;
        r9.zzL(4);
        int r11 = r9.zzq();
        if (r9.zzb() < r11) goto L23;
        r9.zzL(r11);
    L38:
        if (r9.zzb() < 4) goto L49;
        int r12 = zzaow.zzh(r9.zzM(), r9.zzd());
        if (r12 == 442) goto L49;
        if (r12 == 441) goto L49;
        if ((r12 >>> 8) != 1) goto L49;
        r9.zzL(4);
        if (r9.zzb() < 2) goto L23;
        r9.zzK(Math.min(r9.zze(), r9.zzd() + r9.zzq()));
        goto L38
    L7:
        r9.zzL(1);
        goto L3
    L51:
        if (r7 == (-9223372036854775807L)) goto L54;
        return zzadc.zzf(r7, r1 + ((long) r3));
    L54:
        return zzadc.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzadd
    public final void zzb() {
        byte[] r0 = zzgd.zzf;
        int r1 = r0.length;
        this.zzb.zzI(r0, 0);
    }
}
