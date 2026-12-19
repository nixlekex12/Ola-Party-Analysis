package com.google.android.gms.internal.ads;

import android.app.UiModeManager;
import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfpx {
    private static UiModeManager zza;

    static {
    }

    public static zzfop zza() {
        UiModeManager r0 = zza;
        if (r0 == null) goto L15;
        int r1 = r0.getCurrentModeType();
        if (r1 == 1) goto L13;
        if (r1 == 4) goto L11;
        return zzfop.zzc;
    L11:
        return zzfop.zza;
    L13:
        return zzfop.zzb;
    L15:
        return zzfop.zzc;
    }

    public static void zzb(Context r1) {
        if (r1 == null) goto L5;
        zza = (UiModeManager) r1.getSystemService("uimode");
        return;
    }
}
