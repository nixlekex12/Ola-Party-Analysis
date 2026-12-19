package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzxx extends zzafz implements zzahi {
    private static final zzxx zzb = null;
    private int zzd;
    private int zze;
    private zzxu zzf;
    private zzxu zzg;
    private int zzh;
    private zzxz zzi;
    private zzwr zzj;

    static {
        zzxx r0 = new zzxx();
        zzb = r0;
        zzafz.zzI(zzxx.class, r0);
    }

    private zzxx() {
    }

    static /* synthetic */ zzxx zza() {
        return zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzafz
    protected final Object zzb(int r6, Object r7, Object r8) {
        int r9 = r6 - 1;
        if (r9 == 0) goto L20;
        if (r9 == 2) goto L18;
        if (r9 == 3) goto L16;
        zzvl r10 = null;
        if (r9 == 4) goto L14;
        if (r9 == 5) goto L12;
        return null;
    L12:
        return zzb;
    L14:
        return new zzxr(r10);
    L16:
        return new zzxx();
    L18:
        return zzafz.zzF(zzb, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဌ\u0003\u0005ဉ\u0004\u0006ဉ\u0005", new Object[]{"zzd", "zze", zzxv.zza, "zzf", "zzg", "zzh", zzxw.zza, "zzi", "zzj"});
    L20:
        return (byte) 1;
    }
}
