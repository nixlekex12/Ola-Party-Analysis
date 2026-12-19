package com.google.android.gms.internal.ads;

import android.media.MediaCodec;
import android.media.MediaCodec$CryptoInfo$Pattern;
import androidx.annotation.RequiresApi;
import com.applovin.impl.jx;
import com.applovin.impl.qa0;

/* JADX INFO: loaded from: classes3.dex */
@RequiresApi
final class zzij {
    private final MediaCodec.CryptoInfo zza;
    private final MediaCodec$CryptoInfo$Pattern zzb;

    /* synthetic */ zzij(MediaCodec.CryptoInfo r1, zzii r2) {
        this.zza = r1;
        this.zzb = new MediaCodec$CryptoInfo$Pattern(0, 0);
    }

    static /* bridge */ /* synthetic */ void zza(zzij r1, int r2, int r3) {
        qa0.a(r1.zzb, r2, r3);
        jx.a(r1.zza, r1.zzb);
    }
}
