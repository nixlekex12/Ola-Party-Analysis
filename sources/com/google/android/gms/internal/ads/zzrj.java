package com.google.android.gms.internal.ads;

import android.media.AudioTrack;
import android.media.metrics.LogSessionId;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes3.dex */
@RequiresApi
final class zzrj {
    @DoNotInline
    public static void zza(AudioTrack r1, zzpj r2) {
        LogSessionId r3 = r2.zza();
        if (u1.a(r3, LogSessionId.LOG_SESSION_ID_NONE) == true) goto L6;
        v1.a(r1, r3);
        return;
    }
}
