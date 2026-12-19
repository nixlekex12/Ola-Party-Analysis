package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzajp {
    public final int zza;
    public int zzb;
    public int zzc;
    public long zzd;
    private final boolean zze;
    private final zzfu zzf;
    private final zzfu zzg;
    private int zzh;
    private int zzi;

    public zzajp(zzfu r1, zzfu r2, boolean r3) throws zzch {
        this.zzg = r1;
        this.zzf = r2;
        this.zze = r3;
        r2.zzK(12);
        this.zza = r2.zzp();
        r1.zzK(12);
        this.zzi = r1.zzp();
        boolean r4 = true;
        if (r1.zzg() == 1) goto L6;
        r4 = false;
    L6:
        zzady.zzb(r4, "first_chunk must be 1");
        this.zzb = -1;
    }

    public final boolean zza() {
        int r0 = this.zzb + 1;
        this.zzb = r0;
        if (r0 != this.zza) goto L7;
        return false;
    L7:
        if (this.zze == false) goto L9;
        long r2 = this.zzf.zzv();
    L10:
        this.zzd = r2;
        if (this.zzb != this.zzh) goto L16;
        this.zzc = this.zzg.zzp();
        this.zzg.zzL(4);
        int r3 = -1;
        int r1 = this.zzi - 1;
        this.zzi = r1;
        if (r1 <= 0) goto L15;
        r3 = (-1) + this.zzg.zzp();
    L15:
        this.zzh = r3;
    L16:
        return true;
    L9:
        r2 = this.zzf.zzu();
        goto L10
    }
}
