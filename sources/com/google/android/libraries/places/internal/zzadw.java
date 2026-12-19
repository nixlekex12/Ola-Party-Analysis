package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzadw extends zzafz implements zzahi {
    private static final zzadw zzb = null;
    private int zzd;
    private zzaem zze;
    private zzaem zzf;
    private zzaem zzg;

    static {
        zzadw r0 = new zzadw();
        zzb = r0;
        zzafz.zzI(zzadw.class, r0);
    }

    private zzadw() {
    }

    static /* synthetic */ zzadw zza() {
        return zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzafz
    protected final Object zzb(int r4, Object r5, Object r6) {
        int r7 = r4 - 1;
        if (r7 == 0) goto L21;
        if (r7 == 2) goto L19;
        if (r7 == 3) goto L17;
        zzadu r8 = null;
        if (r7 == 4) goto L15;
        if (r7 == 5) goto L13;
        return null;
    L13:
        return zzb;
    L15:
        return new zzadv(r8);
    L17:
        return new zzadw();
    L19:
        return zzafz.zzF(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002", new Object[]{"zzd", "zze", "zzf", "zzg"});
    L21:
        return (byte) 1;
    }
}
