package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzada {
    private final long zza;
    private final long zzb;
    private final long zzc;
    private long zzd;
    private long zze;
    private long zzf;
    private long zzg;
    private long zzh;

    protected zzada(long r14, long r16, long r18, long r20, long r22, long r24, long r26) {
        this.zza = r14;
        this.zzb = r16;
        this.zze = r20;
        this.zzf = r22;
        this.zzg = r24;
        this.zzc = r26;
        this.zzh = zzf(r16, 0, r20, r22, r24, r26);
    }

    static /* synthetic */ long zza(zzada r2) {
        return r2.zzg;
    }

    static /* synthetic */ long zzb(zzada r2) {
        return r2.zzf;
    }

    static /* synthetic */ long zzc(zzada r2) {
        return r2.zzh;
    }

    static /* synthetic */ long zzd(zzada r2) {
        return r2.zza;
    }

    static /* synthetic */ long zze(zzada r2) {
        return r2.zzb;
    }

    protected static long zzf(long r10, long r12, long r14, long r16, long r18, long r20) {
        if ((r16 + 1) < r18) goto L5;
        return r16;
    L5:
        if ((1 + r12) >= r14) goto L10;
        long r2 = (long) ((r10 - r12) * ((r18 - r16) / (r14 - r12)));
        return Math.max(r16, Math.min(((r16 + r2) - r20) - (r2 / 20), r18 - 1));
    L10:
        return r16;
    }

    static /* bridge */ /* synthetic */ void zzg(zzada r0, long r1, long r3) {
        r0.zze = r1;
        r0.zzg = r3;
        r0.zzi();
    }

    static /* bridge */ /* synthetic */ void zzh(zzada r0, long r1, long r3) {
        r0.zzd = r1;
        r0.zzf = r3;
        r0.zzi();
    }

    private final void zzi() {
        this.zzh = zzf(this.zzb, this.zzd, this.zze, this.zzf, this.zzg, this.zzc);
    }
}
