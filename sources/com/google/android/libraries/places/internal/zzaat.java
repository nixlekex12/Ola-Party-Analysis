package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaat extends zzafz implements zzahi {
    private static final zzaat zzb = null;
    private int zzd;
    private zzagh zze;
    private int zzf;
    private int zzg;
    private zzabs zzh;

    static {
        zzaat r0 = new zzaat();
        zzb = r0;
        zzafz.zzI(zzaat.class, r0);
    }

    private zzaat() {
        this.zze = zzafz.zzB();
    }

    public static zzaas zza() {
        return (zzaas) zzb.zzw();
    }

    static /* synthetic */ zzaat zzc() {
        return zzb;
    }

    static /* synthetic */ void zzd(zzaat r0, int r1) {
        r0.zzd |= 2;
        r0.zzg = 1;
    }

    static /* synthetic */ void zze(zzaat r0, zzabs r1) {
        r1.getClass();
        r0.zzh = r1;
        r0.zzd |= 4;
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
        return new zzaas(r10);
    L16:
        return new zzaat();
    L18:
        return zzafz.zzF(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001\u001a\u0002ဌ\u0000\u0003ဋ\u0001\u0004ဉ\u0002", new Object[]{"zzd", "zze", "zzf", zzyp.zza, "zzg", "zzh"});
    L20:
        return (byte) 1;
    }
}
