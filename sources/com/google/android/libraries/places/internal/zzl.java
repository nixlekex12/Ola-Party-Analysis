package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzl extends zzafz implements zzahi {
    private static final zzl zzb = null;
    private int zzd;
    private zzaa zze;
    private long zzf;
    private int zzg;
    private boolean zzh;
    private zzaq zzi;

    static {
        zzl r0 = new zzl();
        zzb = r0;
        zzafz.zzI(zzl.class, r0);
    }

    private zzl() {
    }

    static /* synthetic */ zzl zza() {
        return zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzafz
    protected final Object zzb(int r6, Object r7, Object r8) {
        int r9 = r6 - 1;
        if (r9 == 0) goto L20;
        if (r9 == 2) goto L18;
        if (r9 == 3) goto L16;
        zza r10 = null;
        if (r9 == 4) goto L14;
        if (r9 == 5) goto L12;
        return null;
    L12:
        return zzb;
    L14:
        return new zzk(r10);
    L16:
        return new zzl();
    L18:
        return zzafz.zzF(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဂ\u0001\u0003ဌ\u0002\u0004ဇ\u0003\u0005ဉ\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", zzm.zza, "zzh", "zzi"});
    L20:
        return (byte) 1;
    }
}
