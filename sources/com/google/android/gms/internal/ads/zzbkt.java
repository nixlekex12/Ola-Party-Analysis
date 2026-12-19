package com.google.android.gms.internal.ads;

import android.util.DisplayMetrics;
import android.view.View;
import android.view.WindowManager;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class zzbkt implements zzblp {
    zzbkt() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzblp
    public final /* bridge */ /* synthetic */ void zza(Object r6, Map r7) {
        zzchd r8 = (zzchd) r6;
        WindowManager r9 = (WindowManager) r8.getContext().getSystemService("window");
        com.google.android.gms.ads.internal.zzu.zzp();
        DisplayMetrics r10 = com.google.android.gms.ads.internal.util.zzt.zzt(r9);
        int r1 = r10.widthPixels;
        int r11 = r10.heightPixels;
        int[] r2 = new int[2];
        HashMap r3 = new HashMap();
        ((View) r8).getLocationInWindow(r2);
        r3.put("xInPixels", Integer.valueOf(r2[0]));
        r3.put("yInPixels", Integer.valueOf(r2[1]));
        r3.put("windowWidthInPixels", Integer.valueOf(r1));
        r3.put("windowHeightInPixels", Integer.valueOf(r11));
        r8.zzd("locationReady", r3);
        com.google.android.gms.ads.internal.util.client.zzm.zzj("GET LOCATION COMPILED");
    }
}
