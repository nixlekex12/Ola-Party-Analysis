package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.List;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes3.dex */
public final class zzagd implements zzadu {
    public static final zzaea zza = null;
    private final zzfu zzb;
    private final zzfu zzc;
    private final zzfu zzd;
    private final zzfu zze;
    private final zzage zzf;
    private zzadx zzg;
    private int zzh;
    private boolean zzi;
    private long zzj;
    private int zzk;
    private int zzl;
    private int zzm;
    private long zzn;
    private boolean zzo;
    private zzagb zzp;
    private zzagh zzq;

    static {
        zza = new zzagc();
    }

    public zzagd() {
        this.zzb = new zzfu(4);
        this.zzc = new zzfu(9);
        this.zzd = new zzfu(11);
        this.zze = new zzfu();
        this.zzf = new zzage();
        this.zzh = 1;
    }

    private final zzfu zza(zzadv r5) throws IOException {
        if (this.zzm <= this.zze.zzc()) goto L5;
        zzfu r0 = this.zze;
        int r1 = r0.zzc();
        r0.zzI(new byte[Math.max(r1 + r1, this.zzm)], 0);
    L6:
        this.zze.zzJ(this.zzm);
        zzadi r6 = (zzadi) r5;
        r6.zzn(this.zze.zzM(), 0, this.zzm, false);
        return this.zze;
    L5:
        this.zze.zzK(0);
        goto L6
    }

    @RequiresNonNull
    private final void zzg() {
        if (this.zzo == true) goto L6;
        this.zzg.zzO(new zzaes(-9223372036854775807L, 0));
        this.zzo = true;
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final int zzb(zzadv r17, zzaeq r18) throws IOException {
        zzeq.zzb(this.zzg);
    L3:
        int r2 = this.zzh;
        int r4 = 8;
        if (r2 != 1) goto L6;
        if (r17.zzn(this.zzc.zzM(), 0, 9, true) == false) goto L56;
        this.zzc.zzK(0);
        this.zzc.zzL(4);
        int r3 = this.zzc.zzm();
        int r5 = r3 & 4;
        int r6 = r3 & 1;
        if (r5 != 0) goto L60;
    L62:
        if (r6 != 0) goto L64;
    L66:
        this.zzg.zzD();
        this.zzk = this.zzc.zzg() - 5;
        this.zzh = 2;
        goto L3
    L64:
        if (this.zzq != null) goto L66;
        this.zzq = new zzagh(this.zzg.zzw(9, 2));
        goto L66
    L60:
        if (this.zzp != null) goto L62;
        this.zzp = new zzagb(this.zzg.zzw(8, 1));
        goto L62
    L56:
        return -1;
    L6:
        if (r2 != 2) goto L7;
        ((zzadi) r17).zzo(this.zzk, false);
        this.zzk = 0;
        this.zzh = 3;
        goto L3
    L7:
        if (r2 != 3) goto L8;
        if (r17.zzn(this.zzd.zzM(), 0, 11, true) == false) goto L51;
        this.zzd.zzK(0);
        this.zzl = this.zzd.zzm();
        this.zzm = this.zzd.zzo();
        this.zzn = this.zzd.zzo();
        this.zzn = ((this.zzd.zzm() << 24) | this.zzn) * 1000;
        this.zzd.zzL(3);
        this.zzh = 4;
        goto L3
    L51:
        return -1;
    L8:
        if (r2 != 4) goto L48;
        if (this.zzi == false) goto L13;
        long r7 = this.zzj + this.zzn;
    L16:
        int r14 = this.zzl;
        if (r14 == 8) goto L19;
        r4 = r14;
    L24:
        if (r4 != 9) goto L29;
        if (this.zzq == null) goto L35;
        zzg();
        zzagg r8 = this.zzq;
    L21:
        boolean r9 = r8.zzf(zza(r17), r7);
    L22:
        boolean r10 = true;
    L37:
        if (this.zzi == true) goto L44;
        if (r9 == false) goto L44;
        this.zzi = true;
        if (this.zzf.zzc() != (-9223372036854775807L)) goto L42;
        long r11 = -this.zzn;
    L43:
        this.zzj = r11;
        goto L44
    L42:
        r11 = 0;
    L44:
        this.zzk = 4;
        this.zzh = 2;
        if (r10 == false) goto L3;
        return 0;
    L35:
        ((zzadi) r17).zzo(this.zzm, false);
        r9 = false;
        r10 = false;
        goto L37
    L29:
        if (r4 != 18) goto L35;
        if (this.zzo == true) goto L35;
        r9 = this.zzf.zzf(zza(r17), r7);
        zzage r12 = this.zzf;
        long r13 = r12.zzc();
        if (r13 == (-9223372036854775807L)) goto L22;
        this.zzg.zzO(new zzaem(r12.zzd(), r12.zze(), r13));
        this.zzo = true;
        goto L22
    L19:
        if (this.zzp == null) goto L24;
        zzg();
        r8 = this.zzp;
        goto L21
    L13:
        if (this.zzf.zzc() != (-9223372036854775807L)) goto L15;
        r7 = 0;
        goto L16
    L15:
        r7 = this.zzn;
        goto L16
    L48:
        throw new IllegalStateException();
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final /* synthetic */ List zzc() {
        return zzgbc.zzm();
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final void zzd(zzadx r1) {
        this.zzg = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final void zze(long r3, long r5) {
        if (r3 != 0) goto L5;
        this.zzh = 1;
        this.zzi = false;
    L6:
        this.zzk = 0;
        return;
    L5:
        this.zzh = 3;
        goto L6
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final boolean zzf(zzadv r5) throws IOException {
        zzadi r1 = (zzadi) r5;
        r1.zzm(this.zzb.zzM(), 0, 3, false);
        this.zzb.zzK(0);
        if (this.zzb.zzo() == 4607062) goto L5;
        return false;
    L5:
        r1.zzm(this.zzb.zzM(), 0, 2, false);
        this.zzb.zzK(0);
        if ((this.zzb.zzq() & 250) == 0) goto L8;
        return false;
    L8:
        r1.zzm(this.zzb.zzM(), 0, 4, false);
        this.zzb.zzK(0);
        int r0 = this.zzb.zzg();
        r5.zzj();
        zzadi r6 = (zzadi) r5;
        r6.zzl(r0, false);
        r6.zzm(this.zzb.zzM(), 0, 4, false);
        this.zzb.zzK(0);
        if (this.zzb.zzg() != 0) goto L12;
        return true;
    L12:
        return false;
    }
}
