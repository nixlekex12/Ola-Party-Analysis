package com.google.android.gms.ads.internal.util;

import android.content.Context;
import android.provider.Settings;
import com.google.android.gms.internal.ads.zzbgg;
import com.google.android.gms.internal.ads.zzccl;
import com.google.common.util.concurrent.m;

/* JADX INFO: loaded from: classes2.dex */
public final class zzd {
    public static void zza(Context r3) {
        int r0 = com.google.android.gms.ads.internal.util.client.zzl.zza;
        if (((Boolean) zzbgg.zza.zze()).booleanValue() == false) goto L18;
        if (Settings.Global.getInt(r3.getContentResolver(), "development_settings_enabled", 0) != 0) goto L8;
        return;
    L8:
        if (com.google.android.gms.ads.internal.util.client.zzl.zzl() == true) goto L17;
        m r4 = new zzc(r3).zzb();
        com.google.android.gms.ads.internal.util.client.zzm.zzi("Updating ad debug logging enablement.");
        zzccl.zza(r4, "AdDebugLogUpdater.updateEnablement");
        return;
    L17:
        return;
    L11:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzk("Fail to determine debug setting.", e);
        return;
    }
}
