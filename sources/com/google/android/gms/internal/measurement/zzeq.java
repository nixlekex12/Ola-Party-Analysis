package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
public final class zzeq extends zzkc implements zzlk {
    private static final zzeq zza = null;
    private int zze;
    private int zzf;
    private boolean zzg;
    private String zzh;
    private String zzi;
    private String zzj;

    static {
        zzeq r0 = new zzeq();
        zza = r0;
        zzkc.zzbM(zzeq.class, r0);
    }

    private zzeq() {
        this.zzh = "";
        this.zzi = "";
        this.zzj = "";
    }

    static /* synthetic */ zzeq zza() {
        return zza;
    }

    public static zzeq zzb() {
        return zza;
    }

    public final String zzc() {
        return this.zzh;
    }

    public final String zzd() {
        return this.zzj;
    }

    public final String zze() {
        return this.zzi;
    }

    public final boolean zzf() {
        return this.zzg;
    }

    public final boolean zzg() {
        if ((this.zze & 1) == 0) goto L5;
        return true;
    L5:
        return false;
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
        if ((this.zze & 16) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean zzk() {
        if ((this.zze & 8) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.zzkc
    protected final Object zzl(int r6, Object r7, Object r8) {
        int r9 = r6 - 1;
        if (r9 == 0) goto L20;
        if (r9 == 2) goto L18;
        if (r9 == 3) goto L16;
        zzef r10 = null;
        if (r9 == 4) goto L14;
        if (r9 == 5) goto L12;
        return null;
    L12:
        return zza;
    L14:
        return new zzem(r10);
    L16:
        return new zzeq();
    L18:
        return zzkc.zzbL(zza, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဇ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004", new Object[]{"zze", "zzf", zzeo.zza, "zzg", "zzh", "zzi", "zzj"});
    L20:
        return (byte) 1;
    }

    public final int zzm() {
        int r0 = zzep.zza(this.zzf);
        if (r0 != 0) goto L6;
        return 1;
    L6:
        return r0;
    }
}
