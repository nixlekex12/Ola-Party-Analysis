package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzce extends zzafz implements zzahi {
    private static final zzce zzb = null;
    private int zzd;
    private int zze;
    private zzagh zzf;
    private zzagh zzg;

    static {
        zzce r0 = new zzce();
        zzb = r0;
        zzafz.zzI(zzce.class, r0);
    }

    private zzce() {
        this.zzf = zzafz.zzB();
        this.zzg = zzafz.zzB();
    }

    static /* synthetic */ zzce zza() {
        return zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzafz
    protected final Object zzb(int r6, Object r7, Object r8) {
        int r9 = r6 - 1;
        if (r9 == 0) goto L20;
        if (r9 == 2) goto L18;
        if (r9 == 3) goto L16;
        zzcb r10 = null;
        if (r9 == 4) goto L14;
        if (r9 == 5) goto L12;
        return null;
    L12:
        return zzb;
    L14:
        return new zzcc(r10);
    L16:
        return new zzce();
    L18:
        return zzafz.zzF(zzb, "\u0001\u0003\u0000\u0001\u0001✐\u0003\u0000\u0002\u0000\u0001\u001b\u0002\u001b✐ဌ\u0000", new Object[]{"zzd", "zzf", zzcj.class, "zzg", zzcm.class, "zze", zzcd.zza});
    L20:
        return (byte) 1;
    }
}
