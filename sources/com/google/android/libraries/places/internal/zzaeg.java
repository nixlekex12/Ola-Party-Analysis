package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaeg extends zzafz implements zzahi {
    private static final zzaeg zzb = null;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;

    static {
        zzaeg r0 = new zzaeg();
        zzb = r0;
        zzafz.zzI(zzaeg.class, r0);
    }

    private zzaeg() {
        this.zzf = 1;
    }

    static /* synthetic */ zzaeg zza() {
        return zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzafz
    protected final Object zzb(int r6, Object r7, Object r8) {
        int r9 = r6 - 1;
        if (r9 == 0) goto L20;
        if (r9 == 2) goto L18;
        if (r9 == 3) goto L16;
        zzaec r10 = null;
        if (r9 == 4) goto L14;
        if (r9 == 5) goto L12;
        return null;
    L12:
        return zzb;
    L14:
        return new zzaed(r10);
    L16:
        return new zzaeg();
    L18:
        return zzafz.zzF(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003င\u0002\u0004င\u0003", new Object[]{"zzd", "zze", zzaee.zza, "zzf", zzaef.zza, "zzg", "zzh"});
    L20:
        return (byte) 1;
    }
}
