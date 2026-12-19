package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgwt extends zzhbo implements zzhdf {
    private static final zzgwt zza = null;
    private static volatile zzhdm zzb;
    private int zzc;
    private zzgwh zzd;
    private int zze;
    private int zzf;
    private int zzg;

    static {
        zzgwt r0 = new zzgwt();
        zza = r0;
        zzhbo.zzca(zzgwt.class, r0);
    }

    private zzgwt() {
    }

    public static zzgws zze() {
        return (zzgws) zza.zzaZ();
    }

    static /* synthetic */ zzgwt zzf() {
        return zza;
    }

    static /* synthetic */ void zzh(zzgwt r0, zzgwh r1) {
        r1.getClass();
        r0.zzd = r1;
        r0.zzc |= 1;
    }

    static /* synthetic */ void zzi(zzgwt r0, zzgxn r1) {
        r0.zzg = r1.zza();
    }

    static /* synthetic */ void zzj(zzgwt r0, zzgwj r1) {
        r0.zze = r1.zza();
    }

    static /* synthetic */ void zzk(zzgwt r0, int r1) {
        r0.zzf = r1;
    }

    public final int zza() {
        return this.zzf;
    }

    public final zzgwh zzc() {
        zzgwh r0 = this.zzd;
        if (r0 == null) goto L5;
        return r0;
    L5:
        return zzgwh.zze();
    }

    public final zzgwj zzd() {
        zzgwj r0 = zzgwj.zzb(this.zze);
        if (r0 == null) goto L5;
        return r0;
    L5:
        return zzgwj.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzhbo
    protected final Object zzde(zzhbn r2, Object r3, Object r4) {
        zzhbn r5 = zzhbn.zza;
        zzgwq r6 = null;
        switch(r2.ordinal()) {
            case 0: goto L29;
            case 1: goto L27;
            case 2: goto L26;
            case 3: goto L24;
            case 4: goto L22;
            case 5: goto L20;
            case 6: goto L6;
            default: goto L5;
        };
    L6:
        zzhdm r7 = zzb;
        if (r7 == null) goto L9;
    L18:
        return r7;
    L9:
        monitor-enter(zzgwt.class);
        r7 = zzb;     // Catch: Throwable -> L15
        if (r7 != null) goto L13;
        r7 = new zzhbj(zza);     // Catch: Throwable -> L15
        zzb = r7;     // Catch: Throwable -> L15
    L13:
        monitor-exit(zzgwt.class);     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        throw th;
    L27:
        return null;
    L5:
        throw new UnsupportedOperationException();
    L20:
        return zza;
    L22:
        return new zzgws(r6);
    L24:
        return new zzgwt();
    L26:
        return zzhbo.zzbR(zza, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002\f\u0003\u000b\u0004\f", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
    L29:
        return (byte) 1;
    }

    public final zzgxn zzg() {
        zzgxn r0 = zzgxn.zzb(this.zzg);
        if (r0 == null) goto L5;
        return r0;
    L5:
        return zzgxn.zzf;
    }

    public final boolean zzl() {
        if ((this.zzc & 1) == 0) goto L5;
        return true;
    L5:
        return false;
    }
}
