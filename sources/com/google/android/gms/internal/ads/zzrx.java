package com.google.android.gms.internal.ads;

import android.media.AudioTrack;
import android.media.AudioTrack$StreamEventCallback;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import com.applovin.impl.r30;
import com.applovin.impl.s30;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
@RequiresApi
final class zzrx {
    final /* synthetic */ zzrz zza;
    private final Handler zzb;
    private final AudioTrack$StreamEventCallback zzc;

    public zzrx(zzrz r3) {
        this.zza = r3;
        this.zzb = new Handler(Looper.myLooper());
        this.zzc = new zzrw(this, r3);
    }

    @DoNotInline
    public void zza(AudioTrack r3) {
        final Handler r0 = this.zzb;
        Objects.requireNonNull(r0);
        s30.a(r3, new zzrv(r0), this.zzc);
    }

    @DoNotInline
    public void zzb(AudioTrack r2) {
        r30.a(r2, this.zzc);
        this.zzb.removeCallbacksAndMessages(null);
    }
}
