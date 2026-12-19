package com.google.android.gms.internal.ads;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import com.applovin.impl.z20;

/* JADX INFO: loaded from: classes3.dex */
@RequiresApi
final class zzrc {
    @DoNotInline
    public static zzqa zza(AudioFormat r4, AudioAttributes r5, boolean r6) {
        int r7 = z20.a(r4, r5);
        if (r7 == 0) goto L5;
        zzpy r8 = new zzpy();
        boolean r3 = false;
        if (zzgd.zza > 32) goto L9;
    L11:
        r8.zza(true);
        r8.zzb(r3);
        r8.zzc(r6);
        return r8.zzd();
    L9:
        if (r7 != 2) goto L11;
        r3 = true;
        goto L11
    L5:
        return zzqa.zza;
    }
}
