package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaul extends zzhbo implements zzhdf {
    private static final zzaul zza = null;
    private static volatile zzhdm zzb;
    private int zzc;
    private int zzd;
    private long zze;

    static {
        zzaul r0 = new zzaul();
        zza = r0;
        zzhbo.zzca(zzaul.class, r0);
    }

    private zzaul() {
        this.zze = -1;
    }

    static /* synthetic */ zzaul zza() {
        return zza;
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
        monitor-enter(zzaul.class);
        r7 = zzb;     // Catch: Throwable -> L15
        if (r7 != null) goto L13;
        r7 = new zzhbj(zza);     // Catch: Throwable -> L15
        zzb = r7;     // Catch: Throwable -> L15
    L13:
        monitor-exit(zzaul.class);     // Catch: Throwable -> L15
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
        return new zzauk(r6);
    L24:
        return new zzaul();
    L26:
        return zzhbo.zzbR(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဂ\u0001", new Object[]{"zzc", "zzd", zzatw.zza, "zze"});
    L29:
        return (byte) 1;
    }
}
