package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfu extends zzkc implements zzlk {
    private static final zzfu zza = null;
    private int zze;
    private String zzf;
    private long zzg;

    static {
        zzfu r0 = new zzfu();
        zza = r0;
        zzkc.zzbM(zzfu.class, r0);
    }

    private zzfu() {
        this.zzf = "";
    }

    public static zzft zza() {
        return (zzft) zza.zzbA();
    }

    static /* synthetic */ zzfu zzb() {
        return zza;
    }

    static /* synthetic */ void zzc(zzfu r1, String r2) {
        r2.getClass();
        r1.zze |= 1;
        r1.zzf = r2;
    }

    static /* synthetic */ void zzd(zzfu r1, long r2) {
        r1.zze |= 2;
        r1.zzg = r2;
    }

    @Override // com.google.android.gms.internal.measurement.zzkc
    protected final Object zzl(int r3, Object r4, Object r5) {
        int r6 = r3 - 1;
        if (r6 == 0) goto L21;
        if (r6 == 2) goto L19;
        if (r6 == 3) goto L17;
        zzfj r7 = null;
        if (r6 == 4) goto L15;
        if (r6 == 5) goto L13;
        return null;
    L13:
        return zza;
    L15:
        return new zzft(r7);
    L17:
        return new zzfu();
    L19:
        return zzkc.zzbL(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001", new Object[]{"zze", "zzf", "zzg"});
    L21:
        return (byte) 1;
    }
}
