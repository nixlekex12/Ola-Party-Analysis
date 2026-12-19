package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
public final class zzes extends zzkc implements zzlk {
    private static final zzes zza = null;
    private int zze;
    private int zzf;
    private String zzg;
    private zzel zzh;
    private boolean zzi;
    private boolean zzj;
    private boolean zzk;

    static {
        zzes r0 = new zzes();
        zza = r0;
        zzkc.zzbM(zzes.class, r0);
    }

    private zzes() {
        this.zzg = "";
    }

    public static zzer zzc() {
        return (zzer) zza.zzbA();
    }

    static /* synthetic */ zzes zzd() {
        return zza;
    }

    static /* synthetic */ void zzf(zzes r1, String r2) {
        r1.zze |= 2;
        r1.zzg = r2;
    }

    public final int zza() {
        return this.zzf;
    }

    public final zzel zzb() {
        zzel r0 = this.zzh;
        if (r0 == null) goto L5;
        return r0;
    L5:
        return zzel.zzb();
    }

    public final String zze() {
        return this.zzg;
    }

    public final boolean zzg() {
        return this.zzi;
    }

    public final boolean zzh() {
        return this.zzj;
    }

    public final boolean zzi() {
        return this.zzk;
    }

    public final boolean zzj() {
        if ((this.zze & 1) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean zzk() {
        if ((this.zze & 32) == 0) goto L6;
        return true;
    L6:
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
        return new zzer(r10);
    L16:
        return new zzes();
    L18:
        return zzkc.zzbL(zza, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0003ဉ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဇ\u0005", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
    L20:
        return (byte) 1;
    }
}
