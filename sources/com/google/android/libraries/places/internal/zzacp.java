package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzacp extends zzafz implements zzahi {
    private static final zzacp zzb = null;
    private int zzd;
    private int zze;
    private zzagh zzf;
    private zzagh zzg;

    static {
        zzacp r0 = new zzacp();
        zzb = r0;
        zzafz.zzI(zzacp.class, r0);
    }

    private zzacp() {
        this.zzf = zzafz.zzB();
        this.zzg = zzafz.zzB();
    }

    static /* synthetic */ zzacp zza() {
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
        return new zzaco(r9);
    L16:
        return new zzacp();
    L18:
        return zzafz.zzF(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001င\u0000\u0002\u001a\u0003\u001b", new Object[]{"zzd", "zze", "zzf", "zzg", zzacr.class});
    L20:
        return (byte) 1;
    }
}
