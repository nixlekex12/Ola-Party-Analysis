package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfi extends zzkc implements zzlk {
    private static final zzfi zza = null;
    private int zze;
    private String zzf;
    private String zzg;

    static {
        zzfi r0 = new zzfi();
        zza = r0;
        zzkc.zzbM(zzfi.class, r0);
    }

    private zzfi() {
        this.zzf = "";
        this.zzg = "";
    }

    static /* synthetic */ zzfi zza() {
        return zza;
    }

    public final String zzb() {
        return this.zzf;
    }

    public final String zzc() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.measurement.zzkc
    protected final Object zzl(int r3, Object r4, Object r5) {
        int r6 = r3 - 1;
        if (r6 == 0) goto L21;
        if (r6 == 2) goto L19;
        if (r6 == 3) goto L17;
        zzey r7 = null;
        if (r6 == 4) goto L15;
        if (r6 == 5) goto L13;
        return null;
    L13:
        return zza;
    L15:
        return new zzfh(r7);
    L17:
        return new zzfi();
    L19:
        return zzkc.zzbL(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zze", "zzf", "zzg"});
    L21:
        return (byte) 1;
    }
}
