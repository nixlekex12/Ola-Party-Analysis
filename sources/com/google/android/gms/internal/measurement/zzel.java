package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
public final class zzel extends zzkc implements zzlk {
    private static final zzel zza = null;
    private int zze;
    private zzex zzf;
    private zzeq zzg;
    private boolean zzh;
    private String zzi;

    static {
        zzel r0 = new zzel();
        zza = r0;
        zzkc.zzbM(zzel.class, r0);
    }

    private zzel() {
        this.zzi = "";
    }

    static /* synthetic */ zzel zza() {
        return zza;
    }

    public static zzel zzb() {
        return zza;
    }

    static /* synthetic */ void zzf(zzel r1, String r2) {
        r1.zze |= 8;
        r1.zzi = r2;
    }

    public final zzeq zzc() {
        zzeq r0 = this.zzg;
        if (r0 == null) goto L5;
        return r0;
    L5:
        return zzeq.zzb();
    }

    public final zzex zzd() {
        zzex r0 = this.zzf;
        if (r0 == null) goto L5;
        return r0;
    L5:
        return zzex.zzc();
    }

    public final String zze() {
        return this.zzi;
    }

    public final boolean zzg() {
        return this.zzh;
    }

    public final boolean zzh() {
        if ((this.zze & 4) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean zzi() {
        if ((this.zze & 2) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean zzj() {
        if ((this.zze & 8) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean zzk() {
        if ((this.zze & 1) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.zzkc
    protected final Object zzl(int r5, Object r6, Object r7) {
        int r8 = r5 - 1;
        if (r8 == 0) goto L20;
        if (r8 == 2) goto L18;
        if (r8 == 3) goto L16;
        zzef r9 = null;
        if (r8 == 4) goto L14;
        if (r8 == 5) goto L12;
        return null;
    L12:
        return zza;
    L14:
        return new zzek(r9);
    L16:
        return new zzel();
    L18:
        return zzkc.zzbL(zza, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဇ\u0002\u0004ဈ\u0003", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
    L20:
        return (byte) 1;
    }
}
