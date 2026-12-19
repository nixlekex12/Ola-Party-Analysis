package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class zzalc {
    public int zza;
    public long zzb;
    public int zzc;
    public int zzd;
    public int zze;
    public final int[] zzf;
    private final zzfu zzg;

    zzalc() {
        this.zzf = new int[255];
        this.zzg = new zzfu(255);
    }

    public final void zza() {
        this.zza = 0;
        this.zzb = 0;
        this.zzc = 0;
        this.zzd = 0;
        this.zze = 0;
    }

    public final boolean zzb(zzadv r7, boolean r8) throws IOException {
        zza();
        this.zzg.zzH(27);
        int r2 = 0;
        if (zzady.zzc(r7, this.zzg.zzM(), 0, 27, r8) == true) goto L5;
    L20:
        return false;
    L5:
        if (this.zzg.zzu() != 1332176723) goto L20;
        if (this.zzg.zzm() == 0) goto L13;
        if (r8 == false) goto L12;
        return false;
    L12:
        throw zzch.zzc("unsupported bit stream revision");
    L13:
        this.zza = this.zzg.zzm();
        this.zzb = this.zzg.zzr();
        this.zzg.zzs();
        this.zzg.zzs();
        this.zzg.zzs();
        int r0 = this.zzg.zzm();
        this.zzc = r0;
        this.zzd = r0 + 27;
        this.zzg.zzH(r0);
        if (zzady.zzc(r7, this.zzg.zzM(), 0, this.zzc, r8) == false) goto L20;
    L16:
        if (r2 >= this.zzc) goto L18;
        this.zzf[r2] = this.zzg.zzm();
        this.zze += this.zzf[r2];
        r2 = r2 + 1;
        goto L16
    L18:
        return true;
    }

    public final boolean zzc(zzadv r9, long r10) throws IOException {
        if (r9.zzf() != r9.zze()) goto L5;
        boolean r0 = true;
    L6:
        zzeq.zzd(r0);
        this.zzg.zzH(4);
    L8:
        if (r10 == (-1)) goto L13;
        if ((r9.zzf() + 4) < r10) goto L13;
    L19:
        if (r10 == (-1)) goto L23;
        if (r9.zzf() < r10) goto L23;
    L24:
        return false;
    L23:
        if (r9.zzc(1) != (-1)) goto L19;
    L13:
        if (zzady.zzc(r9, this.zzg.zzM(), 0, 4, true) == false) goto L19;
        this.zzg.zzK(0);
        if (this.zzg.zzu() == 1332176723) goto L17;
        ((zzadi) r9).zzo(1, false);
        goto L8
    L17:
        r9.zzj();
        return true;
    L5:
        r0 = false;
        goto L6
    }
}
