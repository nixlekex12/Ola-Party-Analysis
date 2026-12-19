package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zznz extends zzafz implements zzahi {
    private static final zznz zzb = null;
    private int zzd;
    private zznx zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;

    static {
        zznz r0 = new zznz();
        zzb = r0;
        zzafz.zzI(zznz.class, r0);
    }

    private zznz() {
    }

    static /* synthetic */ zznz zza() {
        return zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzafz
    protected final Object zzb(int r6, Object r7, Object r8) {
        int r9 = r6 - 1;
        if (r9 == 0) goto L20;
        if (r9 == 2) goto L18;
        if (r9 == 3) goto L16;
        zznn r10 = null;
        if (r9 == 4) goto L14;
        if (r9 == 5) goto L12;
        return null;
    L12:
        return zzb;
    L14:
        return new zzny(r10);
    L16:
        return new zznz();
    L18:
        return zzafz.zzF(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဋ\u0001\u0003ဋ\u0002\u0004ဋ\u0003\u0005ဋ\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
    L20:
        return (byte) 1;
    }
}
