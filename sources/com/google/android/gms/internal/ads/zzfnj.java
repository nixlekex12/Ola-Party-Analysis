package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfnj extends zzhbo implements zzhdf {
    private static final zzfnj zza = null;
    private static volatile zzhdm zzb;
    private int zzc;
    private zzfnf zzd;

    static {
        zzfnj r0 = new zzfnj();
        zza = r0;
        zzhbo.zzca(zzfnj.class, r0);
    }

    private zzfnj() {
    }

    public static zzfni zza() {
        return (zzfni) zza.zzaZ();
    }

    static /* synthetic */ zzfnj zzc() {
        return zza;
    }

    static /* synthetic */ void zzd(zzfnj r0, zzfnf r1) {
        r1.getClass();
        r0.zzd = r1;
        r0.zzc |= 1;
    }

    @Override // com.google.android.gms.internal.ads.zzhbo
    protected final Object zzde(zzhbn r2, Object r3, Object r4) {
        zzhbn r5 = zzhbn.zza;
        zzfng r6 = null;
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
        monitor-enter(zzfnj.class);
        r7 = zzb;     // Catch: Throwable -> L15
        if (r7 != null) goto L13;
        r7 = new zzhbj(zza);     // Catch: Throwable -> L15
        zzb = r7;     // Catch: Throwable -> L15
    L13:
        monitor-exit(zzfnj.class);     // Catch: Throwable -> L15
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
        return new zzfni(r6);
    L24:
        return new zzfnj();
    L26:
        return zzhbo.zzbR(zza, "\u0000\u0001\u0000\u0001\u0006\u0006\u0001\u0000\u0000\u0000\u0006ဉ\u0000", new Object[]{"zzc", "zzd"});
    L29:
        return (byte) 1;
    }
}
