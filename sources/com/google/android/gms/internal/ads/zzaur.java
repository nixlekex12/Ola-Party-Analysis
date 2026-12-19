package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaur extends zzhbo implements zzhdf {
    private static final zzaur zza = null;
    private static volatile zzhdm zzb;
    private int zzc;
    private long zzd;
    private long zze;
    private long zzf;
    private long zzg;
    private long zzh;
    private long zzi;
    private long zzj;
    private long zzk;

    static {
        zzaur r0 = new zzaur();
        zza = r0;
        zzhbo.zzca(zzaur.class, r0);
    }

    private zzaur() {
        this.zzd = -1;
        this.zze = -1;
        this.zzf = -1;
        this.zzg = -1;
        this.zzh = -1;
        this.zzi = -1;
        this.zzj = -1;
        this.zzk = -1;
    }

    public static zzauq zza() {
        return (zzauq) zza.zzaZ();
    }

    static /* synthetic */ zzaur zzc() {
        return zza;
    }

    static /* synthetic */ void zzd(zzaur r1, long r2) {
        r1.zzc |= 1;
        r1.zzd = r2;
    }

    static /* synthetic */ void zze(zzaur r1, long r2) {
        r1.zzc |= 4;
        r1.zzf = r2;
    }

    static /* synthetic */ void zzf(zzaur r1, long r2) {
        r1.zzc |= 8;
        r1.zzg = r2;
    }

    static /* synthetic */ void zzg(zzaur r1, long r2) {
        r1.zzc |= 16;
        r1.zzh = r2;
    }

    static /* synthetic */ void zzh(zzaur r1, long r2) {
        r1.zzc |= 32;
        r1.zzi = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzhbo
    protected final Object zzde(zzhbn r2, Object r3, Object r4) {
        zzhbn r5 = zzhbn.zza;
        zzato r6 = null;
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
        monitor-enter(zzaur.class);
        r7 = zzb;     // Catch: Throwable -> L15
        if (r7 != null) goto L13;
        r7 = new zzhbj(zza);     // Catch: Throwable -> L15
        zzb = r7;     // Catch: Throwable -> L15
    L13:
        monitor-exit(zzaur.class);     // Catch: Throwable -> L15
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
        return new zzauq(r6);
    L24:
        return new zzaur();
    L26:
        return zzhbo.zzbR(zza, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004ဂ\u0003\u0005ဂ\u0004\u0006ဂ\u0005\u0007ဂ\u0006\bဂ\u0007", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
    L29:
        return (byte) 1;
    }
}
