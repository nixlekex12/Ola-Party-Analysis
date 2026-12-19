package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.math.RoundingMode;

/* JADX INFO: loaded from: classes3.dex */
final class zzapv implements zzapu {
    private final zzadx zza;
    private final zzafa zzb;
    private final zzapx zzc;
    private final zzan zzd;
    private final int zze;
    private long zzf;
    private int zzg;
    private long zzh;

    public zzapv(zzadx r2, zzafa r3, zzapx r4, String r5, int r6) throws zzch {
        this.zza = r2;
        this.zzb = r3;
        this.zzc = r4;
        int r7 = r4.zzb * r4.zze;
        int r8 = r4.zzd;
        int r9 = r7 / 8;
        if (r8 != r9) goto L7;
        int r10 = r4.zzc * r9;
        int r0 = r10 * 8;
        int r11 = Math.max(r9, r10 / 10);
        this.zze = r11;
        zzal r12 = new zzal();
        r12.zzX(r5);
        r12.zzx(r0);
        r12.zzS(r0);
        r12.zzP(r11);
        r12.zzy(r4.zzb);
        r12.zzY(r4.zzc);
        r12.zzR(r6);
        this.zzd = r12.zzad();
        return;
    L7:
        throw zzch.zza("Expected block size: " + r9 + "; got: " + r8, null);
    }

    @Override // com.google.android.gms.internal.ads.zzapu
    public final void zza(int r8, long r9) {
        this.zza.zzO(new zzaqa(this.zzc, 1, r8, r9));
        this.zzb.zzl(this.zzd);
    }

    @Override // com.google.android.gms.internal.ads.zzapu
    public final void zzb(long r1) {
        this.zzf = r1;
        this.zzg = 0;
        this.zzh = 0;
    }

    @Override // com.google.android.gms.internal.ads.zzapu
    public final boolean zzc(zzadv r19, long r20) throws IOException {
        long r1 = r20;
    L4:
        if (r1 <= 0) goto L11;
        int r7 = this.zzg;
        int r8 = this.zze;
        if (r7 >= r8) goto L11;
        int r3 = zzaey.zza(this.zzb, r19, (int) Math.min(r8 - r7, r1), true);
        if (r3 == (-1)) goto L9;
        this.zzg += r3;
        r1 = r1 - ((long) r3);
        goto L4
    L9:
        r1 = 0;
    L11:
        zzapx r2 = this.zzc;
        int r4 = this.zzg;
        int r5 = r2.zzd;
        int r6 = r4 / r5;
        if (r6 <= 0) goto L14;
        long r12 = this.zzf + zzgd.zzt(this.zzh, 1000000, r2.zzc, RoundingMode.FLOOR);
        int r15 = r6 * r5;
        int r9 = this.zzg - r15;
        this.zzb.zzs(r12, 1, r15, r9, null);
        this.zzh += (long) r6;
        this.zzg = r9;
    L14:
        if (r1 > 0) goto L16;
        return true;
    L16:
        return false;
    }
}
