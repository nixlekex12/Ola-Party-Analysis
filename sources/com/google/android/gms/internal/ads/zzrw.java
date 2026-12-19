package com.google.android.gms.internal.ads;

import android.media.AudioTrack;
import android.media.AudioTrack$StreamEventCallback;

/* JADX INFO: loaded from: classes3.dex */
final class zzrw extends AudioTrack$StreamEventCallback {
    final /* synthetic */ zzrz zza;
    final /* synthetic */ zzrx zzb;

    zzrw(zzrx r1, zzrz r2) {
        this.zza = r2;
        this.zzb = r1;
    }

    public final void onDataRequest(AudioTrack r1, int r2) {
        if (r1.equals(zzrz.zzE(this.zzb.zza)) == false) goto L13;
        zzrz r3 = this.zzb.zza;
        if (zzrz.zzF(r3) != null) goto L8;
        return;
    L8:
        if (zzrz.zzK(r3) == false) goto L12;
        zzrz.zzF(r3).zzb();
        return;
    L12:
        return;
    }

    public final void onPresentationEnded(AudioTrack r2) {
        if (r2.equals(zzrz.zzE(this.zzb.zza)) == true) goto L5;
        return;
    L5:
        zzrz.zzH(this.zzb.zza, true);
    }

    public final void onTearDown(AudioTrack r2) {
        if (r2.equals(zzrz.zzE(this.zzb.zza)) == false) goto L13;
        zzrz r3 = this.zzb.zza;
        if (zzrz.zzF(r3) != null) goto L8;
        return;
    L8:
        if (zzrz.zzK(r3) == false) goto L12;
        zzrz.zzF(r3).zzb();
        return;
    L12:
        return;
    }
}
