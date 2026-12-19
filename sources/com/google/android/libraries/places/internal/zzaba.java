package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaba extends zzafz implements zzahi {
    private static final zzaba zzb = null;
    private int zzd;
    private zzzk zze;
    private int zzf;
    private int zzg;
    private zzabs zzh;

    static {
        zzaba r0 = new zzaba();
        zzb = r0;
        zzafz.zzI(zzaba.class, r0);
    }

    private zzaba() {
    }

    public static zzaay zza() {
        return (zzaay) zzb.zzw();
    }

    static /* synthetic */ zzaba zzc() {
        return zzb;
    }

    static /* synthetic */ void zzd(zzaba r1, int r2) {
        r1.zzd |= 4;
        r1.zzg = r2;
    }

    static /* synthetic */ void zze(zzaba r0, zzabs r1) {
        r1.getClass();
        r0.zzh = r1;
        r0.zzd |= 8;
    }

    static /* synthetic */ void zzf(zzaba r0, int r1) {
        r0.zzf = r1 - 1;
        r0.zzd |= 2;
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
        return new zzaay(r10);
    L16:
        return new zzaba();
    L18:
        return zzafz.zzF(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဌ\u0001\u0003င\u0002\u0004ဉ\u0003", new Object[]{"zzd", "zze", "zzf", zzaaz.zza, "zzg", "zzh"});
    L20:
        return (byte) 1;
    }
}
