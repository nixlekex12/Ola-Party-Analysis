package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzej extends zzkc implements zzlk {
    private static final zzej zza = null;
    private int zze;
    private int zzf;
    private String zzg;
    private zzkj zzh;
    private boolean zzi;
    private zzeq zzj;
    private boolean zzk;
    private boolean zzl;
    private boolean zzm;

    static {
        zzej r0 = new zzej();
        zza = r0;
        zzkc.zzbM(zzej.class, r0);
    }

    private zzej() {
        this.zzg = "";
        this.zzh = zzkc.zzbG();
    }

    public static zzei zzc() {
        return (zzei) zza.zzbA();
    }

    static /* synthetic */ zzej zzd() {
        return zza;
    }

    static /* synthetic */ void zzi(zzej r1, String r2) {
        r1.zze |= 2;
        r1.zzg = r2;
    }

    static /* synthetic */ void zzj(zzej r2, int r3, zzel r4) {
        r4.getClass();
        zzkj r0 = r2.zzh;
        if (r0.zzc() == true) goto L5;
        r2.zzh = zzkc.zzbH(r0);
    L5:
        r2.zzh.set(r3, r4);
    }

    public final int zza() {
        return this.zzh.size();
    }

    public final int zzb() {
        return this.zzf;
    }

    public final zzel zze(int r2) {
        return (zzel) this.zzh.get(r2);
    }

    public final zzeq zzf() {
        zzeq r0 = this.zzj;
        if (r0 == null) goto L5;
        return r0;
    L5:
        return zzeq.zzb();
    }

    public final String zzg() {
        return this.zzg;
    }

    public final List zzh() {
        return this.zzh;
    }

    public final boolean zzk() {
        return this.zzk;
    }

    @Override // com.google.android.gms.internal.measurement.zzkc
    protected final Object zzl(int r6, Object r7, Object r8) {
        int r9 = r6 - 1;
        if (r9 == 0) goto L20;
        if (r9 == 2) goto L18;
        if (r9 == 3) goto L16;
        zzef r10 = null;
        if (r9 == 4) goto L14;
        if (r9 == 5) goto L12;
        return null;
    L12:
        return zza;
    L14:
        return new zzei(r10);
    L16:
        return new zzej();
    L18:
        return zzkc.zzbL(zza, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001င\u0000\u0002ဈ\u0001\u0003\u001b\u0004ဇ\u0002\u0005ဉ\u0003\u0006ဇ\u0004\u0007ဇ\u0005\bဇ\u0006", new Object[]{"zze", "zzf", "zzg", "zzh", zzel.class, "zzi", "zzj", "zzk", "zzl", "zzm"});
    L20:
        return (byte) 1;
    }

    public final boolean zzm() {
        return this.zzl;
    }

    public final boolean zzn() {
        return this.zzm;
    }

    public final boolean zzo() {
        if ((this.zze & 8) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean zzp() {
        if ((this.zze & 1) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean zzq() {
        if ((this.zze & 64) == 0) goto L6;
        return true;
    L6:
        return false;
    }
}
