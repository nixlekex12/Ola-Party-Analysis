package com.google.android.gms.internal.ads;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.media.AudioTrack$Builder;
import com.applovin.impl.k30;
import com.applovin.impl.l30;
import com.applovin.impl.m30;
import com.applovin.impl.n30;
import com.applovin.impl.o30;
import com.applovin.impl.p30;
import com.applovin.impl.q30;

/* JADX INFO: loaded from: classes3.dex */
final class zzrm {
    public final zzan zza;
    public final int zzb;
    public final int zzc;
    public final int zzd;
    public final int zze;
    public final int zzf;
    public final int zzg;
    public final int zzh;
    public final zzdw zzi;
    public final boolean zzj;
    public final boolean zzk;
    public final boolean zzl;

    public zzrm(zzan r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, zzdw r9, boolean r10, boolean r11, boolean r12) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
        this.zzf = r6;
        this.zzg = r7;
        this.zzh = r8;
        this.zzi = r9;
    }

    public final AudioTrack zza(zzk r12, int r13) throws zzqr {
    L17:
        e = move-exception;
        throw new zzqr(0, this.zze, this.zzf, this.zzh, this.zza, zzc(), e);
    L3:
        if (zzgd.zza < 29) goto L10;
        AudioFormat r0 = zzgd.zzw(this.zze, this.zzf, this.zzg);     // Catch: Throwable -> L17 UnsupportedOperationException -> L19
        AudioAttributes r14 = r12.zza().zza;     // Catch: Throwable -> L17 UnsupportedOperationException -> L19
        AudioTrack$Builder r15 = o30.a(n30.a(m30.a(l30.a(k30.a(new AudioTrack$Builder(), r14), r0), 1), this.zzh), r13);     // Catch: Throwable -> L17 UnsupportedOperationException -> L19
        if (this.zzc != 1) goto L7;
        boolean r16 = true;
    L8:
        AudioTrack r17 = q30.a(p30.a(r15, r16));     // Catch: Throwable -> L17 UnsupportedOperationException -> L19
    L11:
        int r4 = r17.getState();
        if (r4 != 1) goto L23;
        return r17;
    L23:
        r17.release();     // Catch: Exception -> L22
    L16:
        throw new zzqr(r4, this.zze, this.zzf, this.zzh, this.zza, zzc(), null);
    L7:
        r16 = false;
        goto L8
    L10:
        r17 = new AudioTrack(r12.zza().zza, zzgd.zzw(this.zze, this.zzf, this.zzg), this.zzh, 1, r13);     // Catch: Throwable -> L17 UnsupportedOperationException -> L19
        goto L11
    }

    public final zzqp zzb() {
        if (this.zzc != 1) goto L5;
        boolean r6 = true;
    L6:
        int r4 = this.zzf;
        int r3 = this.zze;
        return new zzqp(this.zzg, r3, r4, false, r6, this.zzh);
    L5:
        r6 = false;
        goto L6
    }

    public final boolean zzc() {
        if (this.zzc != 1) goto L5;
        return true;
    L5:
        return false;
    }
}
