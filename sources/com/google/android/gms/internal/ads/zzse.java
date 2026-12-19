package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzse implements zzqs {
    final /* synthetic */ zzsf zza;

    /* synthetic */ zzse(zzsf r1, zzsd r2) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzqs
    public final void zza(Exception r3) {
        zzfk.zzd("MediaCodecAudioRenderer", "Audio sink error", r3);
        zzsf.zzae(this.zza).zzb(r3);
    }

    @Override // com.google.android.gms.internal.ads.zzqs
    public final void zzb() {
        zzsf r0 = this.zza;
        if (zzsf.zzad(r0) == null) goto L6;
        zzsf.zzad(r0).zzb();
        return;
    }
}
