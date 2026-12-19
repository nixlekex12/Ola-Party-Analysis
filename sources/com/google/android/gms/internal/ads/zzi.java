package com.google.android.gms.internal.ads;

import android.media.AudioAttributes;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes3.dex */
@RequiresApi
public final class zzi {
    public final AudioAttributes zza;

    /* synthetic */ zzi(zzk r4, zzh r5) {
        AudioAttributes.Builder r6 = new AudioAttributes.Builder().setContentType(0).setFlags(0).setUsage(1);
        int r1 = zzgd.zza;
        if (r1 < 29) goto L6;
        zzf.zza(r6, 1);
    L6:
        if (r1 < 32) goto L8;
        zzg.zza(r6, 0);
    L8:
        this.zza = r6.build();
    }
}
