package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzacj extends zzafz implements zzahi {
    private static final zzacj zzb = null;
    private int zzd;
    private int zze;
    private String zzf;
    private String zzg;

    static {
        zzacj r0 = new zzacj();
        zzb = r0;
        zzafz.zzI(zzacj.class, r0);
    }

    private zzacj() {
        this.zzf = "";
        this.zzg = "";
    }

    static /* synthetic */ zzacj zza() {
        return zzb;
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
        return new zzaci(r9);
    L16:
        return new zzacj();
    L18:
        return zzafz.zzF(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဈ\u0001\u0003ဈ\u0002", new Object[]{"zzd", "zze", zzyc.zza, "zzf", "zzg"});
    L20:
        return (byte) 1;
    }
}
