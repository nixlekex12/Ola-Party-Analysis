package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzabq extends zzafz implements zzahi {
    private static final zzabq zzb = null;
    private int zzd;
    private int zze;
    private int zzf;
    private boolean zzg;

    static {
        zzabq r0 = new zzabq();
        zzb = r0;
        zzafz.zzI(zzabq.class, r0);
    }

    private zzabq() {
    }

    public static zzabo zza() {
        return (zzabo) zzb.zzw();
    }

    static /* synthetic */ zzabq zzc() {
        return zzb;
    }

    static /* synthetic */ void zzd(zzabq r1, int r2) {
        r1.zze = 1;
        r1.zzd = 1 | r1.zzd;
    }

    @Override // com.google.android.libraries.places.internal.zzafz
    protected final Object zzb(int r5, Object r6, Object r7) {
        int r8 = r5 - 1;
        if (r8 == 0) goto L20;
        if (r8 == 2) goto L18;
        if (r8 == 3) goto L16;
        zzya r9 = null;
        if (r8 == 4) goto L14;
        if (r8 == 5) goto L12;
        return null;
    L12:
        return zzb;
    L14:
        return new zzabo(r9);
    L16:
        return new zzabq();
    L18:
        return zzafz.zzF(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002င\u0001\u0003ဇ\u0002", new Object[]{"zzd", "zze", zzabp.zza, "zzf", "zzg"});
    L20:
        return (byte) 1;
    }
}
