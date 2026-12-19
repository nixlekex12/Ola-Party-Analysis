package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgh extends zzkc implements zzlk {
    private static final zzgh zza = null;
    private zzki zze;
    private zzki zzf;
    private zzkj zzg;
    private zzkj zzh;

    static {
        zzgh r0 = new zzgh();
        zza = r0;
        zzkc.zzbM(zzgh.class, r0);
    }

    private zzgh() {
        this.zze = zzkc.zzbE();
        this.zzf = zzkc.zzbE();
        this.zzg = zzkc.zzbG();
        this.zzh = zzkc.zzbG();
    }

    public static zzgg zzf() {
        return (zzgg) zza.zzbA();
    }

    static /* synthetic */ zzgh zzg() {
        return zza;
    }

    public static zzgh zzh() {
        return zza;
    }

    static /* synthetic */ void zzo(zzgh r2, Iterable r3) {
        zzki r0 = r2.zze;
        if (r0.zzc() == true) goto L5;
        r2.zze = zzkc.zzbF(r0);
    L5:
        zzil.zzbw(r3, r2.zze);
    }

    static /* synthetic */ void zzp(zzgh r1) {
        r1.zze = zzkc.zzbE();
    }

    static /* synthetic */ void zzq(zzgh r2, Iterable r3) {
        zzki r0 = r2.zzf;
        if (r0.zzc() == true) goto L5;
        r2.zzf = zzkc.zzbF(r0);
    L5:
        zzil.zzbw(r3, r2.zzf);
    }

    static /* synthetic */ void zzr(zzgh r1) {
        r1.zzf = zzkc.zzbE();
    }

    static /* synthetic */ void zzs(zzgh r0, Iterable r1) {
        r0.zzw();
        zzil.zzbw(r1, r0.zzg);
    }

    static /* synthetic */ void zzt(zzgh r0, int r1) {
        r0.zzw();
        r0.zzg.remove(r1);
    }

    static /* synthetic */ void zzu(zzgh r0, Iterable r1) {
        r0.zzx();
        zzil.zzbw(r1, r0.zzh);
    }

    static /* synthetic */ void zzv(zzgh r0, int r1) {
        r0.zzx();
        r0.zzh.remove(r1);
    }

    private final void zzw() {
        zzkj r0 = this.zzg;
        if (r0.zzc() == true) goto L6;
        this.zzg = zzkc.zzbH(r0);
        return;
    }

    private final void zzx() {
        zzkj r0 = this.zzh;
        if (r0.zzc() == true) goto L6;
        this.zzh = zzkc.zzbH(r0);
        return;
    }

    public final int zza() {
        return this.zzg.size();
    }

    public final int zzb() {
        return this.zzf.size();
    }

    public final int zzc() {
        return this.zzh.size();
    }

    public final int zzd() {
        return this.zze.size();
    }

    public final zzfq zze(int r2) {
        return (zzfq) this.zzg.get(r2);
    }

    public final zzgj zzi(int r2) {
        return (zzgj) this.zzh.get(r2);
    }

    public final List zzj() {
        return this.zzg;
    }

    public final List zzk() {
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
        return new zzgg(r10);
    L16:
        return new zzgh();
    L18:
        return zzkc.zzbL(zza, "\u0001\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0004\u0000\u0001\u0015\u0002\u0015\u0003\u001b\u0004\u001b", new Object[]{"zze", "zzf", "zzg", zzfq.class, "zzh", zzgj.class});
    L20:
        return (byte) 1;
    }

    public final List zzm() {
        return this.zzh;
    }

    public final List zzn() {
        return this.zze;
    }
}
