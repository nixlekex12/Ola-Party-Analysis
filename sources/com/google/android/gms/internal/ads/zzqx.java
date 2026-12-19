package com.google.android.gms.internal.ads;

import android.media.AudioTrack;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
final class zzqx {

    @Nullable
    private final zzqw zza;
    private int zzb;
    private long zzc;
    private long zzd;
    private long zze;
    private long zzf;

    public zzqx(AudioTrack r2) {
        this.zza = new zzqw(r2);
        zzh(0);
    }

    private final void zzh(int r7) {
        this.zzb = r7;
        long r0 = 10000;
        if (r7 != 0) goto L5;
        this.zze = 0;
        this.zzf = -1;
        this.zzc = System.nanoTime() / 1000;
    L11:
        this.zzd = r0;
        return;
    L5:
        if (r7 != 1) goto L7;
        this.zzd = 10000;
        return;
    L7:
        if (r7 != 2) goto L9;
    L13:
        r0 = 10000000;
        goto L11
    L9:
        if (r7 == 3) goto L13;
        r0 = 500000;
        goto L11
    }

    public final long zza() {
        return this.zza.zza();
    }

    public final long zzb() {
        return this.zza.zzb();
    }

    public final void zzc() {
        if (this.zzb != 4) goto L6;
        zzh(0);
        return;
    }

    public final void zzd() {
        zzh(4);
    }

    public final void zze() {
        zzh(0);
    }

    public final boolean zzf() {
        if (this.zzb != 2) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean zzg(long r7) {
        if ((r7 - this.zze) >= this.zzd) goto L5;
        return false;
    L5:
        this.zze = r7;
        boolean r0 = this.zza.zzc();
        int r1 = this.zzb;
        if (r1 != 0) goto L8;
        if (r0 == false) goto L34;
        if (this.zza.zzb() < this.zzc) goto L42;
        this.zzf = this.zza.zza();
        zzh(1);
        return true;
    L42:
        return false;
    L34:
        if ((r7 - this.zzc) <= 500000) goto L40;
        zzh(3);
        return false;
    L40:
        return false;
    L8:
        if (r1 == 1) goto L20;
        if (r1 == 2) goto L16;
        if (r1 != 3) goto L35;
        if (r0 == false) goto L41;
        zzh(0);
        return true;
    L41:
        return false;
    L35:
        return r0;
    L16:
        if (r0 == false) goto L18;
    L17:
        return true;
    L18:
        zzh(0);
        return false;
    L20:
        if (r0 == true) goto L22;
        zzh(0);
        return false;
    L22:
        if (this.zza.zza() <= this.zzf) goto L17;
        zzh(2);
        return true;
    }
}
