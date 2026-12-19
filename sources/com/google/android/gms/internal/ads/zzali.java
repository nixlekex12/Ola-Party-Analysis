package com.google.android.gms.internal.ads;

import java.io.IOException;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzali {
    private final zzalb zza;
    private zzafa zzb;
    private zzadx zzc;
    private zzald zzd;
    private long zze;
    private long zzf;
    private long zzg;
    private int zzh;
    private int zzi;
    private zzalf zzj;
    private long zzk;
    private boolean zzl;
    private boolean zzm;

    public zzali() {
        this.zza = new zzalb();
        this.zzj = new zzalf();
    }

    protected abstract long zza(zzfu r1);

    protected void zzb(boolean r5) {
        if (r5 == false) goto L5;
        this.zzj = new zzalf();
        this.zzf = 0;
        int r6 = 0;
    L6:
        this.zzh = r6;
        this.zze = -1;
        this.zzg = 0;
        return;
    L5:
        r6 = 1;
        goto L6
    }

    @EnsuresNonNullIf
    protected abstract boolean zzc(zzfu r1, long r2, zzalf r4) throws IOException;

    final int zze(zzadv r22, zzaeq r23) throws IOException {
        zzeq.zzb(this.zzb);
        int r1 = zzgd.zza;
        int r2 = this.zzh;
        if (r2 == 0) goto L29;
        if (r2 == 1) goto L26;
        if (r2 != 2) goto L55;
        long r7 = this.zzd.zzd(r22);
        if (r7 < 0) goto L11;
        r23.zza = r7;
        return 1;
    L11:
        if (r7 >= (-1)) goto L14;
        zzi(-(r7 + 2));
    L14:
        if (this.zzl == true) goto L17;
        zzaet r3 = this.zzd.zze();
        zzeq.zzb(r3);
        this.zzc.zzO(r3);
        this.zzl = true;
    L17:
        if (this.zzk <= 0) goto L19;
    L20:
        this.zzk = 0;
        zzfu r0 = this.zza.zza();
        long r4 = zza(r0);
        if (r4 < 0) goto L25;
        long r5 = this.zzg;
        if ((r5 + r4) < this.zze) goto L25;
        long r15 = zzf(r5);
        zzaey.zzb(this.zzb, r0, r0.zze());
        this.zzb.zzs(r15, 1, r0.zze(), 0, null);
        this.zze = -1;
    L25:
        this.zzg += r4;
    L49:
        return 0;
    L19:
        if (this.zza.zze(r22) == true) goto L20;
    L30:
        this.zzh = 3;
        return -1;
    L55:
        return -1;
    L26:
        ((zzadi) r22).zzo((int) this.zzf, false);
        this.zzh = 2;
        return 0;
    L29:
        if (this.zza.zze(r22) == false) goto L30;
        long r8 = r22.zzf();
        long r9 = this.zzf;
        this.zzk = r8 - r9;
        if (zzc(this.zza.zza(), r9, this.zzj) == false) goto L34;
        this.zzf = r22.zzf();
        goto L29
    L34:
        zzan r6 = this.zzj.zza;
        this.zzi = r6.zzB;
        if (this.zzm == true) goto L37;
        this.zzb.zzl(r6);
        this.zzm = true;
    L37:
        zzald r10 = this.zzj.zzb;
        if (r10 == null) goto L41;
        this.zzd = r10;
    L48:
        this.zzh = 2;
        this.zza.zzd();
        goto L49
    L41:
        if (r22.zzd() != (-1)) goto L43;
        this.zzd = new zzalh(null);
        goto L48
    L43:
        zzalc r11 = this.zza.zzb();
        if ((r11.zza & 4) == 0) goto L46;
        boolean r12 = true;
    L47:
        this.zzd = new zzakw(this, this.zzf, r22.zzd(), r11.zzd + r11.zze, r11.zzb, r12);
        goto L48
    L46:
        r12 = false;
        goto L47
    }

    protected final long zzf(long r5) {
        long r6 = r5 * 1000000;
        return r6 / ((long) this.zzi);
    }

    protected final long zzg(long r3) {
        return (((long) this.zzi) * r3) / 1000000;
    }

    final void zzh(zzadx r1, zzafa r2) {
        this.zzc = r1;
        this.zzb = r2;
        zzb(true);
    }

    protected void zzi(long r1) {
        this.zzg = r1;
    }

    final void zzj(long r4, long r6) {
        this.zza.zzc();
        if (r4 != 0) goto L7;
        zzb(!this.zzl);
        return;
    L7:
        if (this.zzh == 0) goto L10;
        long r5 = zzg(r6);
        this.zze = r5;
        zzald r7 = this.zzd;
        int r8 = zzgd.zza;
        r7.zzg(r5);
        this.zzh = 2;
        return;
    }
}
