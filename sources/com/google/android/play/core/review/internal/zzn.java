package com.google.android.play.core.review.internal;

/* JADX INFO: loaded from: classes3.dex */
final class zzn extends zzj {
    final /* synthetic */ zzt zza;

    zzn(zzt r1) {
        this.zza = r1;
    }

    @Override // com.google.android.play.core.review.internal.zzj
    public final void zza() {
        zzt r0 = this.zza;
        if (zzt.zzd(r0) == null) goto L5;
        zzt.zzf(r0).zzd("Unbind from service.", new Object[0]);
        zzt r1 = this.zza;
        zzt.zza(r1).unbindService(zzt.zzb(r1));
        zzt.zzj(this.zza, false);
        zzt.zzk(this.zza, null);
        zzt.zzi(this.zza, null);
    L5:
        zzt.zzl(this.zza);
    }
}
