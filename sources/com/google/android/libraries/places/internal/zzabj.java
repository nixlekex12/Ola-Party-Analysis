package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzabj extends zzafz implements zzahi {
    private static final zzabj zzb = null;
    private int zzd;
    private zzyx zze;
    private int zzf;
    private int zzg;
    private boolean zzh;
    private long zzi;
    private int zzj;
    private int zzk;
    private int zzl;

    static {
        zzabj r0 = new zzabj();
        zzb = r0;
        zzafz.zzI(zzabj.class, r0);
    }

    private zzabj() {
    }

    static /* synthetic */ zzabj zza() {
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
        return new zzabg(r10);
    L16:
        return new zzabj();
    L18:
        return zzafz.zzF(zzb, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဌ\u0001\u0003ဌ\u0002\u0004ဇ\u0003\u0005ဂ\u0004\u0006ဌ\u0005\u0007င\u0006\bဌ\u0007", new Object[]{"zzd", "zze", "zzf", zzyy.zza, "zzg", zzabi.zza, "zzh", "zzi", "zzj", zzabh.zza, "zzk", "zzl", zzyb.zza});
    L20:
        return (byte) 1;
    }
}
