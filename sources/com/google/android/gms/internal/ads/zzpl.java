package com.google.android.gms.internal.ads;

import android.media.AudioFormat;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import com.applovin.impl.tz;

/* JADX INFO: loaded from: classes3.dex */
@RequiresApi
final class zzpl {
    @DoNotInline
    public static int zza(int r3, int r4, zzk r5) {
        int r0 = 10;
    L3:
        if (r0 <= 0) goto L11;
        int r1 = zzgd.zzh(r0);
        if (r1 == 0) goto L10;
        if (tz.a(new AudioFormat.Builder().setEncoding(r3).setSampleRate(r4).setChannelMask(r1).build(), r5.zza().zza) == false) goto L10;
        return r0;
    L10:
        r0 = r0 - 1;
        goto L3
    L11:
        return 0;
    }

    @DoNotInline
    public static zzgbc<Integer> zzb(zzk r5) {
        zzgaz r0 = new zzgaz();
        zzgdi r1 = zzpp.zzb.zzi().zze();
    L4:
        if (r1.hasNext() == false) goto L10;
        int r2 = ((Integer) r1.next()).intValue();
        int r3 = zzgd.zzg(r2);
        if (zzgd.zza < r3) goto L4;
        if (tz.a(new AudioFormat.Builder().setChannelMask(12).setEncoding(r2).setSampleRate(48000).build(), r5.zza().zza) == false) goto L4;
        r0.zzf(Integer.valueOf(r2));
        goto L4
    L10:
        r0.zzf(2);
        return r0.zzi();
    }
}
