package com.google.android.gms.internal.ads;

import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import androidx.annotation.DoNotInline;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes3.dex */
@RequiresApi
final class zzpk {
    @DoNotInline
    public static boolean zza(AudioManager r5, @Nullable zzpx r6) {
        if (r6 != null) goto L5;
        r5.getClass();
        AudioDeviceInfo[] r7 = com.applovin.impl.sdk.i1.a(r5, 2);
    L6:
        zzgbh<Integer> r8 = zzb();
        int r2 = r7.length;
        int r3 = 0;
    L7:
        if (r3 >= r2) goto L12;
        if (r8.contains(Integer.valueOf(com.applovin.impl.sdk.j1.a(r7[r3]))) == true) goto L10;
        r3 = r3 + 1;
        goto L7
    L10:
        return true;
    L12:
        return false;
    L5:
        r7 = new AudioDeviceInfo[]{r6.zza};
        goto L6
    }

    @DoNotInline
    private static zzgbh<Integer> zzb() {
        zzgbg r0 = new zzgbg();
        r0.zzg(new Integer[]{8, 7});
        int r2 = zzgd.zza;
        if (r2 < 31) goto L6;
        r0.zzg(new Integer[]{26, 27});
    L6:
        if (r2 < 33) goto L9;
        r0.zzf(30);
    L9:
        return r0.zzi();
    }
}
