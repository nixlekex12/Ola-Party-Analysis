package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzvd extends zzafz implements zzahi {
    private static final zzvd zzb = null;
    private int zzd;
    private int zze;
    private long zzf;
    private long zzg;

    static {
        zzvd r0 = new zzvd();
        zzb = r0;
        zzafz.zzI(zzvd.class, r0);
    }

    private zzvd() {
    }

    static /* synthetic */ zzvd zza() {
        return zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzafz
    protected final Object zzb(int r5, Object r6, Object r7) {
        int r8 = r5 - 1;
        if (r8 == 0) goto L20;
        if (r8 == 2) goto L18;
        if (r8 == 3) goto L16;
        zzto r9 = null;
        if (r8 == 4) goto L14;
        if (r8 == 5) goto L12;
        return null;
    L12:
        return zzb;
    L14:
        return new zzvc(r9);
    L16:
        return new zzvd();
    L18:
        return zzafz.zzF(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဂ\u0001\u0003ဂ\u0002", new Object[]{"zzd", "zze", zzun.zza, "zzf", "zzg"});
    L20:
        return (byte) 1;
    }
}
