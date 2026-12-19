package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzex extends zzkc implements zzlk {
    private static final zzex zza = null;
    private int zze;
    private int zzf;
    private String zzg;
    private boolean zzh;
    private zzkj zzi;

    static {
        zzex r0 = new zzex();
        zza = r0;
        zzkc.zzbM(zzex.class, r0);
    }

    private zzex() {
        this.zzg = "";
        this.zzi = zzkc.zzbG();
    }

    static /* synthetic */ zzex zzb() {
        return zza;
    }

    public static zzex zzc() {
        return zza;
    }

    public final int zza() {
        return this.zzi.size();
    }

    public final String zzd() {
        return this.zzg;
    }

    public final List zze() {
        return this.zzi;
    }

    public final boolean zzf() {
        return this.zzh;
    }

    public final boolean zzg() {
        if ((this.zze & 4) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean zzh() {
        if ((this.zze & 2) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean zzi() {
        if ((this.zze & 1) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    public final int zzj() {
        int r0 = zzew.zza(this.zzf);
        if (r0 != 0) goto L6;
        return 1;
    L6:
        return r0;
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
        return new zzet(r10);
    L16:
        return new zzex();
    L18:
        return zzkc.zzbL(zza, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001ဌ\u0000\u0002ဈ\u0001\u0003ဇ\u0002\u0004\u001a", new Object[]{"zze", "zzf", zzev.zza, "zzg", "zzh", "zzi"});
    L20:
        return (byte) 1;
    }
}
