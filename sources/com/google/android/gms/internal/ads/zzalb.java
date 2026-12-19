package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
final class zzalb {
    private final zzalc zza;
    private final zzfu zzb;
    private int zzc;
    private int zzd;
    private boolean zze;

    zzalb() {
        this.zza = new zzalc();
        this.zzb = new zzfu(new byte[65025], 0);
        this.zzc = -1;
    }

    private final int zzf(int r6) {
        int r0 = 0;
        this.zzd = 0;
    L3:
        int r1 = this.zzd;
        int r2 = r6 + r1;
        zzalc r3 = this.zza;
        if (r2 >= r3.zzc) goto L7;
        this.zzd = r1 + 1;
        int r4 = r3.zzf[r2];
        r0 = r0 + r4;
        if (r4 == 255) goto L3;
    L7:
        return r0;
    }

    public final zzfu zza() {
        return this.zzb;
    }

    public final zzalc zzb() {
        return this.zza;
    }

    public final void zzc() {
        this.zza.zza();
        this.zzb.zzH(0);
        this.zzc = -1;
        this.zze = false;
    }

    public final void zzd() {
        zzfu r0 = this.zzb;
        if (r0.zzM().length != 65025) goto L5;
        return;
    L5:
        r0.zzI(Arrays.copyOf(r0.zzM(), Math.max(65025, r0.zze())), this.zzb.zze());
    }

    public final boolean zze(zzadv r7) throws IOException {
        if (this.zze == false) goto L6;
        this.zze = false;
        this.zzb.zzH(0);
    L6:
        boolean r2 = true;
        if (this.zze == true) goto L40;
        int r0 = this.zzc;
        if (r0 < 0) goto L11;
    L26:
        int r1 = zzf(r0);
        int r3 = this.zzc + this.zzd;
        if (r1 <= 0) goto L37;
        zzfu r4 = this.zzb;
        r4.zzE(r4.zze() + r1);
        zzfu r5 = this.zzb;
        if (zzady.zzd(r7, r5.zzM(), r5.zze(), r1) == false) goto L30;
        zzfu r6 = this.zzb;
        r6.zzJ(r6.zze() + r1);
        if (this.zza.zzf[r3 - 1] != 255) goto L35;
        r2 = false;
    L35:
        this.zze = r2;
        goto L37
    L30:
        return false;
    L37:
        if (r3 != this.zza.zzc) goto L39;
        r3 = -1;
    L39:
        this.zzc = r3;
        goto L6
    L11:
        if (this.zza.zzc(r7, -1) == false) goto L25;
        if (this.zza.zzb(r7, true) == false) goto L25;
        zzalc r8 = this.zza;
        int r9 = r8.zzd;
        if ((r8.zza & 1) == 1) goto L18;
    L20:
        r0 = 0;
    L22:
        if (zzady.zze(r7, r9) == false) goto L23;
        this.zzc = r0;
        goto L26
    L23:
        return false;
    L18:
        if (this.zzb.zze() != 0) goto L20;
        r9 = r9 + zzf(0);
        r0 = this.zzd;
    L25:
        return false;
    L40:
        return true;
    }
}
