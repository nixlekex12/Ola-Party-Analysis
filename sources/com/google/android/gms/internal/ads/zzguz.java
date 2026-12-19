package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzguz extends zzhbo implements zzhdf {
    private static final zzguz zza = null;
    private static volatile zzhdm zzb;
    private int zzc;

    static {
        zzguz r0 = new zzguz();
        zza = r0;
        zzhbo.zzca(zzguz.class, r0);
    }

    private zzguz() {
    }

    public static zzguy zzc() {
        return (zzguy) zza.zzaZ();
    }

    static /* synthetic */ zzguz zzd() {
        return zza;
    }

    public static zzguz zze() {
        return zza;
    }

    static /* synthetic */ void zzf(zzguz r0, int r1) {
        r0.zzc = r1;
    }

    public final int zza() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzhbo
    protected final Object zzde(zzhbn r1, Object r2, Object r3) {
        zzhbn r4 = zzhbn.zza;
        zzgux r5 = null;
        switch(r1.ordinal()) {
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
        zzhdm r6 = zzb;
        if (r6 == null) goto L9;
    L18:
        return r6;
    L9:
        monitor-enter(zzguz.class);
        r6 = zzb;     // Catch: Throwable -> L15
        if (r6 != null) goto L13;
        r6 = new zzhbj(zza);     // Catch: Throwable -> L15
        zzb = r6;     // Catch: Throwable -> L15
    L13:
        monitor-exit(zzguz.class);     // Catch: Throwable -> L15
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
        return new zzguy(r5);
    L24:
        return new zzguz();
    L26:
        return zzhbo.zzbR(zza, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u000b", new Object[]{"zzc"});
    L29:
        return (byte) 1;
    }
}
