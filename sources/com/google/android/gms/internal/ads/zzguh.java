package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzguh extends zzhbo implements zzhdf {
    private static final zzguh zza = null;
    private static volatile zzhdm zzb;
    private int zzc;
    private zzgun zzd;
    private zzgvz zze;

    static {
        zzguh r0 = new zzguh();
        zza = r0;
        zzhbo.zzca(zzguh.class, r0);
    }

    private zzguh() {
    }

    public static zzgug zza() {
        return (zzgug) zza.zzaZ();
    }

    static /* synthetic */ zzguh zzc() {
        return zza;
    }

    public static zzguh zzd(zzhac r1, zzhay r2) throws zzhcd {
        return (zzguh) zzhbo.zzbr(zza, r1, r2);
    }

    static /* synthetic */ void zzg(zzguh r0, zzgun r1) {
        r1.getClass();
        r0.zzd = r1;
        r0.zzc |= 1;
    }

    static /* synthetic */ void zzh(zzguh r0, zzgvz r1) {
        r1.getClass();
        r0.zze = r1;
        r0.zzc |= 2;
    }

    @Override // com.google.android.gms.internal.ads.zzhbo
    protected final Object zzde(zzhbn r2, Object r3, Object r4) {
        zzhbn r5 = zzhbn.zza;
        zzguf r6 = null;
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
        monitor-enter(zzguh.class);
        r7 = zzb;     // Catch: Throwable -> L15
        if (r7 != null) goto L13;
        r7 = new zzhbj(zza);     // Catch: Throwable -> L15
        zzb = r7;     // Catch: Throwable -> L15
    L13:
        monitor-exit(zzguh.class);     // Catch: Throwable -> L15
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
        return new zzgug(r6);
    L24:
        return new zzguh();
    L26:
        return zzhbo.zzbR(zza, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"zzc", "zzd", "zze"});
    L29:
        return (byte) 1;
    }

    public final zzgun zze() {
        zzgun r0 = this.zzd;
        if (r0 == null) goto L5;
        return r0;
    L5:
        return zzgun.zze();
    }

    public final zzgvz zzf() {
        zzgvz r0 = this.zze;
        if (r0 == null) goto L5;
        return r0;
    L5:
        return zzgvz.zzf();
    }
}
