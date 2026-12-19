package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzaoz {
    private final zzaoc zza;
    private final zzgb zzb;
    private final zzft zzc;
    private boolean zzd;
    private boolean zze;
    private boolean zzf;

    public zzaoz(zzaoc r2, zzgb r3) {
        this.zza = r2;
        this.zzb = r3;
        this.zzc = new zzft(new byte[64], 64);
    }

    public final void zza(zzfu r18) throws zzch {
        r18.zzG(this.zzc.zza, 0, 3);
        this.zzc.zzk(0);
        this.zzc.zzm(8);
        this.zzd = this.zzc.zzo();
        this.zze = this.zzc.zzo();
        this.zzc.zzm(6);
        zzft r2 = this.zzc;
        r18.zzG(r2.zza, 0, r2.zzd(8));
        this.zzc.zzk(0);
        if (this.zzd == false) goto L10;
        this.zzc.zzm(4);
        long r5 = this.zzc.zzd(3);
        this.zzc.zzm(1);
        int r3 = this.zzc.zzd(15) << 15;
        this.zzc.zzm(1);
        long r9 = this.zzc.zzd(15);
        this.zzc.zzm(1);
        if (this.zzf == false) goto L7;
    L9:
        long r4 = this.zzb.zzb(((r5 << 30) | ((long) r3)) | r9);
    L11:
        this.zza.zzd(r4, 4);
        this.zza.zza(r18);
        this.zza.zzc();
        return;
    L7:
        if (this.zze == false) goto L9;
        this.zzc.zzm(4);
        long r13 = ((long) this.zzc.zzd(3)) << 30;
        this.zzc.zzm(1);
        int r6 = this.zzc.zzd(15) << 15;
        this.zzc.zzm(1);
        long r12 = this.zzc.zzd(15);
        this.zzc.zzm(1);
        this.zzb.zzb((((long) r6) | r13) | r12);
        this.zzf = true;
        goto L9
    L10:
        r4 = 0;
        goto L11
    }

    public final void zzb() {
        this.zzf = false;
        this.zza.zze();
    }
}
