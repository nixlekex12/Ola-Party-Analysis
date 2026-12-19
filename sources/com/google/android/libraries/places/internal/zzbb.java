package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbb extends zzafz implements zzahi {
    private static final zzagf zzb = null;
    private static final zzbb zzd = null;
    private int zze;
    private int zzf;
    private long zzg;
    private long zzh;
    private int zzi;
    private int zzj;
    private zzage zzk;
    private int zzl;

    static {
        zzb = new zzay();
        zzbb r0 = new zzbb();
        zzd = r0;
        zzafz.zzI(zzbb.class, r0);
    }

    private zzbb() {
        this.zzk = zzafz.zzz();
    }

    static /* synthetic */ zzbb zza() {
        return zzd;
    }

    @Override // com.google.android.libraries.places.internal.zzafz
    protected final Object zzb(int r6, Object r7, Object r8) {
        int r9 = r6 - 1;
        if (r9 == 0) goto L20;
        if (r9 == 2) goto L17;
        if (r9 == 3) goto L16;
        zzav r10 = null;
        if (r9 == 4) goto L14;
        if (r9 == 5) goto L12;
        return null;
    L12:
        return zzd;
    L14:
        return new zzaz(r10);
    L16:
        return new zzbb();
    L17:
        zzagd r0 = zzba.zza;
        return zzafz.zzF(zzd, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0001\u0000\u0001ဌ\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004င\u0003\u0005င\u0004\u0006\u001e\u0007ဌ\u0005", new Object[]{"zze", "zzf", zzar.zza, "zzg", "zzh", "zzi", "zzj", "zzk", r0, "zzl", r0});
    L20:
        return (byte) 1;
    }
}
