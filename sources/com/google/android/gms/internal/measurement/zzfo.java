package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfo extends zzkc implements zzlk {
    private static final zzfo zza = null;
    private int zze;
    private int zzf;
    private zzgh zzg;
    private zzgh zzh;
    private boolean zzi;

    static {
        zzfo r0 = new zzfo();
        zza = r0;
        zzkc.zzbM(zzfo.class, r0);
    }

    private zzfo() {
    }

    public static zzfn zzb() {
        return (zzfn) zza.zzbA();
    }

    static /* synthetic */ zzfo zzc() {
        return zza;
    }

    static /* synthetic */ void zzf(zzfo r1, int r2) {
        r1.zze |= 1;
        r1.zzf = r2;
    }

    static /* synthetic */ void zzg(zzfo r0, zzgh r1) {
        r1.getClass();
        r0.zzg = r1;
        r0.zze |= 2;
    }

    static /* synthetic */ void zzh(zzfo r0, zzgh r1) {
        r0.zzh = r1;
        r0.zze |= 4;
    }

    static /* synthetic */ void zzi(zzfo r1, boolean r2) {
        r1.zze |= 8;
        r1.zzi = r2;
    }

    public final int zza() {
        return this.zzf;
    }

    public final zzgh zzd() {
        zzgh r0 = this.zzg;
        if (r0 == null) goto L5;
        return r0;
    L5:
        return zzgh.zzh();
    }

    public final zzgh zze() {
        zzgh r0 = this.zzh;
        if (r0 == null) goto L5;
        return r0;
    L5:
        return zzgh.zzh();
    }

    public final boolean zzj() {
        return this.zzi;
    }

    public final boolean zzk() {
        if ((this.zze & 1) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.zzkc
    protected final Object zzl(int r5, Object r6, Object r7) {
        int r8 = r5 - 1;
        if (r8 == 0) goto L20;
        if (r8 == 2) goto L18;
        if (r8 == 3) goto L16;
        zzfj r9 = null;
        if (r8 == 4) goto L14;
        if (r8 == 5) goto L12;
        return null;
    L12:
        return zza;
    L14:
        return new zzfn(r9);
    L16:
        return new zzfo();
    L18:
        return zzkc.zzbL(zza, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001င\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဇ\u0003", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
    L20:
        return (byte) 1;
    }

    public final boolean zzm() {
        if ((this.zze & 8) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean zzn() {
        if ((this.zze & 4) == 0) goto L6;
        return true;
    L6:
        return false;
    }
}
