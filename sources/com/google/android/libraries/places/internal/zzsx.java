package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzsx extends zzafz implements zzahi {
    private static final zzsx zzb = null;
    private int zzd;
    private int zze;
    private int zzf;
    private long zzg;
    private long zzh;

    static {
        zzsx r0 = new zzsx();
        zzb = r0;
        zzafz.zzI(zzsx.class, r0);
    }

    private zzsx() {
    }

    static /* synthetic */ zzsx zza() {
        return zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzafz
    protected final Object zzb(int r5, Object r6, Object r7) {
        int r8 = r5 - 1;
        if (r8 == 0) goto L20;
        if (r8 == 2) goto L18;
        if (r8 == 3) goto L16;
        zzri r9 = null;
        if (r8 == 4) goto L14;
        if (r8 == 5) goto L12;
        return null;
    L12:
        return zzb;
    L14:
        return new zzsw(r9);
    L16:
        return new zzsx();
    L18:
        return zzafz.zzF(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003ဂ\u0002\u0004ဂ\u0003", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh"});
    L20:
        return (byte) 1;
    }
}
