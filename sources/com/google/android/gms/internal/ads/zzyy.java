package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
final class zzyy extends zzza implements Comparable {
    private final int zze;
    private final boolean zzf;
    private final boolean zzg;
    private final boolean zzh;
    private final int zzi;
    private final int zzj;
    private final int zzk;
    private final int zzl;
    private final boolean zzm;

    /* JADX WARN: Multi-variable type inference failed */
    public zzyy(int r4, zzde r5, int r6, zzys r7, int r8, @Nullable String r9) {
        super(r4, r5, r6);
        int r10 = 0;
        this.zzf = zzze.zzo(r8, false);
        int r11 = this.zzd.zzf;
        int r12 = r7.zzy;
        if (1 == (r11 & 1)) goto L5;
        boolean r13 = false;
    L6:
        this.zzg = r13;
        if ((r11 & 2) == 0) goto L9;
        boolean r14 = true;
    L10:
        this.zzh = r14;
        if (r7.zzw.isEmpty() == false) goto L13;
        zzgbc r15 = zzgbc.zzn("");
    L14:
        int r16 = 0;
    L16:
        if (r16 >= r15.size()) goto L21;
        int r1 = zzze.zzc(this.zzd, (String) r15.get(r16), false);
        if (r1 > 0) goto L22;
        r16 = r16 + 1;
    L22:
        this.zzi = r16;
        this.zzj = r1;
        int r17 = zzze.zzb(this.zzd.zzg, r7.zzx);
        this.zzk = r17;
        if ((this.zzd.zzg & 1088) == 0) goto L25;
        boolean r18 = true;
    L26:
        this.zzm = r18;
        if (zzze.zzh(r9) != null) goto L29;
        boolean r19 = true;
    L30:
        int r20 = zzze.zzc(this.zzd, r9, r19);
        this.zzl = r20;
        if (r1 <= 0) goto L33;
    L42:
        boolean r21 = true;
    L44:
        if (zzze.zzo(r8, r7.zzT) == false) goto L47;
        if (r21 == false) goto L47;
        r10 = 1;
    L47:
        this.zze = r10;
        return;
    L33:
        if (r7.zzw.isEmpty() == false) goto L36;
        if (r17 > 0) goto L42;
    L36:
        if (this.zzg == true) goto L42;
        if (this.zzh == false) goto L41;
        if (r20 > 0) goto L42;
    L41:
        r21 = false;
        goto L44
    L29:
        r19 = false;
        goto L30
    L25:
        r18 = false;
        goto L26
    L21:
        r16 = Integer.MAX_VALUE;
        r1 = 0;
        goto L22
    L13:
        r15 = r7.zzw;
        goto L14
    L9:
        r14 = false;
        goto L10
    L5:
        r13 = true;
        goto L6
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object r1) {
        return zza((zzyy) r1);
    }

    public final int zza(zzyy r5) {
        zzgar r0 = zzgar.zzk().zze(this.zzf, r5.zzf).zzd(Integer.valueOf(this.zzi), Integer.valueOf(r5.zzi), zzgcn.zzc().zza()).zzb(this.zzj, r5.zzj).zzb(this.zzk, r5.zzk).zze(this.zzg, r5.zzg);
        Boolean r1 = Boolean.valueOf(this.zzh);
        Boolean r2 = Boolean.valueOf(r5.zzh);
        if (this.zzj != 0) goto L5;
        zzgcn r3 = zzgcn.zzc();
    L6:
        zzgar r4 = r0.zzd(r1, r2, r3).zzb(this.zzl, r5.zzl);
        if (this.zzk != 0) goto L10;
        r4 = r4.zzf(this.zzm, r5.zzm);
    L10:
        return r4.zza();
    L5:
        r3 = zzgcn.zzc().zza();
        goto L6
    }

    @Override // com.google.android.gms.internal.ads.zzza
    public final int zzb() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzza
    public final /* bridge */ /* synthetic */ boolean zzc(zzza r1) {
        zzyy r2 = (zzyy) r1;
        return false;
    }
}
