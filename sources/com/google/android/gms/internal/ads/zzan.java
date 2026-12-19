package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzan {
    private static final zzan zzI = null;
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

    @Deprecated
    public static final zzn zza = null;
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
    private static final String zzak = null;
    private static final String zzal = null;
    private static final String zzam = null;
    private static final String zzan = null;
    private static final String zzao = null;
    private static final String zzap = null;
    public final int zzA;
    public final int zzB;
    public final int zzC;
    public final int zzD;
    public final int zzE;
    public final int zzF;
    public final int zzG;
    public final int zzH;
    private int zzaq;

    @Nullable
    public final String zzb;

    @Nullable
    public final String zzc;
    public final List zzd;

    @Nullable
    public final String zze;
    public final int zzf;
    public final int zzg;
    public final int zzh;
    public final int zzi;
    public final int zzj;

    @Nullable
    public final String zzk;

    @Nullable
    public final zzcd zzl;

    @Nullable
    public final String zzm;

    @Nullable
    public final String zzn;
    public final int zzo;
    public final List zzp;

    @Nullable
    public final zzae zzq;
    public final long zzr;
    public final int zzs;
    public final int zzt;
    public final float zzu;
    public final int zzv;
    public final float zzw;

    @Nullable
    public final byte[] zzx;
    public final int zzy;

    @Nullable
    public final zzt zzz;

    static {
        zzI = new zzan(new zzal());
        zzJ = Integer.toString(0, 36);
        zzK = Integer.toString(1, 36);
        zzL = Integer.toString(2, 36);
        zzM = Integer.toString(3, 36);
        zzN = Integer.toString(4, 36);
        zzO = Integer.toString(5, 36);
        zzP = Integer.toString(6, 36);
        zzQ = Integer.toString(7, 36);
        zzR = Integer.toString(8, 36);
        zzS = Integer.toString(9, 36);
        zzT = Integer.toString(10, 36);
        zzU = Integer.toString(11, 36);
        zzV = Integer.toString(12, 36);
        zzW = Integer.toString(13, 36);
        zzX = Integer.toString(14, 36);
        zzY = Integer.toString(15, 36);
        zzZ = Integer.toString(16, 36);
        zzaa = Integer.toString(17, 36);
        zzab = Integer.toString(18, 36);
        zzac = Integer.toString(19, 36);
        zzad = Integer.toString(20, 36);
        zzae = Integer.toString(21, 36);
        zzaf = Integer.toString(22, 36);
        zzag = Integer.toString(23, 36);
        zzah = Integer.toString(24, 36);
        zzai = Integer.toString(25, 36);
        zzaj = Integer.toString(26, 36);
        zzak = Integer.toString(27, 36);
        zzal = Integer.toString(28, 36);
        zzam = Integer.toString(29, 36);
        zzan = Integer.toString(30, 36);
        zzao = Integer.toString(31, 36);
        zzap = Integer.toString(32, 36);
        zza = new zzai();
    }

    private zzan(final zzal r8) {
        this.zzb = zzal.zzah(r8);
        String r0 = zzgd.zzD(zzal.zzaj(r8));
        this.zze = r0;
        int r3 = 0;
        if (zzal.zzam(r8).isEmpty() == false) goto L10;
        if (zzal.zzai(r8) == null) goto L10;
        List r1 = zzgbc.zzn(new zzas(r0, zzal.zzai(r8)));
    L7:
        this.zzd = r1;
        String r2 = zzal.zzai(r8);
    L8:
        this.zzc = r2;
        this.zzf = zzal.zzq(r8);
        this.zzg = zzal.zzn(r8);
        int r4 = zzal.zzd(r8);
        this.zzh = r4;
        int r5 = zzal.zzm(r8);
        this.zzi = r5;
        if (r5 == (-1)) goto L32;
        r4 = r5;
    L32:
        this.zzj = r4;
        this.zzk = zzal.zzaf(r8);
        this.zzl = zzal.zzae(r8);
        this.zzm = zzal.zzag(r8);
        this.zzn = zzal.zzak(r8);
        this.zzo = zzal.zzk(r8);
        if (zzal.zzal(r8) != null) goto L35;
        List r6 = Collections.emptyList();
    L36:
        this.zzp = r6;
        zzae r7 = zzal.zzv(r8);
        this.zzq = r7;
        this.zzr = zzal.zzt(r8);
        this.zzs = zzal.zzs(r8);
        this.zzt = zzal.zzj(r8);
        this.zzu = zzal.zza(r8);
        if (zzal.zzo(r8) != (-1)) goto L39;
        int r9 = 0;
    L40:
        this.zzv = r9;
        if (zzal.zzb(r8) != (-1.0f)) goto L43;
        float r10 = 1.0f;
    L44:
        this.zzw = r10;
        this.zzx = zzal.zzan(r8);
        this.zzy = zzal.zzr(r8);
        this.zzz = zzal.zzu(r8);
        this.zzA = zzal.zze(r8);
        this.zzB = zzal.zzp(r8);
        this.zzC = zzal.zzl(r8);
        if (zzal.zzh(r8) != (-1)) goto L47;
        int r11 = 0;
    L48:
        this.zzD = r11;
        if (zzal.zzi(r8) == (-1)) goto L52;
        r3 = zzal.zzi(r8);
    L52:
        this.zzE = r3;
        this.zzF = zzal.zzc(r8);
        this.zzG = zzal.zzg(r8);
        if (zzal.zzf(r8) != 0) goto L57;
        if (r7 == null) goto L57;
        this.zzH = 1;
        return;
    L57:
        this.zzH = zzal.zzf(r8);
        return;
    L47:
        r11 = zzal.zzh(r8);
        goto L48
    L43:
        r10 = zzal.zzb(r8);
        goto L44
    L39:
        r9 = zzal.zzo(r8);
        goto L40
    L35:
        r6 = zzal.zzal(r8);
    L10:
        if (zzal.zzam(r8).isEmpty() == true) goto L21;
        if (zzal.zzai(r8) != null) goto L21;
        this.zzd = zzal.zzam(r8);
        List r12 = zzal.zzam(r8);
        Iterator r13 = r12.iterator();
    L15:
        if (r13.hasNext() == false) goto L19;
        zzas r14 = (zzas) r13.next();
        if (TextUtils.equals(r14.zza, r0) == false) goto L15;
        r2 = r14.zzb;
        goto L8
    L19:
        r2 = ((zzas) r12.get(0)).zzb;
    L21:
        if (zzal.zzam(r8).isEmpty() == false) goto L25;
        if (zzal.zzai(r8) != null) goto L25;
    L26:
        boolean r15 = true;
    L28:
        zzeq.zzf(r15);
        r1 = zzal.zzam(r8);
    L25:
        if (e.a(d.a(zzal.zzam(r8)), new zzaj(r8)) == true) goto L26;
        r15 = false;
        goto L28
    }

    /* synthetic */ zzan(zzal r1, zzam r2) {
        this(r1);
    }

    public final boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if (r8 != null) goto L8;
    L80:
        return false;
    L8:
        if (zzan.class != r8.getClass()) goto L80;
        zzan r9 = (zzan) r8;
        int r2 = this.zzaq;
        if (r2 == 0) goto L18;
        int r3 = r9.zzaq;
        if (r3 == 0) goto L18;
        if (r2 == r3) goto L18;
        return false;
    L18:
        if (this.zzf != r9.zzf) goto L80;
        if (this.zzg != r9.zzg) goto L80;
        if (this.zzh != r9.zzh) goto L80;
        if (this.zzi != r9.zzi) goto L80;
        if (this.zzo != r9.zzo) goto L80;
        if (this.zzr != r9.zzr) goto L80;
        if (this.zzs != r9.zzs) goto L80;
        if (this.zzt != r9.zzt) goto L80;
        if (this.zzv != r9.zzv) goto L80;
        if (this.zzy != r9.zzy) goto L80;
        if (this.zzA != r9.zzA) goto L80;
        if (this.zzB != r9.zzB) goto L80;
        if (this.zzC != r9.zzC) goto L80;
        if (this.zzD != r9.zzD) goto L80;
        if (this.zzE != r9.zzE) goto L80;
        if (this.zzF != r9.zzF) goto L80;
        if (this.zzH != r9.zzH) goto L80;
        if (Float.compare(this.zzu, r9.zzu) != 0) goto L80;
        if (Float.compare(this.zzw, r9.zzw) != 0) goto L80;
        if (zzgd.zzG(this.zzb, r9.zzb) == false) goto L80;
        if (zzgd.zzG(this.zzc, r9.zzc) == false) goto L80;
        if (this.zzd.equals(r9.zzd) == false) goto L80;
        if (zzgd.zzG(this.zzk, r9.zzk) == false) goto L80;
        if (zzgd.zzG(this.zzm, r9.zzm) == false) goto L80;
        if (zzgd.zzG(this.zzn, r9.zzn) == false) goto L80;
        if (zzgd.zzG(this.zze, r9.zze) == false) goto L80;
        if (Arrays.equals(this.zzx, r9.zzx) == false) goto L80;
        if (zzgd.zzG(this.zzl, r9.zzl) == false) goto L80;
        if (zzgd.zzG(this.zzz, r9.zzz) == false) goto L80;
        if (zzgd.zzG(this.zzq, r9.zzq) == false) goto L80;
        if (zzd(r9) == false) goto L80;
        return true;
    }

    public final int hashCode() {
        int r0 = this.zzaq;
        if (r0 != 0) goto L34;
        String r1 = this.zzb;
        int r2 = 0;
        if (r1 != null) goto L7;
        int r3 = 0;
    L8:
        String r4 = this.zzc;
        if (r4 != null) goto L11;
        int r5 = 0;
    L12:
        int r6 = ((((r3 + 527) * 31) + r5) * 31) + this.zzd.hashCode();
        String r7 = this.zze;
        if (r7 != null) goto L15;
        int r8 = 0;
    L16:
        int r9 = ((((((((((r6 * 31) + r8) * 31) + this.zzf) * 31) + this.zzg) * 31) + this.zzh) * 31) + this.zzi) * 31;
        String r10 = this.zzk;
        if (r10 != null) goto L19;
        int r11 = 0;
    L20:
        int r12 = (r9 + r11) * 31;
        zzcd r13 = this.zzl;
        if (r13 != null) goto L23;
        int r14 = 0;
    L24:
        int r15 = (r12 + r14) * 31;
        String r16 = this.zzm;
        if (r16 != null) goto L27;
        int r17 = 0;
    L28:
        int r18 = (r15 + r17) * 31;
        String r19 = this.zzn;
        if (r19 == null) goto L32;
        r2 = r19.hashCode();
    L32:
        int r20 = ((((((((((((((((((((((((((((((((((r18 + r2) * 31) + this.zzo) * 31) + ((int) this.zzr)) * 31) + this.zzs) * 31) + this.zzt) * 31) + Float.floatToIntBits(this.zzu)) * 31) + this.zzv) * 31) + Float.floatToIntBits(this.zzw)) * 31) + this.zzy) * 31) + this.zzA) * 31) + this.zzB) * 31) + this.zzC) * 31) + this.zzD) * 31) + this.zzE) * 31) + this.zzF) * 31) - 1) * 31) - 1) * 31) + this.zzH;
        this.zzaq = r20;
        return r20;
    L27:
        r17 = r16.hashCode();
        goto L28
    L23:
        r14 = r13.hashCode();
        goto L24
    L19:
        r11 = r10.hashCode();
        goto L20
    L15:
        r8 = r7.hashCode();
        goto L16
    L11:
        r5 = r4.hashCode();
        goto L12
    L7:
        r3 = r1.hashCode();
        goto L8
    L34:
        return r0;
    }

    public final String toString() {
        return "Format(" + this.zzb + ", " + this.zzc + ", " + this.zzm + ", " + this.zzn + ", " + this.zzk + ", " + this.zzj + ", " + this.zze + ", [" + this.zzs + ", " + this.zzt + ", " + this.zzu + ", " + String.valueOf(this.zzz) + "], [" + this.zzA + ", " + this.zzB + "])";
    }

    public final int zza() {
        int r0 = this.zzs;
        if (r0 == (-1)) goto L9;
        int r2 = this.zzt;
        if (r2 == (-1)) goto L9;
        return r0 * r2;
    L9:
        return -1;
    }

    public final zzal zzb() {
        return new zzal(this, null);
    }

    public final zzan zzc(int r3) {
        zzal r0 = new zzal(this, null);
        r0.zzC(r3);
        return new zzan(r0);
    }

    public final boolean zzd(zzan r5) {
        if (this.zzp.size() != r5.zzp.size()) goto L13;
        int r0 = 0;
    L6:
        if (r0 >= this.zzp.size()) goto L11;
        if (Arrays.equals((byte[]) this.zzp.get(r0), (byte[]) r5.zzp.get(r0)) == false) goto L9;
        r0 = r0 + 1;
        goto L6
    L9:
        return false;
    L11:
        return true;
    L13:
        return false;
    }
}
