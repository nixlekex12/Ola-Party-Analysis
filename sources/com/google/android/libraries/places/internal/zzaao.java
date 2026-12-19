package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaao extends zzafz implements zzahi {
    private static final zzaao zzb = null;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;

    static {
        zzaao r0 = new zzaao();
        zzb = r0;
        zzafz.zzI(zzaao.class, r0);
    }

    private zzaao() {
    }

    static /* synthetic */ zzaao zza() {
        return zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzafz
    protected final Object zzb(int r6, Object r7, Object r8) {
        int r9 = r6 - 1;
        if (r9 == 0) goto L20;
        if (r9 == 2) goto L18;
        if (r9 == 3) goto L16;
        zzya r10 = null;
        if (r9 == 4) goto L14;
        if (r9 == 5) goto L12;
        return null;
    L12:
        return zzb;
    L14:
        return new zzaan(r10);
    L16:
        return new zzaao();
    L18:
        return zzafz.zzF(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဋ\u0000\u0002ဋ\u0001\u0003ဋ\u0002\u0004ဋ\u0003\u0005ဌ\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", zzyi.zza});
    L20:
        return (byte) 1;
    }
}
