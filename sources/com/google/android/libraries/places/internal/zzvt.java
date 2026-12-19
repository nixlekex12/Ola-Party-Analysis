package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzvt extends zzafz implements zzahi {
    private static final zzvt zzb = null;
    private int zzd;
    private int zze;
    private zzwa zzf;
    private zzvn zzg;

    static {
        zzvt r0 = new zzvt();
        zzb = r0;
        zzafz.zzI(zzvt.class, r0);
    }

    private zzvt() {
    }

    static /* synthetic */ zzvt zza() {
        return zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzafz
    protected final Object zzb(int r5, Object r6, Object r7) {
        int r8 = r5 - 1;
        if (r8 == 0) goto L20;
        if (r8 == 2) goto L18;
        if (r8 == 3) goto L16;
        zzvl r9 = null;
        if (r8 == 4) goto L14;
        if (r8 == 5) goto L12;
        return null;
    L12:
        return zzb;
    L14:
        return new zzvr(r9);
    L16:
        return new zzvt();
    L18:
        return zzafz.zzF(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဉ\u0001\u0003ဉ\u0002", new Object[]{"zzd", "zze", zzvs.zza, "zzf", "zzg"});
    L20:
        return (byte) 1;
    }
}
