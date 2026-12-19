package com.google.android.gms.internal.ads;

import androidx.annotation.FloatRange;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
final class zzabw {
    private final zzabv zza;
    private final zzabq zzb;
    private final zzabo zzc;
    private final zzga zzd;
    private final zzga zze;
    private final zzfm zzf;

    @Nullable
    private zzdv zzg;
    private zzdv zzh;
    private long zzi;
    private long zzj;

    public zzabw(zzabv r1, zzabq r2) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = new zzabo();
        this.zzd = new zzga(10);
        this.zze = new zzga(10);
        this.zzf = new zzfm(16);
        this.zzh = zzdv.zza;
        this.zzj = -9223372036854775807L;
    }

    private static Object zzf(zzga r2) {
        if (r2.zza() <= 0) goto L5;
        boolean r0 = true;
    L6:
        zzeq.zzd(r0);
    L8:
        if (r2.zza() <= 1) goto L10;
        r2.zzb();
        goto L8
    L10:
        Object r3 = r2.zzb();
        r3.getClass();
        return r3;
    L5:
        r0 = false;
        goto L6
    }

    public final void zza() {
        this.zzf.zzc();
        this.zzj = -9223372036854775807L;
        zzga r0 = this.zze;
        if (r0.zza() <= 0) goto L6;
        long r1 = ((Long) zzf(r0)).longValue();
        this.zze.zzd(0, Long.valueOf(r1));
    L6:
        if (this.zzg != null) goto L11;
        zzga r2 = this.zzd;
        if (r2.zza() <= 0) goto L13;
        this.zzg = (zzdv) zzf(r2);
        return;
    L13:
        return;
    L11:
        this.zzd.zze();
    }

    public final void zzb(long r1, long r3) {
        Long r4 = Long.valueOf(r3);
        this.zze.zzd(r1, r4);
    }

    public final void zzc(long r17, long r19) throws zzjh {
    L3:
        zzfm r1 = this.zzf;
        if (r1.zzd() == true) goto L34;
        zzga r2 = this.zze;
        long r14 = r1.zza();
        Long r3 = (Long) r2.zzc(r14);
        if (r3 != null) goto L8;
    L10:
        int r4 = this.zzb.zza(r14, r17, r19, this.zzi, false, this.zzc);
        if (r4 == 0) goto L22;
        if (r4 == 1) goto L22;
        if (r4 != 2) goto L17;
    L21:
        this.zzj = r14;
        this.zzf.zzb();
        this.zza.zzl();
        goto L3
    L17:
        if (r4 == 3) goto L21;
        if (r4 == 4) goto L21;
        return;
    L22:
        this.zzj = r14;
        long r6 = Long.valueOf(this.zzf.zzb()).longValue();
        zzdv r5 = (zzdv) this.zzd.zzc(r6);
        if (r5 != null) goto L26;
    L30:
        if (r4 != 0) goto L32;
        long r7 = -1;
    L33:
        zzabv r8 = this.zza;
        r8.zzp(r7, r6, this.zzi, this.zzb.zzp());
        goto L3
    L32:
        r7 = this.zzc.zzd();
        goto L33
    L26:
        if (r5.equals(zzdv.zza) == true) goto L30;
        if (r5.equals(this.zzh) == true) goto L30;
        this.zzh = r5;
        this.zza.zzm(r5);
        goto L30
    L8:
        if (r3.longValue() == this.zzi) goto L10;
        this.zzi = r3.longValue();
        this.zzb.zzf();
        goto L10
    }

    public final void zzd(@FloatRange float r2) {
        if (r2 <= 0.0f) goto L5;
        boolean r0 = true;
    L6:
        zzeq.zzd(r0);
        this.zzb.zzn(r2);
        return;
    L5:
        r0 = false;
        goto L6
    }

    public final boolean zze(long r6) {
        long r0 = this.zzj;
        if (r0 != (-9223372036854775807L)) goto L5;
        return false;
    L5:
        if (r0 < r6) goto L10;
        return true;
    L10:
        return false;
    }
}
