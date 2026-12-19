package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfnk extends zzhbo implements zzhdf {
    private static final zzfnk zza = null;
    private static volatile zzhdm zzb;
    private zzhca zzc;

    static {
        zzfnk r0 = new zzfnk();
        zza = r0;
        zzhbo.zzca(zzfnk.class, r0);
    }

    private zzfnk() {
        this.zzc = zzhbo.zzbK();
    }

    public static zzfnh zzc() {
        return (zzfnh) zza.zzaZ();
    }

    static /* synthetic */ zzfnk zzd() {
        return zza;
    }

    static /* synthetic */ void zze(zzfnk r1) {
        r1.zzc = zzhbo.zzbK();
    }

    static /* synthetic */ void zzf(zzfnk r2, zzfnj r3) {
        r3.getClass();
        zzhca r0 = r2.zzc;
        if (r0.zzc() == true) goto L5;
        r2.zzc = zzhbo.zzbL(r0);
    L5:
        r2.zzc.add(r3);
    }

    public final int zza() {
        return this.zzc.size();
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
        monitor-enter(zzfnk.class);
        r7 = zzb;     // Catch: Throwable -> L15
        if (r7 != null) goto L13;
        r7 = new zzhbj(zza);     // Catch: Throwable -> L15
        zzb = r7;     // Catch: Throwable -> L15
    L13:
        monitor-exit(zzfnk.class);     // Catch: Throwable -> L15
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
        return new zzfnh(r6);
    L24:
        return new zzfnk();
    L26:
        return zzhbo.zzbR(zza, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzc", zzfnj.class});
    L29:
        return (byte) 1;
    }
}
