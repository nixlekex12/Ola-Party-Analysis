package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzafb {
    private final byte[] zza;
    private boolean zzb;
    private int zzc;
    private long zzd;
    private int zze;
    private int zzf;
    private int zzg;

    public zzafb() {
        this.zza = new byte[10];
    }

    public final void zza(zzafa r9, @Nullable zzaez r10) {
        if (this.zzc <= 0) goto L6;
        r9.zzs(this.zzd, this.zze, this.zzf, this.zzg, r10);
        this.zzc = 0;
        return;
    }

    public final void zzb() {
        this.zzb = false;
        this.zzc = 0;
    }

    public final void zzc(zzafa r4, long r5, int r7, int r8, int r9, @Nullable zzaez r10) {
        if (this.zzg > (r8 + r9)) goto L5;
        boolean r0 = true;
    L6:
        zzeq.zzg(r0, "TrueHD chunk samples must be contiguous in the sample queue.");
        if (this.zzb == false) goto L17;
        int r1 = this.zzc;
        int r2 = r1 + 1;
        this.zzc = r2;
        if (r1 != 0) goto L12;
        this.zzd = r5;
        this.zze = r7;
        this.zzf = 0;
    L12:
        this.zzf += r8;
        this.zzg = r9;
        if (r2 < 16) goto L16;
        zza(r4, r10);
        return;
    L16:
        return;
    L17:
        return;
    L5:
        r0 = false;
        goto L6
    }

    public final void zzd(zzadv r4) throws IOException {
        if (this.zzb == true) goto L19;
        r4.zzh(this.zza, 0, 10);
        r4.zzj();
        byte[] r5 = this.zza;
        int r0 = zzact.zza;
        if (r5[4] == (-8)) goto L8;
        return;
    L8:
        if (r5[5] == 114) goto L10;
        return;
    L10:
        if (r5[6] == 111) goto L12;
        return;
    L12:
        if ((r5[7] & 254) != 186) goto L18;
        this.zzb = true;
        return;
    L18:
        return;
    }
}
