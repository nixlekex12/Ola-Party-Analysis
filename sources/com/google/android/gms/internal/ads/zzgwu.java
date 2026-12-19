package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgwu extends zzhbo implements zzhdf {
    private static final zzgwu zza = null;
    private static volatile zzhdm zzb;
    private int zzc;
    private zzhca zzd;

    static {
        zzgwu r0 = new zzgwu();
        zza = r0;
        zzhbo.zzca(zzgwu.class, r0);
    }

    private zzgwu() {
        this.zzd = zzhbo.zzbK();
    }

    public static zzgwr zzd() {
        return (zzgwr) zza.zzaZ();
    }

    static /* synthetic */ zzgwu zzf() {
        return zza;
    }

    public static zzgwu zzg(InputStream r1, zzhay r2) throws IOException {
        return (zzgwu) zzhbo.zzbu(zza, r1, r2);
    }

    static /* synthetic */ void zzi(zzgwu r0, int r1) {
        r0.zzc = r1;
    }

    static /* synthetic */ void zzj(zzgwu r2, zzgwt r3) {
        r3.getClass();
        zzhca r0 = r2.zzd;
        if (r0.zzc() == true) goto L5;
        r2.zzd = zzhbo.zzbL(r0);
    L5:
        r2.zzd.add(r3);
    }

    public final int zza() {
        return this.zzd.size();
    }

    public final int zzc() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzhbo
    protected final Object zzde(zzhbn r2, Object r3, Object r4) {
        zzhbn r5 = zzhbn.zza;
        zzgwq r6 = null;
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
        monitor-enter(zzgwu.class);
        r7 = zzb;     // Catch: Throwable -> L15
        if (r7 != null) goto L13;
        r7 = new zzhbj(zza);     // Catch: Throwable -> L15
        zzb = r7;     // Catch: Throwable -> L15
    L13:
        monitor-exit(zzgwu.class);     // Catch: Throwable -> L15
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
        return new zzgwr(r6);
    L24:
        return new zzgwu();
    L26:
        return zzhbo.zzbR(zza, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"zzc", "zzd", zzgwt.class});
    L29:
        return (byte) 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final zzgwt zze(int r2) {
        return (zzgwt) this.zzd.get(r2);
    }

    public final List zzh() {
        return this.zzd;
    }
}
