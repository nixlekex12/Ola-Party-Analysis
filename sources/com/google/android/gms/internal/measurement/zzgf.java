package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgf extends zzkc implements zzlk {
    private static final zzgf zza = null;
    private int zze;
    private int zzf;
    private zzkj zzg;

    static {
        zzgf r0 = new zzgf();
        zza = r0;
        zzkc.zzbM(zzgf.class, r0);
    }

    private zzgf() {
        this.zzf = 1;
        this.zzg = zzkc.zzbG();
    }

    public static zzgd zza() {
        return (zzgd) zza.zzbA();
    }

    static /* synthetic */ zzgf zzb() {
        return zza;
    }

    static /* synthetic */ void zzc(zzgf r2, zzfu r3) {
        r3.getClass();
        zzkj r0 = r2.zzg;
        if (r0.zzc() == true) goto L5;
        r2.zzg = zzkc.zzbH(r0);
    L5:
        r2.zzg.add(r3);
    }

    @Override // com.google.android.gms.internal.measurement.zzkc
    protected final Object zzl(int r5, Object r6, Object r7) {
        int r8 = r5 - 1;
        if (r8 == 0) goto L20;
        if (r8 == 2) goto L18;
        if (r8 == 3) goto L16;
        zzfj r9 = null;
        if (r8 == 4) goto L14;
        if (r8 == 5) goto L12;
        return null;
    L12:
        return zza;
    L14:
        return new zzgd(r9);
    L16:
        return new zzgf();
    L18:
        return zzkc.zzbL(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဌ\u0000\u0002\u001b", new Object[]{"zze", "zzf", zzge.zza, "zzg", zzfu.class});
    L20:
        return (byte) 1;
    }
}
