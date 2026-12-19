package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzte extends zzafz implements zzahi {
    private static final zzte zzb = null;
    private int zzd;
    private int zze;
    private zzagh zzf;

    static {
        zzte r0 = new zzte();
        zzb = r0;
        zzafz.zzI(zzte.class, r0);
    }

    private zzte() {
        this.zzf = zzafz.zzB();
    }

    static /* synthetic */ zzte zza() {
        return zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzafz
    protected final Object zzb(int r5, Object r6, Object r7) {
        int r8 = r5 - 1;
        if (r8 == 0) goto L20;
        if (r8 == 2) goto L18;
        if (r8 == 3) goto L16;
        zzri r9 = null;
        if (r8 == 4) goto L14;
        if (r8 == 5) goto L12;
        return null;
    L12:
        return zzb;
    L14:
        return new zztc(r9);
    L16:
        return new zzte();
    L18:
        return zzafz.zzF(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဌ\u0000\u0002\u001b", new Object[]{"zzd", "zze", zztd.zza, "zzf", zztb.class});
    L20:
        return (byte) 1;
    }
}
