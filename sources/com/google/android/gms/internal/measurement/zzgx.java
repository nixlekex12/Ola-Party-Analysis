package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgx extends zzkc implements zzlk {
    private static final zzgx zza = null;
    private int zze;
    private int zzf;
    private zzkj zzg;
    private String zzh;
    private String zzi;
    private boolean zzj;
    private double zzk;

    static {
        zzgx r0 = new zzgx();
        zza = r0;
        zzkc.zzbM(zzgx.class, r0);
    }

    private zzgx() {
        this.zzg = zzkc.zzbG();
        this.zzh = "";
        this.zzi = "";
    }

    static /* synthetic */ zzgx zzb() {
        return zza;
    }

    public final double zza() {
        return this.zzk;
    }

    public final String zzc() {
        return this.zzh;
    }

    public final String zzd() {
        return this.zzi;
    }

    public final List zze() {
        return this.zzg;
    }

    public final boolean zzf() {
        return this.zzj;
    }

    public final boolean zzg() {
        if ((this.zze & 8) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean zzh() {
        if ((this.zze & 16) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean zzi() {
        if ((this.zze & 4) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final int zzj() {
        int r0 = zzgw.zza(this.zzf);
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
        zzgm r10 = null;
        if (r9 == 4) goto L14;
        if (r9 == 5) goto L12;
        return null;
    L12:
        return zza;
    L14:
        return new zzgt(r10);
    L16:
        return new zzgx();
    L18:
        return zzkc.zzbL(zza, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001ဌ\u0000\u0002\u001b\u0003ဈ\u0001\u0004ဈ\u0002\u0005ဇ\u0003\u0006က\u0004", new Object[]{"zze", "zzf", zzgv.zza, "zzg", zzgx.class, "zzh", "zzi", "zzj", "zzk"});
    L20:
        return (byte) 1;
    }
}
