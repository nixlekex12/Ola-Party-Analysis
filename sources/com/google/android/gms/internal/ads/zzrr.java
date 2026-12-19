package com.google.android.gms.internal.ads;

import android.media.AudioRouting;
import android.media.AudioTrack;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.DoNotInline;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes3.dex */
@RequiresApi
final class zzrr {
    private final AudioTrack zza;
    private final zzpw zzb;

    @Nullable
    private AudioRouting.OnRoutingChangedListener zzc;

    public zzrr(AudioTrack r2, zzpw r3) {
        this.zza = r2;
        this.zzb = r3;
        this.zzc = new zzrq(this);
        Handler r4 = new Handler(Looper.myLooper());
        x1.a(r2, this.zzc, r4);
    }

    public static /* synthetic */ void zza(zzrr r0, AudioRouting r1) {
        r0.zzc(r1);
    }

    @DoNotInline
    private void zzc(AudioRouting r2) {
        if (this.zzc != null) goto L6;
        return;
    L6:
        if (w1.a(r2) == null) goto L9;
        this.zzb.zzh(w1.a(r2));
        return;
    }

    @DoNotInline
    public void zzb() {
        AudioRouting.OnRoutingChangedListener r0 = this.zzc;
        r0.getClass();
        y1.a(this.zza, r0);
        this.zzc = null;
    }
}
