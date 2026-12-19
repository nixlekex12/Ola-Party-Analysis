package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzhfo extends zzhbo implements zzhdf {
    private static final zzhfo zza = null;
    private static volatile zzhdm zzb;
    private int zzc;
    private long zzd;
    private long zze;

    static {
        zzhfo r0 = new zzhfo();
        zza = r0;
        zzhbo.zzca(zzhfo.class, r0);
    }

    private zzhfo() {
    }

    public static zzhfn zzc() {
        return (zzhfn) zza.zzaZ();
    }

    static /* synthetic */ zzhfo zze() {
        return zza;
    }

    static /* synthetic */ void zzf(zzhfo r0, int r1) {
        r0.zzc = r1;
    }

    static /* synthetic */ void zzg(zzhfo r0, long r1) {
        r0.zzd = r1;
    }

    static /* synthetic */ void zzh(zzhfo r0, long r1) {
        r0.zze = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzhbo
    protected final Object zzde(zzhbn r2, Object r3, Object r4) {
        zzhbn r5 = zzhbn.zza;
        zzhfm r6 = null;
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
        monitor-enter(zzhfo.class);
        r7 = zzb;     // Catch: Throwable -> L15
        if (r7 != null) goto L13;
        r7 = new zzhbj(zza);     // Catch: Throwable -> L15
        zzb = r7;     // Catch: Throwable -> L15
    L13:
        monitor-exit(zzhfo.class);     // Catch: Throwable -> L15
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
        return new zzhfn(r6);
    L24:
        return new zzhfo();
    L26:
        return zzhbo.zzbR(zza, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u0004\u0002\u0002\u0003\u0002", new Object[]{"zzc", "zzd", "zze"});
    L29:
        return (byte) 1;
    }
}
