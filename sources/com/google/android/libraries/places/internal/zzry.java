package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzry extends zzafz implements zzahi {
    private static final zzry zzb = null;
    private int zzd;
    private int zze;
    private long zzf;
    private zzrm zzg;
    private long zzh;
    private int zzi;
    private zzage zzj;
    private zzage zzk;
    private int zzl;

    static {
        zzry r0 = new zzry();
        zzb = r0;
        zzafz.zzI(zzry.class, r0);
    }

    private zzry() {
        this.zzj = zzafz.zzz();
        this.zzk = zzafz.zzz();
    }

    static /* synthetic */ zzry zza() {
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
        return new zzrw(r10);
    L16:
        return new zzry();
    L18:
        return zzafz.zzF(zzb, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0002\u0000\u0001ဌ\u0000\u0002စ\u0001\u0003ဉ\u0002\u0004ဂ\u0003\u0005င\u0004\u0006\u0016\u0007\u0016\bင\u0005", new Object[]{"zzd", "zze", zzrx.zza, "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl"});
    L20:
        return (byte) 1;
    }
}
