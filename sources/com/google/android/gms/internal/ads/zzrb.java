package com.google.android.gms.internal.ads;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import com.applovin.impl.a30;

/* JADX INFO: loaded from: classes3.dex */
@RequiresApi
final class zzrb {
    @DoNotInline
    public static zzqa zza(AudioFormat r0, AudioAttributes r1, boolean r2) {
        if (a30.a(r0, r1) == false) goto L5;
        zzpy r3 = new zzpy();
        r3.zza(true);
        r3.zzc(r2);
        return r3.zzd();
    L5:
        return zzqa.zza;
    }
}
