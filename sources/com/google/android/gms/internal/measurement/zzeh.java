package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzeh extends zzkc implements zzlk {
    private static final zzeh zza = null;
    private int zze;
    private int zzf;
    private zzkj zzg;
    private zzkj zzh;
    private boolean zzi;
    private boolean zzj;

    static {
        zzeh r0 = new zzeh();
        zza = r0;
        zzkc.zzbM(zzeh.class, r0);
    }

    private zzeh() {
        this.zzg = zzkc.zzbG();
        this.zzh = zzkc.zzbG();
    }

    static /* synthetic */ zzeh zzd() {
        return zza;
    }

    static /* synthetic */ void zzi(zzeh r2, int r3, zzes r4) {
        r4.getClass();
        zzkj r0 = r2.zzg;
        if (r0.zzc() == true) goto L5;
        r2.zzg = zzkc.zzbH(r0);
    L5:
        r2.zzg.set(r3, r4);
    }

    static /* synthetic */ void zzj(zzeh r2, int r3, zzej r4) {
        r4.getClass();
        zzkj r0 = r2.zzh;
        if (r0.zzc() == true) goto L5;
        r2.zzh = zzkc.zzbH(r0);
    L5:
        r2.zzh.set(r3, r4);
    }

    public final int zza() {
        return this.zzf;
    }

    public final int zzb() {
        return this.zzh.size();
    }

    public final int zzc() {
        return this.zzg.size();
    }

    public final zzej zze(int r2) {
        return (zzej) this.zzh.get(r2);
    }

    public final zzes zzf(int r2) {
        return (zzes) this.zzg.get(r2);
    }

    public final List zzg() {
        return this.zzh;
    }

    public final List zzh() {
        return this.zzg;
    }

    public final boolean zzk() {
        if ((this.zze & 1) == 0) goto L5;
        return true;
    L5:
        return false;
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
        return new zzeg(r10);
    L16:
        return new zzeh();
    L18:
        return zzkc.zzbL(zza, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001င\u0000\u0002\u001b\u0003\u001b\u0004ဇ\u0001\u0005ဇ\u0002", new Object[]{"zze", "zzf", "zzg", zzes.class, "zzh", zzej.class, "zzi", "zzj"});
    L20:
        return (byte) 1;
    }
}
