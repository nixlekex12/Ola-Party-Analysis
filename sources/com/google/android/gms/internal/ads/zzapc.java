package com.google.android.gms.internal.ads;

import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes3.dex */
public final class zzapc implements zzapp {
    private final zzapb zza;
    private final zzfu zzb;
    private int zzc;
    private int zzd;
    private boolean zze;
    private boolean zzf;

    public zzapc(zzapb r2) {
        this.zza = r2;
        this.zzb = new zzfu(32);
    }

    @Override // com.google.android.gms.internal.ads.zzapp
    public final void zza(zzfu r7, int r8) {
        int r9 = r8 & 1;
        if (r9 == 0) goto L5;
        int r3 = r7.zzd() + r7.zzm();
    L7:
        if (this.zzf == false) goto L13;
        if (r9 == 0) goto L39;
        this.zzf = false;
        r7.zzK(r3);
        this.zzd = 0;
        goto L13
    L39:
        return;
    L13:
        if (r7.zzb() <= 0) goto L55;
        int r10 = this.zzd;
        if (r10 < 3) goto L16;
        int r11 = Math.min(r7.zzb(), this.zzc - r10);
        r7.zzG(this.zzb.zzM(), this.zzd, r11);
        int r2 = this.zzd + r11;
        this.zzd = r2;
        int r12 = this.zzc;
        if (r2 != r12) goto L13;
        if (this.zze == true) goto L33;
        this.zzb.zzJ(r12);
    L38:
        this.zzb.zzK(0);
        this.zza.zza(this.zzb);
        this.zzd = 0;
        goto L13
    L33:
        if (zzgd.zze(this.zzb.zzM(), 0, r12, -1) != 0) goto L35;
        this.zzb.zzJ(this.zzc - 4);
    L35:
        this.zzf = true;
        return;
    L16:
        if (r10 != 0) goto L19;
        int r13 = r7.zzm();
        r7.zzK(r7.zzd() - 1);
        if (r13 == 255) goto L35;
    L19:
        int r14 = Math.min(r7.zzb(), 3 - this.zzd);
        r7.zzG(this.zzb.zzM(), this.zzd, r14);
        int r4 = this.zzd + r14;
        this.zzd = r4;
        if (r4 != 3) goto L13;
        this.zzb.zzK(0);
        this.zzb.zzJ(3);
        this.zzb.zzL(1);
        zzfu r15 = this.zzb;
        int r5 = r15.zzm();
        if ((r5 & TJ.FLAG_FORCESSE3) == 0) goto L24;
        boolean r6 = true;
    L25:
        int r16 = r15.zzm();
        this.zze = r6;
        this.zzc = (r16 | ((r5 & 15) << 8)) + 3;
        int r17 = this.zzb.zzc();
        int r18 = this.zzc;
        if (r17 >= r18) goto L13;
        int r19 = this.zzb.zzc();
        this.zzb.zzE(Math.min(4098, Math.max(r18, r19 + r19)));
        goto L13
    L24:
        r6 = false;
        goto L25
    L55:
        return;
    L5:
        r3 = -1;
        goto L7
    }

    @Override // com.google.android.gms.internal.ads.zzapp
    public final void zzb(zzgb r2, zzadx r3, zzapo r4) {
        this.zza.zzb(r2, r3, r4);
        this.zzf = true;
    }

    @Override // com.google.android.gms.internal.ads.zzapp
    public final void zzc() {
        this.zzf = true;
    }
}
