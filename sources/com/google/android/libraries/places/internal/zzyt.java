package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzyt extends zzafz implements zzahi {
    private static final zzyt zzb = null;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        zzyt r0 = new zzyt();
        zzb = r0;
        zzafz.zzI(zzyt.class, r0);
    }

    private zzyt() {
    }

    public static zzys zza() {
        return (zzys) zzb.zzw();
    }

    static /* synthetic */ zzyt zzc() {
        return zzb;
    }

    static /* synthetic */ void zzd(zzyt r1, int r2) {
        r1.zzd |= 1;
        r1.zze = 1;
    }

    static /* synthetic */ void zze(zzyt r1, int r2) {
        r1.zzd |= 2;
        r1.zzf = r2;
    }

    @Override // com.google.android.libraries.places.internal.zzafz
    protected final Object zzb(int r3, Object r4, Object r5) {
        int r6 = r3 - 1;
        if (r6 == 0) goto L21;
        if (r6 == 2) goto L19;
        if (r6 == 3) goto L17;
        zzya r7 = null;
        if (r6 == 4) goto L15;
        if (r6 == 5) goto L13;
        return null;
    L13:
        return zzb;
    L15:
        return new zzys(r7);
    L17:
        return new zzyt();
    L19:
        return zzafz.zzF(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001", new Object[]{"zzd", "zze", "zzf"});
    L21:
        return (byte) 1;
    }
}
