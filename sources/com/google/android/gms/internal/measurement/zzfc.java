package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfc extends zzkc implements zzlk {
    private static final zzfc zza = null;
    private int zze;
    private String zzf;
    private boolean zzg;
    private boolean zzh;
    private int zzi;

    static {
        zzfc r0 = new zzfc();
        zza = r0;
        zzkc.zzbM(zzfc.class, r0);
    }

    private zzfc() {
        this.zzf = "";
    }

    static /* synthetic */ zzfc zzb() {
        return zza;
    }

    static /* synthetic */ void zzd(zzfc r1, String r2) {
        r2.getClass();
        r1.zze |= 1;
        r1.zzf = r2;
    }

    public final int zza() {
        return this.zzi;
    }

    public final String zzc() {
        return this.zzf;
    }

    public final boolean zze() {
        return this.zzg;
    }

    public final boolean zzf() {
        return this.zzh;
    }

    public final boolean zzg() {
        if ((this.zze & 2) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean zzh() {
        if ((this.zze & 4) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean zzi() {
        if ((this.zze & 8) == 0) goto L6;
        return true;
    L6:
        return false;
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
        return new zzfb(r9);
    L16:
        return new zzfc();
    L18:
        return zzkc.zzbL(zza, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004င\u0003", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
    L20:
        return (byte) 1;
    }
}
