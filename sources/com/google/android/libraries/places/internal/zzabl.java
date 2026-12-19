package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzabl extends zzafz implements zzahi {
    private static final zzabl zzb = null;
    private int zzd;
    private zzagh zze;
    private int zzf;
    private String zzg;
    private boolean zzh;

    static {
        zzabl r0 = new zzabl();
        zzb = r0;
        zzafz.zzI(zzabl.class, r0);
    }

    private zzabl() {
        this.zze = zzafz.zzB();
        this.zzg = "";
    }

    static /* synthetic */ zzabl zza() {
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
        return new zzabk(r10);
    L16:
        return new zzabl();
    L18:
        return zzafz.zzF(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001\u001a\u0002ဌ\u0000\u0003ဈ\u0001\u0004ဇ\u0002", new Object[]{"zzd", "zze", "zzf", zzabi.zza, "zzg", "zzh"});
    L20:
        return (byte) 1;
    }
}
