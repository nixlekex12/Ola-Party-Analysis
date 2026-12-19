package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzpw extends zzafz implements zzahi {
    private static final zzpw zzb = null;
    private int zzd;
    private zzps zze;
    private zzagh zzf;
    private int zzg;
    private int zzh;

    static {
        zzpw r0 = new zzpw();
        zzb = r0;
        zzafz.zzI(zzpw.class, r0);
    }

    private zzpw() {
        this.zzf = zzafz.zzB();
    }

    static /* synthetic */ zzpw zza() {
        return zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzafz
    protected final Object zzb(int r6, Object r7, Object r8) {
        int r9 = r6 - 1;
        if (r9 == 0) goto L20;
        if (r9 == 2) goto L18;
        if (r9 == 3) goto L16;
        zzpo r10 = null;
        if (r9 == 4) goto L14;
        if (r9 == 5) goto L12;
        return null;
    L12:
        return zzb;
    L14:
        return new zzpt(r10);
    L16:
        return new zzpw();
    L18:
        return zzafz.zzF(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001ဉ\u0000\u0002\u001b\u0003ဌ\u0001\u0004ဌ\u0002", new Object[]{"zzd", "zze", "zzf", zzpq.class, "zzg", zzpv.zza, "zzh", zzpu.zza});
    L20:
        return (byte) 1;
    }
}
