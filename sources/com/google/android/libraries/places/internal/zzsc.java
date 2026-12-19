package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzsc extends zzafz implements zzahi {
    private static final zzsc zzb = null;
    private int zzd;
    private long zze;
    private zzrm zzf;
    private long zzg;
    private int zzh;
    private boolean zzi;

    static {
        zzsc r0 = new zzsc();
        zzb = r0;
        zzafz.zzI(zzsc.class, r0);
    }

    private zzsc() {
    }

    static /* synthetic */ zzsc zza() {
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
        return new zzsb(r10);
    L16:
        return new zzsc();
    L18:
        return zzafz.zzF(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001စ\u0000\u0002ဉ\u0001\u0003ဂ\u0002\u0004င\u0003\u0005ဇ\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
    L20:
        return (byte) 1;
    }
}
