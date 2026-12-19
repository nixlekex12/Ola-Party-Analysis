package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public final class zzgwp extends zzhbo implements zzhdf {
    private static final zzgwp zza = null;
    private static volatile zzhdm zzb;
    private String zzc;
    private String zzd;
    private int zze;
    private boolean zzf;
    private String zzg;

    static {
        zzgwp r0 = new zzgwp();
        zza = r0;
        zzhbo.zzca(zzgwp.class, r0);
    }

    private zzgwp() {
        this.zzc = "";
        this.zzd = "";
        this.zzg = "";
    }

    static /* synthetic */ zzgwp zza() {
        return zza;
    }

    @Override // com.google.android.gms.internal.ads.zzhbo
    protected final Object zzde(zzhbn r2, Object r3, Object r4) {
        zzhbn r5 = zzhbn.zza;
        zzgwn r6 = null;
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
        monitor-enter(zzgwp.class);
        r7 = zzb;     // Catch: Throwable -> L15
        if (r7 != null) goto L13;
        r7 = new zzhbj(zza);     // Catch: Throwable -> L15
        zzb = r7;     // Catch: Throwable -> L15
    L13:
        monitor-exit(zzgwp.class);     // Catch: Throwable -> L15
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
        return new zzgwo(r6);
    L24:
        return new zzgwp();
    L26:
        return zzhbo.zzbR(zza, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003\u000b\u0004\u0007\u0005Ȉ", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
    L29:
        return (byte) 1;
    }
}
