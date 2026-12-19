package com.google.android.gms.internal.ads;

import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes3.dex */
final class zzapi implements zzapb {
    final /* synthetic */ zzapk zza;
    private final zzft zzb;

    public zzapi(zzapk r3) {
        this.zza = r3;
        this.zzb = new zzft(new byte[4], 4);
    }

    @Override // com.google.android.gms.internal.ads.zzapb
    public final void zza(zzfu r10) {
        if (r10.zzm() == 0) goto L6;
        return;
    L6:
        if ((r10.zzm() & TJ.FLAG_FORCESSE3) == 0) goto L22;
        r10.zzL(6);
        int r0 = r10.zzb() / 4;
        int r3 = 0;
    L8:
        if (r3 >= r0) goto L16;
        r10.zzF(this.zzb, 4);
        zzft r4 = this.zzb;
        int r5 = r4.zzd(16);
        r4.zzm(3);
        if (r5 != 0) goto L12;
        this.zzb.zzm(13);
    L15:
        r3 = r3 + 1;
        goto L8
    L12:
        int r6 = this.zzb.zzd(13);
        if (zzapk.zzg(this.zza).get(r6) != null) goto L15;
        zzapk r7 = this.zza;
        zzapk.zzg(r7).put(r6, new zzapc(new zzapj(r7, r6)));
        zzapk r8 = this.zza;
        zzapk.zzn(r8, zzapk.zza(r8) + 1);
        goto L15
    L16:
        zzapk.zzg(this.zza).remove(0);
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzapb
    public final void zzb(zzgb r1, zzadx r2, zzapo r3) {
    }
}
