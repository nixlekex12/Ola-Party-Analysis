package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.CollectionUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzblw implements zzblp {
    static final Map zza = null;
    private final com.google.android.gms.ads.internal.zzb zzb;
    private final zzbud zzc;
    private final zzbuk zzd;

    static {
        zza = CollectionUtils.mapOfKeyValueArrays(new String[]{"resize", "playVideo", "storePicture", "createCalendarEvent", "setOrientationProperties", "closeResizedAd", "unload"}, new Integer[]{1, 2, 3, 4, 5, 6, 7});
    }

    public zzblw(com.google.android.gms.ads.internal.zzb r1, zzbud r2, zzbuk r3) {
        this.zzb = r1;
        this.zzc = r2;
        this.zzd = r3;
    }

    @Override // com.google.android.gms.internal.ads.zzblp
    public final /* bridge */ /* synthetic */ void zza(Object r7, Map r8) {
        zzchd r9 = (zzchd) r7;
        String r0 = (String) r8.get("a");
        int r1 = ((Integer) zza.get(r0)).intValue();
        int r2 = 6;
        boolean r3 = true;
        if (r1 == 5) goto L29;
        if (r1 != 7) goto L6;
    L27:
        this.zzd.zzc();
        return;
    L6:
        if (this.zzb.zzc() == false) goto L25;
        if (r1 != 1) goto L9;
        this.zzc.zzb(r8);
        return;
    L9:
        if (r1 != 3) goto L11;
        new zzbug(r9, r8).zzb();
        return;
    L11:
        if (r1 == 4) goto L19;
        if (r1 == 5) goto L29;
        if (r1 == 6) goto L17;
        if (r1 == 7) goto L27;
        com.google.android.gms.ads.internal.util.client.zzm.zzi("Unknown MRAID command called.");
        return;
    L17:
        this.zzc.zza(true);
        return;
    L19:
        new zzbua(r9, r8).zzc();
        return;
    L25:
        this.zzb.zzb(null);
        return;
    L29:
        String r4 = (String) r8.get("forceOrientation");
        if (r8.containsKey("allowOrientationChange") == false) goto L32;
        r3 = Boolean.parseBoolean((String) r8.get("allowOrientationChange"));
    L32:
        if (r9 != null) goto L36;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("AdWebView is null");
        return;
    L36:
        if ("portrait".equalsIgnoreCase(r4) == false) goto L39;
        r2 = 7;
    L44:
        r9.zzau(r2);
        return;
    L39:
        if ("landscape".equalsIgnoreCase(r4) == true) goto L44;
        if (r3 == false) goto L43;
        r2 = -1;
        goto L44
    L43:
        r2 = 14;
        goto L44
    }
}
