package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class zzdl {
    private static final String zzF = null;
    private static final String zzG = null;
    private static final String zzH = null;
    private static final String zzI = null;
    private static final String zzJ = null;
    private static final String zzK = null;
    private static final String zzL = null;
    private static final String zzM = null;
    private static final String zzN = null;
    private static final String zzO = null;
    private static final String zzP = null;
    private static final String zzQ = null;
    private static final String zzR = null;
    private static final String zzS = null;
    private static final String zzT = null;
    private static final String zzU = null;
    private static final String zzV = null;
    private static final String zzW = null;
    private static final String zzX = null;
    private static final String zzY = null;
    private static final String zzZ = null;
    public static final zzdl zza = null;
    private static final String zzaa = null;
    private static final String zzab = null;
    private static final String zzac = null;
    private static final String zzad = null;
    private static final String zzae = null;
    private static final String zzaf = null;
    private static final String zzag = null;
    private static final String zzah = null;
    private static final String zzai = null;
    private static final String zzaj = null;

    @Deprecated
    public static final zzdl zzb = null;

    @Deprecated
    public static final zzn zzc = null;
    public final boolean zzA;
    public final boolean zzB;
    public final boolean zzC;
    public final zzgbf zzD;
    public final zzgbh zzE;
    public final int zzd;
    public final int zze;
    public final int zzf;
    public final int zzg;
    public final int zzh;
    public final int zzi;
    public final int zzj;
    public final int zzk;
    public final int zzl;
    public final int zzm;
    public final boolean zzn;
    public final zzgbc zzo;
    public final int zzp;
    public final zzgbc zzq;
    public final int zzr;
    public final int zzs;
    public final int zzt;
    public final zzgbc zzu;
    public final zzdj zzv;
    public final zzgbc zzw;
    public final int zzx;
    public final int zzy;
    public final boolean zzz;

    static {
        zzdl r1 = new zzdl(new zzdk());
        zza = r1;
        zzb = r1;
        zzF = Integer.toString(1, 36);
        zzG = Integer.toString(2, 36);
        zzH = Integer.toString(3, 36);
        zzI = Integer.toString(4, 36);
        zzJ = Integer.toString(5, 36);
        zzK = Integer.toString(6, 36);
        zzL = Integer.toString(7, 36);
        zzM = Integer.toString(8, 36);
        zzN = Integer.toString(9, 36);
        zzO = Integer.toString(10, 36);
        zzP = Integer.toString(11, 36);
        zzQ = Integer.toString(12, 36);
        zzR = Integer.toString(13, 36);
        zzS = Integer.toString(14, 36);
        zzT = Integer.toString(15, 36);
        zzU = Integer.toString(16, 36);
        zzV = Integer.toString(17, 36);
        zzW = Integer.toString(18, 36);
        zzX = Integer.toString(19, 36);
        zzY = Integer.toString(20, 36);
        zzZ = Integer.toString(21, 36);
        zzaa = Integer.toString(22, 36);
        zzab = Integer.toString(23, 36);
        zzac = Integer.toString(24, 36);
        zzad = Integer.toString(25, 36);
        zzae = Integer.toString(26, 36);
        zzaf = Integer.toString(27, 36);
        zzag = Integer.toString(28, 36);
        zzah = Integer.toString(29, 36);
        zzai = Integer.toString(30, 36);
        zzaj = Integer.toString(31, 36);
        zzc = new zzdh();
    }

    protected zzdl(zzdk r4) {
        this.zzd = Integer.MAX_VALUE;
        this.zze = Integer.MAX_VALUE;
        this.zzf = Integer.MAX_VALUE;
        this.zzg = Integer.MAX_VALUE;
        this.zzl = zzdk.zzc(r4);
        this.zzm = zzdk.zzb(r4);
        this.zzn = zzdk.zzm(r4);
        this.zzo = zzdk.zzj(r4);
        this.zzp = 0;
        this.zzq = zzdk.zzg(r4);
        this.zzr = 0;
        this.zzs = Integer.MAX_VALUE;
        this.zzt = Integer.MAX_VALUE;
        this.zzu = zzdk.zzh(r4);
        this.zzv = zzdk.zzd(r4);
        this.zzw = zzdk.zzi(r4);
        this.zzx = zzdk.zza(r4);
        this.zzy = 0;
        this.zzz = false;
        this.zzA = false;
        this.zzB = false;
        this.zzC = false;
        this.zzD = zzgbf.zzc(zzdk.zzk(r4));
        this.zzE = zzgbh.zzl(zzdk.zzl(r4));
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L33:
        return false;
    L8:
        if (getClass() != r5.getClass()) goto L33;
        zzdl r6 = (zzdl) r5;
        if (this.zzn != r6.zzn) goto L33;
        if (this.zzl != r6.zzl) goto L33;
        if (this.zzm != r6.zzm) goto L33;
        if (this.zzo.equals(r6.zzo) == false) goto L33;
        if (this.zzq.equals(r6.zzq) == false) goto L33;
        if (this.zzu.equals(r6.zzu) == false) goto L33;
        if (this.zzv.equals(r6.zzv) == false) goto L33;
        if (this.zzw.equals(r6.zzw) == false) goto L33;
        if (this.zzx != r6.zzx) goto L33;
        if (this.zzD.equals(r6.zzD) == false) goto L33;
        if (this.zzE.equals(r6.zzE) == false) goto L33;
        return true;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((this.zzn ? 1 : 0) - 1048002209) * 31) + this.zzl) * 31) + this.zzm) * 31) + this.zzo.hashCode()) * 961) + this.zzq.hashCode()) * 961) + Integer.MAX_VALUE) * 31) + Integer.MAX_VALUE) * 31) + this.zzu.hashCode()) * 31) + 29791) * 31) + this.zzw.hashCode()) * 31) + this.zzx) * 887503681) + this.zzD.hashCode()) * 31) + this.zzE.hashCode();
    }
}
