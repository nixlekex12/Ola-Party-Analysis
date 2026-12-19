package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzact extends zzafz implements zzahi {
    private static final zzact zzb = null;
    private int zzd;
    private int zze;
    private zzagh zzf;
    private zzagh zzg;
    private zzagh zzh;

    static {
        zzact r0 = new zzact();
        zzb = r0;
        zzafz.zzI(zzact.class, r0);
    }

    private zzact() {
        this.zzf = zzafz.zzB();
        this.zzg = zzafz.zzB();
        this.zzh = zzafz.zzB();
    }

    static /* synthetic */ zzact zza() {
        return zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzafz
    protected final Object zzb(int r6, Object r7, Object r8) {
        int r9 = r6 - 1;
        if (r9 == 0) goto L20;
        if (r9 == 2) goto L18;
        if (r9 == 3) goto L16;
        zzya r10 = null;
        if (r9 == 4) goto L14;
        if (r9 == 5) goto L12;
        return null;
    L12:
        return zzb;
    L14:
        return new zzacs(r10);
    L16:
        return new zzact();
    L18:
        return zzafz.zzF(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0003\u0000\u0001င\u0000\u0002\u001a\u0003\u001b\u0004\u001b", new Object[]{"zzd", "zze", "zzf", "zzg", zzacv.class, "zzh", zzyf.class});
    L20:
        return (byte) 1;
    }
}
