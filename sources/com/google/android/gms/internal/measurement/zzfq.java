package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfq extends zzkc implements zzlk {
    private static final zzfq zza = null;
    private int zze;
    private int zzf;
    private long zzg;

    static {
        zzfq r0 = new zzfq();
        zza = r0;
        zzkc.zzbM(zzfq.class, r0);
    }

    private zzfq() {
    }

    public static zzfp zzc() {
        return (zzfp) zza.zzbA();
    }

    static /* synthetic */ zzfq zzd() {
        return zza;
    }

    static /* synthetic */ void zze(zzfq r1, int r2) {
        r1.zze |= 1;
        r1.zzf = r2;
    }

    static /* synthetic */ void zzf(zzfq r1, long r2) {
        r1.zze |= 2;
        r1.zzg = r2;
    }

    public final int zza() {
        return this.zzf;
    }

    public final long zzb() {
        return this.zzg;
    }

    public final boolean zzg() {
        if ((this.zze & 2) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean zzh() {
        if ((this.zze & 1) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.zzkc
    protected final Object zzl(int r3, Object r4, Object r5) {
        int r6 = r3 - 1;
        if (r6 == 0) goto L21;
        if (r6 == 2) goto L19;
        if (r6 == 3) goto L17;
        zzfj r7 = null;
        if (r6 == 4) goto L15;
        if (r6 == 5) goto L13;
        return null;
    L13:
        return zza;
    L15:
        return new zzfp(r7);
    L17:
        return new zzfq();
    L19:
        return zzkc.zzbL(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002ဂ\u0001", new Object[]{"zze", "zzf", "zzg"});
    L21:
        return (byte) 1;
    }
}
