package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zztg extends zzafz implements zzahi {
    private static final zztg zzb = null;
    private int zzd;
    private int zze;
    private float zzf;
    private int zzg;
    private float zzh;
    private int zzi;

    static {
        zztg r0 = new zztg();
        zzb = r0;
        zzafz.zzI(zztg.class, r0);
    }

    private zztg() {
    }

    static /* synthetic */ zztg zza() {
        return zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzafz
    protected final Object zzb(int r6, Object r7, Object r8) {
        int r9 = r6 - 1;
        if (r9 == 0) goto L20;
        if (r9 == 2) goto L18;
        if (r9 == 3) goto L16;
        zzri r10 = null;
        if (r9 == 4) goto L14;
        if (r9 == 5) goto L12;
        return null;
    L12:
        return zzb;
    L14:
        return new zztf(r10);
    L16:
        return new zztg();
    L18:
        return zzafz.zzF(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ခ\u0001\u0003င\u0002\u0004ခ\u0003\u0005င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
    L20:
        return (byte) 1;
    }
}
