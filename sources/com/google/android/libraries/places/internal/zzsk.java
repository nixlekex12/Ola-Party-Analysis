package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzsk extends zzafz implements zzahi {
    private static final zzsk zzb = null;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;

    static {
        zzsk r0 = new zzsk();
        zzb = r0;
        zzafz.zzI(zzsk.class, r0);
    }

    private zzsk() {
    }

    static /* synthetic */ zzsk zza() {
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
        return new zzsh(r10);
    L16:
        return new zzsk();
    L18:
        return zzafz.zzF(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003င\u0002\u0004င\u0003", new Object[]{"zzd", "zze", zzsj.zza, "zzf", zzsi.zza, "zzg", "zzh"});
    L20:
        return (byte) 1;
    }
}
