package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzrv extends zzafz implements zzahi {
    private static final zzrv zzb = null;
    private int zzd;
    private int zze;
    private int zzf;
    private long zzg;
    private int zzh;
    private boolean zzi;
    private long zzj;
    private zznm zzk;
    private zzagh zzl;

    static {
        zzrv r0 = new zzrv();
        zzb = r0;
        zzafz.zzI(zzrv.class, r0);
    }

    private zzrv() {
        this.zzl = zzafz.zzB();
    }

    static /* synthetic */ zzrv zza() {
        return zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzafz
    protected final Object zzb(int r6, Object r7, Object r8) {
        int r9 = r6 - 1;
        if (r9 == 0) goto L20;
        if (r9 == 2) goto L18;
        if (r9 == 3) goto L16;
        zzri r10 = null;
        if (r9 == 4) goto L14;
        if (r9 == 5) goto L12;
        return null;
    L12:
        return zzb;
    L14:
        return new zzru(r10);
    L16:
        return new zzrv();
    L18:
        return zzafz.zzF(zzb, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001င\u0000\u0002င\u0001\u0003ဂ\u0002\u0004င\u0003\u0005ဇ\u0004\u0006ဂ\u0005\u0007ဉ\u0006\b\u001b", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", zznm.class});
    L20:
        return (byte) 1;
    }
}
