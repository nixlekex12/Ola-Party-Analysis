package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfy extends zzkc implements zzlk {
    private static final zzfy zza = null;
    private int zze;
    private String zzf;
    private String zzg;
    private zzfm zzh;

    static {
        zzfy r0 = new zzfy();
        zza = r0;
        zzkc.zzbM(zzfy.class, r0);
    }

    private zzfy() {
        this.zzf = "";
        this.zzg = "";
    }

    static /* synthetic */ zzfy zza() {
        return zza;
    }

    @Override // com.google.android.gms.internal.measurement.zzkc
    protected final Object zzl(int r4, Object r5, Object r6) {
        int r7 = r4 - 1;
        if (r7 == 0) goto L21;
        if (r7 == 2) goto L19;
        if (r7 == 3) goto L17;
        zzfj r8 = null;
        if (r7 == 4) goto L15;
        if (r7 == 5) goto L13;
        return null;
    L13:
        return zza;
    L15:
        return new zzfx(r8);
    L17:
        return new zzfy();
    L19:
        return zzkc.zzbL(zza, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဉ\u0002", new Object[]{"zze", "zzf", "zzg", "zzh"});
    L21:
        return (byte) 1;
    }
}
