package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class zzbkx implements zzblp {
    zzbkx() {
    }

    @Override // com.google.android.gms.internal.ads.zzblp
    public final /* bridge */ /* synthetic */ void zza(Object r5, Map r6) {
        zzchd r7 = (zzchd) r5;
        if (TextUtils.isEmpty((CharSequence) r6.get("appId")) == false) goto L7;
        String r8 = "Missing App Id, cannot show LMD Overlay without it";
    L5:
        com.google.android.gms.ads.internal.util.zze.zza(r8);
        return;
    L7:
        zzfwo r1 = zzfwp.zzl();
        r1.zzb((String) r6.get("appId"));
        r1.zzh(r7.getWidth());
        r1.zzg(r7.zzF().getWindowToken());
        if (r6.containsKey("gravityX") == true) goto L10;
    L12:
        int r0 = 81;
    L13:
        r1.zzd(r0);
        if (r6.containsKey("verticalMargin") == false) goto L16;
        float r2 = Float.parseFloat((String) r6.get("verticalMargin"));
    L17:
        r1.zze(r2);
        if (r6.containsKey("enifd") == false) goto L24;
        r1.zza((String) r6.get("enifd"));
    L24:
        com.google.android.gms.ads.internal.zzu.zzj().zzj(r7, r1.zzi());     // Catch: NullPointerException -> L22
        return;
    L22:
        e = move-exception;
        com.google.android.gms.ads.internal.zzu.zzo().zzw(e, "DefaultGmsgHandlers.ShowLMDOverlay");
        r8 = "Missing parameters for LMD Overlay show request";
        goto L5
    L16:
        r2 = 0.02f;
        goto L17
    L10:
        if (r6.containsKey("gravityY") == false) goto L12;
        int r3 = Integer.parseInt((String) r6.get("gravityY"));
        r0 = Integer.parseInt((String) r6.get("gravityX")) | r3;
        goto L13
    }
}
