package com.google.android.gms.internal.ads;

import android.media.AudioDeviceInfo;
import android.media.AudioTrack;
import androidx.annotation.DoNotInline;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes3.dex */
@RequiresApi
final class zzri {
    @DoNotInline
    public static void zza(AudioTrack r0, @Nullable zzpx r1) {
        if (r1 != null) goto L4;
        AudioDeviceInfo r2 = null;
    L5:
        t1.a(r0, r2);
        return;
    L4:
        r2 = r1.zza;
        goto L5
    }
}
