package com.google.android.gms.measurement.internal;

import okio.Segment;

/* JADX INFO: loaded from: classes3.dex */
final class zzev implements Runnable {
    final /* synthetic */ int zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ Object zzc;
    final /* synthetic */ Object zzd;
    final /* synthetic */ Object zze;
    final /* synthetic */ zzey zzf;

    zzev(zzey r1, int r2, String r3, Object r4, Object r5, Object r6) {
        this.zzf = r1;
        this.zza = r2;
        this.zzb = r3;
        this.zzc = r4;
        this.zzd = r5;
        this.zze = r6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzfn r0 = this.zzf.zzs.zzm();
        if (r0.zzx() == false) goto L21;
        zzey r1 = this.zzf;
        if (zzey.zza(r1) == 0) goto L7;
    L11:
        zzey r2 = this.zzf;
        if (zzey.zzb(r2) >= 0) goto L14;
        r2.zzs.zzf().zzh();
        zzey.zzr(r2, 61000);
    L14:
        char r3 = "01VDIWEA?".charAt(this.zza);
        zzey r4 = this.zzf;
        String r5 = "2" + r3 + zzey.zza(r4) + zzey.zzb(r4) + ":" + zzey.zzo(true, this.zzb, this.zzc, this.zzd, this.zze);
        if (r5.length() <= 1024) goto L17;
        r5 = this.zzb.substring(0, Segment.SHARE_MINIMUM);
    L17:
        zzfl r6 = r0.zzb;
        if (r6 == null) goto L22;
        r6.zzb(r5, 1);
        return;
    L22:
        return;
    L7:
        if (r1.zzs.zzf().zzy() == false) goto L9;
        zzey r7 = this.zzf;
        r7.zzs.zzax();
        char r8 = 'C';
    L10:
        zzey.zzs(r7, r8);
        goto L11
    L9:
        r7 = this.zzf;
        r7.zzs.zzax();
        r8 = 'c';
        goto L10
    }
}
