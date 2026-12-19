package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfil {
    public static void zza(Context r1, boolean r2) {
        if (r2 == false) goto L6;
        String r3 = "This request is sent from a test device.";
    L4:
        com.google.android.gms.ads.internal.util.client.zzm.zzi(r3);
        return;
    L6:
        com.google.android.gms.ads.internal.client.zzay.zzb();
        r3 = "Use RequestConfiguration.Builder().setTestDeviceIds(Arrays.asList(\"" + com.google.android.gms.ads.internal.util.client.zzf.zzz(r1) + "\")) to get test ads on this device.";
        goto L4
    }

    public static void zzb(int r2, Throwable r3, String r4) {
        com.google.android.gms.ads.internal.util.client.zzm.zzi("Ad failed to load : " + r2);
        com.google.android.gms.ads.internal.util.zze.zzb(r4, r3);
        if (r2 != 3) goto L5;
        return;
    L5:
        com.google.android.gms.ads.internal.zzu.zzo().zzv(r3, r4);
    }
}
