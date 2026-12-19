package com.google.android.gms.internal.ads;

import android.media.AudioAttributes;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes3.dex */
@RequiresApi
final class zzg {
    @DoNotInline
    public static void zza(AudioAttributes.Builder r0, int r1) {
        r0.setSpatializationBehavior(r1);
    }
}
