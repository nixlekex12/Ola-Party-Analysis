package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzga extends zzkc implements zzlk {
    private static final zzga zza = null;
    private zzkj zze;

    static {
        zzga r0 = new zzga();
        zza = r0;
        zzkc.zzbM(zzga.class, r0);
    }

    private zzga() {
        this.zze = zzkc.zzbG();
    }

    public static zzfz zza() {
        return (zzfz) zza.zzbA();
    }

    static /* synthetic */ zzga zzb() {
        return zza;
    }

    static /* synthetic */ void zze(zzga r2, zzgc r3) {
        r3.getClass();
        zzkj r0 = r2.zze;
        if (r0.zzc() == true) goto L5;
        r2.zze = zzkc.zzbH(r0);
    L5:
        r2.zze.add(r3);
    }

    public final zzgc zzc(int r2) {
        return (zzgc) this.zze.get(0);
    }

    public final List zzd() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.measurement.zzkc
    protected final Object zzl(int r2, Object r3, Object r4) {
        int r5 = r2 - 1;
        if (r5 == 0) goto L22;
        if (r5 == 2) goto L20;
        if (r5 == 3) goto L18;
        zzfj r6 = null;
        if (r5 == 4) goto L16;
        if (r5 == 5) goto L14;
        return null;
    L14:
        return zza;
    L16:
        return new zzfz(r6);
    L18:
        return new zzga();
    L20:
        return zzkc.zzbL(zza, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zze", zzgc.class});
    L22:
        return (byte) 1;
    }
}
