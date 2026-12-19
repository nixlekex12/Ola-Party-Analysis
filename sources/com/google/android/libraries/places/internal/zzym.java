package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzym extends zzafz implements zzahi {
    private static final zzagf zzb = null;
    private static final zzym zzd = null;
    private int zze;
    private zzage zzf;
    private int zzg;

    static {
        zzb = new zzyj();
        zzym r0 = new zzym();
        zzd = r0;
        zzafz.zzI(zzym.class, r0);
    }

    private zzym() {
        this.zzf = zzafz.zzz();
    }

    static /* synthetic */ zzym zza() {
        return zzd;
    }

    @Override // com.google.android.libraries.places.internal.zzafz
    protected final Object zzb(int r4, Object r5, Object r6) {
        int r7 = r4 - 1;
        if (r7 == 0) goto L21;
        if (r7 == 2) goto L19;
        if (r7 == 3) goto L17;
        zzya r8 = null;
        if (r7 == 4) goto L15;
        if (r7 == 5) goto L13;
        return null;
    L13:
        return zzd;
    L15:
        return new zzyl(r8);
    L17:
        return new zzym();
    L19:
        return zzafz.zzF(zzd, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001e\u0002င\u0000", new Object[]{"zze", "zzf", zzyk.zza, "zzg"});
    L21:
        return (byte) 1;
    }
}
