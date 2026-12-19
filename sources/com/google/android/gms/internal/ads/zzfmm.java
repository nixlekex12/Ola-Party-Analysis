package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfmm {
    public static zzfmu zza(zzfho r1) {
        int r2 = com.google.android.gms.ads.nonagon.signalgeneration.zzp.zzf(r1) - 1;
        if (r2 == 0) goto L9;
        if (r2 == 1) goto L9;
        return zzfmu.zzO;
    L9:
        return zzfmu.zzn;
    }

    public static void zzb(com.google.common.util.concurrent.m r1, zzfmn r2, zzfmc r3) {
        zzg(r1, r2, r3, false);
    }

    public static void zzc(com.google.common.util.concurrent.m r1, zzfmn r2, zzfmc r3) {
        zzg(r1, r2, r3, true);
    }

    public static void zzd(com.google.common.util.concurrent.m r1, zzfmn r2, zzfmc r3) {
        if (((Boolean) zzbgd.zzc.zze()).booleanValue() == true) goto L5;
        return;
    L5:
        zzgft.zzr(zzgfk.zzu(r1), new zzfml(r2, r3), zzcci.zzf);
    }

    public static void zze(com.google.common.util.concurrent.m r1, zzfmc r2) {
        if (((Boolean) zzbgd.zzc.zze()).booleanValue() == true) goto L5;
        return;
    L5:
        zzgft.zzr(zzgfk.zzu(r1), new zzfmj(r2), zzcci.zzf);
    }

    public static boolean zzf(String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L6;
        return false;
    L6:
        zzbeg r0 = zzbep.zziO;
        return Pattern.matches((String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0), r2);
    }

    private static void zzg(com.google.common.util.concurrent.m r1, zzfmn r2, zzfmc r3, boolean r4) {
        if (((Boolean) zzbgd.zzc.zze()).booleanValue() == true) goto L5;
        return;
    L5:
        zzgft.zzr(zzgfk.zzu(r1), new zzfmk(r2, r3, r4), zzcci.zzf);
    }
}
