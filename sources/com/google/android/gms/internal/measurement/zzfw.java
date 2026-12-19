package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfw extends zzkc implements zzlk {
    private static final zzfw zza = null;
    private int zze;
    private String zzf;
    private String zzg;
    private long zzh;
    private float zzi;
    private double zzj;
    private zzkj zzk;

    static {
        zzfw r0 = new zzfw();
        zza = r0;
        zzkc.zzbM(zzfw.class, r0);
    }

    private zzfw() {
        this.zzf = "";
        this.zzg = "";
        this.zzk = zzkc.zzbG();
    }

    public static zzfv zze() {
        return (zzfv) zza.zzbA();
    }

    static /* synthetic */ zzfw zzf() {
        return zza;
    }

    static /* synthetic */ void zzj(zzfw r1, String r2) {
        r2.getClass();
        r1.zze |= 1;
        r1.zzf = r2;
    }

    static /* synthetic */ void zzk(zzfw r1, String r2) {
        r2.getClass();
        r1.zze |= 2;
        r1.zzg = r2;
    }

    static /* synthetic */ void zzm(zzfw r1) {
        r1.zze &= -3;
        r1.zzg = zza.zzg;
    }

    static /* synthetic */ void zzn(zzfw r1, long r2) {
        r1.zze |= 4;
        r1.zzh = r2;
    }

    static /* synthetic */ void zzo(zzfw r2) {
        r2.zze &= -5;
        r2.zzh = 0;
    }

    static /* synthetic */ void zzp(zzfw r1, double r2) {
        r1.zze |= 16;
        r1.zzj = r2;
    }

    static /* synthetic */ void zzq(zzfw r2) {
        r2.zze &= -17;
        r2.zzj = 0.0d;
    }

    static /* synthetic */ void zzr(zzfw r0, zzfw r1) {
        r1.getClass();
        r0.zzz();
        r0.zzk.add(r1);
    }

    static /* synthetic */ void zzs(zzfw r0, Iterable r1) {
        r0.zzz();
        zzil.zzbw(r1, r0.zzk);
    }

    static /* synthetic */ void zzt(zzfw r1) {
        r1.zzk = zzkc.zzbG();
    }

    private final void zzz() {
        zzkj r0 = this.zzk;
        if (r0.zzc() == true) goto L6;
        this.zzk = zzkc.zzbH(r0);
        return;
    }

    public final double zza() {
        return this.zzj;
    }

    public final float zzb() {
        return this.zzi;
    }

    public final int zzc() {
        return this.zzk.size();
    }

    public final long zzd() {
        return this.zzh;
    }

    public final String zzg() {
        return this.zzf;
    }

    public final String zzh() {
        return this.zzg;
    }

    public final List zzi() {
        return this.zzk;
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
        return new zzfv(r10);
    L16:
        return new zzfw();
    L18:
        return zzkc.zzbL(zza, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဂ\u0002\u0004ခ\u0003\u0005က\u0004\u0006\u001b", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", zzfw.class});
    L20:
        return (byte) 1;
    }

    public final boolean zzu() {
        if ((this.zze & 16) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean zzv() {
        if ((this.zze & 8) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean zzw() {
        if ((this.zze & 4) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean zzx() {
        if ((this.zze & 1) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean zzy() {
        if ((this.zze & 2) == 0) goto L6;
        return true;
    L6:
        return false;
    }
}
