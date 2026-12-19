package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgj extends zzkc implements zzlk {
    private static final zzgj zza = null;
    private int zze;
    private int zzf;
    private zzki zzg;

    static {
        zzgj r0 = new zzgj();
        zza = r0;
        zzkc.zzbM(zzgj.class, r0);
    }

    private zzgj() {
        this.zzg = zzkc.zzbE();
    }

    public static zzgi zzd() {
        return (zzgi) zza.zzbA();
    }

    static /* synthetic */ zzgj zze() {
        return zza;
    }

    static /* synthetic */ void zzg(zzgj r1, int r2) {
        r1.zze |= 1;
        r1.zzf = r2;
    }

    static /* synthetic */ void zzh(zzgj r2, Iterable r3) {
        zzki r0 = r2.zzg;
        if (r0.zzc() == true) goto L5;
        r2.zzg = zzkc.zzbF(r0);
    L5:
        zzil.zzbw(r3, r2.zzg);
    }

    public final int zza() {
        return this.zzg.size();
    }

    public final int zzb() {
        return this.zzf;
    }

    public final long zzc(int r3) {
        return this.zzg.zza(r3);
    }

    public final List zzf() {
        return this.zzg;
    }

    public final boolean zzi() {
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
        return new zzgi(r7);
    L17:
        return new zzgj();
    L19:
        return zzkc.zzbL(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001င\u0000\u0002\u0014", new Object[]{"zze", "zzf", "zzg"});
    L21:
        return (byte) 1;
    }
}
