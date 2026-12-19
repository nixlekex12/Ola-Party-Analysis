package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbe extends zzafz implements zzahi {
    private static final zzbe zzb = null;
    private int zzd;
    private zzbu zze;
    private String zzf;
    private boolean zzg;
    private boolean zzh;

    static {
        zzbe r0 = new zzbe();
        zzb = r0;
        zzafz.zzI(zzbe.class, r0);
    }

    private zzbe() {
        this.zzf = "";
    }

    static /* synthetic */ zzbe zza() {
        return zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzafz
    protected final Object zzb(int r5, Object r6, Object r7) {
        int r8 = r5 - 1;
        if (r8 == 0) goto L20;
        if (r8 == 2) goto L18;
        if (r8 == 3) goto L16;
        zzbc r9 = null;
        if (r8 == 4) goto L14;
        if (r8 == 5) goto L12;
        return null;
    L12:
        return zzb;
    L14:
        return new zzbd(r9);
    L16:
        return new zzbe();
    L18:
        return zzafz.zzF(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဈ\u0001\u0002ဉ\u0000\u0003ဇ\u0002\u0004ဇ\u0003", new Object[]{"zzd", "zzf", "zze", "zzg", "zzh"});
    L20:
        return (byte) 1;
    }
}
