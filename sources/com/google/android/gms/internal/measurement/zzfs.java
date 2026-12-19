package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfs extends zzkc implements zzlk {
    private static final zzfs zza = null;
    private int zze;
    private zzkj zzf;
    private String zzg;
    private long zzh;
    private long zzi;
    private int zzj;

    static {
        zzfs r0 = new zzfs();
        zza = r0;
        zzkc.zzbM(zzfs.class, r0);
    }

    private zzfs() {
        this.zzf = zzkc.zzbG();
        this.zzg = "";
    }

    public static zzfr zze() {
        return (zzfr) zza.zzbA();
    }

    static /* synthetic */ zzfs zzf() {
        return zza;
    }

    static /* synthetic */ void zzj(zzfs r0, int r1, zzfw r2) {
        r2.getClass();
        r0.zzv();
        r0.zzf.set(r1, r2);
    }

    static /* synthetic */ void zzk(zzfs r0, zzfw r1) {
        r1.getClass();
        r0.zzv();
        r0.zzf.add(r1);
    }

    static /* synthetic */ void zzm(zzfs r0, Iterable r1) {
        r0.zzv();
        zzil.zzbw(r1, r0.zzf);
    }

    static /* synthetic */ void zzn(zzfs r1) {
        r1.zzf = zzkc.zzbG();
    }

    static /* synthetic */ void zzo(zzfs r0, int r1) {
        r0.zzv();
        r0.zzf.remove(r1);
    }

    static /* synthetic */ void zzp(zzfs r1, String r2) {
        r2.getClass();
        r1.zze |= 1;
        r1.zzg = r2;
    }

    static /* synthetic */ void zzq(zzfs r1, long r2) {
        r1.zze |= 2;
        r1.zzh = r2;
    }

    static /* synthetic */ void zzr(zzfs r1, long r2) {
        r1.zze |= 4;
        r1.zzi = r2;
    }

    private final void zzv() {
        zzkj r0 = this.zzf;
        if (r0.zzc() == true) goto L6;
        this.zzf = zzkc.zzbH(r0);
        return;
    }

    public final int zza() {
        return this.zzj;
    }

    public final int zzb() {
        return this.zzf.size();
    }

    public final long zzc() {
        return this.zzi;
    }

    public final long zzd() {
        return this.zzh;
    }

    public final zzfw zzg(int r2) {
        return (zzfw) this.zzf.get(r2);
    }

    public final String zzh() {
        return this.zzg;
    }

    public final List zzi() {
        return this.zzf;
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
        return new zzfr(r10);
    L16:
        return new zzfs();
    L18:
        return zzkc.zzbL(zza, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဂ\u0001\u0004ဂ\u0002\u0005င\u0003", new Object[]{"zze", "zzf", zzfw.class, "zzg", "zzh", "zzi", "zzj"});
    L20:
        return (byte) 1;
    }

    public final boolean zzs() {
        if ((this.zze & 8) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean zzt() {
        if ((this.zze & 4) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean zzu() {
        if ((this.zze & 2) == 0) goto L6;
        return true;
    L6:
        return false;
    }
}
