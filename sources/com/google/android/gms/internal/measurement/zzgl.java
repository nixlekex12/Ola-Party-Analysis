package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgl extends zzkc implements zzlk {
    private static final zzgl zza = null;
    private int zze;
    private long zzf;
    private String zzg;
    private String zzh;
    private long zzi;
    private float zzj;
    private double zzk;

    static {
        zzgl r0 = new zzgl();
        zza = r0;
        zzkc.zzbM(zzgl.class, r0);
    }

    private zzgl() {
        this.zzg = "";
        this.zzh = "";
    }

    public static zzgk zzd() {
        return (zzgk) zza.zzbA();
    }

    static /* synthetic */ zzgl zze() {
        return zza;
    }

    static /* synthetic */ void zzh(zzgl r1, long r2) {
        r1.zze |= 1;
        r1.zzf = r2;
    }

    static /* synthetic */ void zzi(zzgl r1, String r2) {
        r2.getClass();
        r1.zze |= 2;
        r1.zzg = r2;
    }

    static /* synthetic */ void zzj(zzgl r1, String r2) {
        r2.getClass();
        r1.zze |= 4;
        r1.zzh = r2;
    }

    static /* synthetic */ void zzk(zzgl r1) {
        r1.zze &= -5;
        r1.zzh = zza.zzh;
    }

    static /* synthetic */ void zzm(zzgl r1, long r2) {
        r1.zze |= 8;
        r1.zzi = r2;
    }

    static /* synthetic */ void zzn(zzgl r2) {
        r2.zze &= -9;
        r2.zzi = 0;
    }

    static /* synthetic */ void zzo(zzgl r1, double r2) {
        r1.zze |= 32;
        r1.zzk = r2;
    }

    static /* synthetic */ void zzp(zzgl r2) {
        r2.zze &= -33;
        r2.zzk = 0.0d;
    }

    public final double zza() {
        return this.zzk;
    }

    public final long zzb() {
        return this.zzi;
    }

    public final long zzc() {
        return this.zzf;
    }

    public final String zzf() {
        return this.zzg;
    }

    public final String zzg() {
        return this.zzh;
    }

    @Override // com.google.android.gms.internal.measurement.zzkc
    protected final Object zzl(int r6, Object r7, Object r8) {
        int r9 = r6 - 1;
        if (r9 == 0) goto L20;
        if (r9 == 2) goto L18;
        if (r9 == 3) goto L16;
        zzfj r10 = null;
        if (r9 == 4) goto L14;
        if (r9 == 5) goto L12;
        return null;
    L12:
        return zza;
    L14:
        return new zzgk(r10);
    L16:
        return new zzgl();
    L18:
        return zzkc.zzbL(zza, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u0005ခ\u0004\u0006က\u0005", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
    L20:
        return (byte) 1;
    }

    public final boolean zzq() {
        if ((this.zze & 32) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean zzr() {
        if ((this.zze & 8) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean zzs() {
        if ((this.zze & 1) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean zzt() {
        if ((this.zze & 4) == 0) goto L6;
        return true;
    L6:
        return false;
    }
}
