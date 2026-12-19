package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzagh extends zzagg {
    private final zzfu zzb;
    private final zzfu zzc;
    private int zzd;
    private boolean zze;
    private boolean zzf;
    private int zzg;

    public zzagh(zzafa r2) {
        super(r2);
        this.zzb = new zzfu(zzgr.zza);
        this.zzc = new zzfu(4);
    }

    @Override // com.google.android.gms.internal.ads.zzagg
    protected final boolean zza(zzfu r4) throws zzagf {
        int r5 = r4.zzm();
        int r0 = r5 >> 4;
        int r6 = r5 & 15;
        if (r6 != 7) goto L11;
        this.zzg = r0;
        if (r0 == 5) goto L8;
        return true;
    L8:
        return false;
    L11:
        throw new zzagf("Video format not supported: " + r6);
    }

    @Override // com.google.android.gms.internal.ads.zzagg
    protected final boolean zzb(zzfu r16, long r17) throws zzch {
        int r2 = r16.zzm();
        long r3 = r16.zzh();
        if (r2 == 0) goto L5;
        if (r2 == 1) goto L10;
    L26:
        return false;
    L10:
        if (this.zze == false) goto L26;
        if (this.zzg != 1) goto L14;
        int r4 = 1;
    L16:
        if (this.zzf == true) goto L19;
        if (r4 == 0) goto L26;
        int r11 = 1;
    L20:
        byte[] r5 = this.zzc.zzM();
        r5[0] = 0;
        r5[1] = 0;
        r5[2] = 0;
        int r6 = 4 - this.zzd;
        int r12 = 0;
    L22:
        if (r16.zzb() <= 0) goto L24;
        r16.zzG(this.zzc.zzM(), r6, this.zzd);
        this.zzc.zzK(0);
        zzfu r8 = this.zzc;
        zzfu r9 = this.zzb;
        int r10 = r8.zzp();
        r9.zzK(0);
        this.zza.zzq(this.zzb, 4);
        this.zza.zzq(r16, r10);
        r12 = (r12 + 4) + r10;
        goto L22
    L24:
        this.zza.zzs(r17 + (r3 * 1000), r11, r12, 0, null);
        this.zzf = true;
        return true;
    L19:
        r11 = r4;
        goto L20
    L14:
        r4 = 0;
        goto L16
    L5:
        if (this.zze == true) goto L26;
        zzfu r7 = new zzfu(new byte[r16.zzb()]);
        r16.zzG(r7.zzM(), 0, r16.zzb());
        zzacx r1 = zzacx.zza(r7);
        this.zzd = r1.zzb;
        zzal r13 = new zzal();
        r13.zzX("video/avc");
        r13.zzz(r1.zzk);
        r13.zzac(r1.zzc);
        r13.zzI(r1.zzd);
        r13.zzT(r1.zzj);
        r13.zzL(r1.zza);
        this.zza.zzl(r13.zzad());
        this.zze = true;
        return false;
    }
}
