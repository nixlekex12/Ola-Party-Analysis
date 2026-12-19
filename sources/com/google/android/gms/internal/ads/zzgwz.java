package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgwz extends zzhbo implements zzhdf {
    private static final zzgwz zza = null;
    private static volatile zzhdm zzb;
    private int zzc;
    private zzhca zzd;

    static {
        zzgwz r0 = new zzgwz();
        zza = r0;
        zzhbo.zzca(zzgwz.class, r0);
    }

    private zzgwz() {
        this.zzd = zzhbo.zzbK();
    }

    public static zzgww zza() {
        return (zzgww) zza.zzaZ();
    }

    static /* synthetic */ zzgwz zzc() {
        return zza;
    }

    static /* synthetic */ void zzd(zzgwz r0, int r1) {
        r0.zzc = r1;
    }

    static /* synthetic */ void zze(zzgwz r2, zzgwy r3) {
        r3.getClass();
        zzhca r0 = r2.zzd;
        if (r0.zzc() == true) goto L5;
        r2.zzd = zzhbo.zzbL(r0);
    L5:
        r2.zzd.add(r3);
    }

    @Override // com.google.android.gms.internal.ads.zzhbo
    protected final Object zzde(zzhbn r2, Object r3, Object r4) {
        zzhbn r5 = zzhbn.zza;
        zzgwv r6 = null;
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
        monitor-enter(zzgwz.class);
        r7 = zzb;     // Catch: Throwable -> L15
        if (r7 != null) goto L13;
        r7 = new zzhbj(zza);     // Catch: Throwable -> L15
        zzb = r7;     // Catch: Throwable -> L15
    L13:
        monitor-exit(zzgwz.class);     // Catch: Throwable -> L15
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
        return new zzgww(r6);
    L24:
        return new zzgwz();
    L26:
        return zzhbo.zzbR(zza, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"zzc", "zzd", zzgwy.class});
    L29:
        return (byte) 1;
    }
}
