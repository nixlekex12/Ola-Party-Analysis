package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfa extends zzkc implements zzlk {
    private static final zzfa zza = null;
    private int zze;
    private String zzf;
    private zzkj zzg;
    private boolean zzh;

    static {
        zzfa r0 = new zzfa();
        zza = r0;
        zzkc.zzbM(zzfa.class, r0);
    }

    private zzfa() {
        this.zzf = "";
        this.zzg = zzkc.zzbG();
    }

    static /* synthetic */ zzfa zza() {
        return zza;
    }

    public final String zzb() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.measurement.zzkc
    protected final Object zzl(int r5, Object r6, Object r7) {
        int r8 = r5 - 1;
        if (r8 == 0) goto L20;
        if (r8 == 2) goto L18;
        if (r8 == 3) goto L16;
        zzey r9 = null;
        if (r8 == 4) goto L14;
        if (r8 == 5) goto L12;
        return null;
    L12:
        return zza;
    L14:
        return new zzez(r9);
    L16:
        return new zzfa();
    L18:
        return zzkc.zzbL(zza, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b\u0003ဇ\u0001", new Object[]{"zze", "zzf", "zzg", zzfg.class, "zzh"});
    L20:
        return (byte) 1;
    }
}
