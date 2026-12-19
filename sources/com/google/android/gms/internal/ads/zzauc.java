package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzauc extends zzhbo implements zzhdf {
    private static final zzauc zza = null;
    private static volatile zzhdm zzb;
    private int zzc;
    private long zzd;
    private int zze;
    private int zzf;

    static {
        zzauc r0 = new zzauc();
        zza = r0;
        zzhbo.zzca(zzauc.class, r0);
    }

    private zzauc() {
        this.zzd = -1;
        this.zze = 1000;
        this.zzf = 1000;
    }

    static /* synthetic */ zzauc zza() {
        return zza;
    }

    @Override // com.google.android.gms.internal.ads.zzhbo
    protected final Object zzde(zzhbn r2, Object r3, Object r4) {
        zzhbn r5 = zzhbn.zza;
        zzato r6 = null;
        switch(r2.ordinal()) {
            case 0: goto L29;
            case 1: goto L27;
            case 2: goto L25;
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
        monitor-enter(zzauc.class);
        r7 = zzb;     // Catch: Throwable -> L15
        if (r7 != null) goto L13;
        r7 = new zzhbj(zza);     // Catch: Throwable -> L15
        zzb = r7;     // Catch: Throwable -> L15
    L13:
        monitor-exit(zzauc.class);     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        throw th;
    L25:
        zzhbu r8 = zzavb.zza;
        return zzhbo.zzbR(zza, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဂ\u0000\u0002᠌\u0001\u0003᠌\u0002", new Object[]{"zzc", "zzd", "zze", r8, "zzf", r8});
    L27:
        return null;
    L5:
        throw new UnsupportedOperationException();
    L20:
        return zza;
    L22:
        return new zzaub(r6);
    L24:
        return new zzauc();
    L29:
        return (byte) 1;
    }
}
