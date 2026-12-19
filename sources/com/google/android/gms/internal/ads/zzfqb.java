package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.IntentFilter;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfqb {
    private static int zza = 2;

    static {
    }

    public static void zza(@NonNull Context r2) {
        IntentFilter r0 = new IntentFilter("android.media.action.HDMI_AUDIO_PLUG");
        r2.registerReceiver(new zzfqa(), r0);
    }

    public static int zzb() {
        if (zzfpx.zza() == zzfop.zza) goto L7;
        return 2;
    L7:
        return zza;
    }

    static /* bridge */ /* synthetic */ void zzc(int r0) {
        zza = r0;
    }
}
