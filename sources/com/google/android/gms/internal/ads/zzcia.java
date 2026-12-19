package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class zzcia implements zzblp {
    final /* synthetic */ zzcic zza;

    zzcia(zzcic r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzblp
    public final /* bridge */ /* synthetic */ void zza(Object r3, Map r4) {
        zzchd r5 = (zzchd) r3;
        if (r4 == null) goto L22;
        String r6 = (String) r4.get("height");
        if (TextUtils.isEmpty(r6) == true) goto L23;
        int r7 = Integer.parseInt(r6);     // Catch: Exception -> L16
        zzcic r8 = this.zza;     // Catch: Exception -> L16
        monitor-enter(r8);     // Catch: Exception -> L16
        zzcic r0 = this.zza;     // Catch: Throwable -> L13
        if (zzcic.zzaI(r0) == r7) goto L11;
        zzcic.zzaQ(r0, r7);     // Catch: Throwable -> L13
        this.zza.requestLayout();     // Catch: Throwable -> L13
    L11:
        monitor-exit(r8);     // Catch: Throwable -> L13
        return;
    L13:
        th = move-exception;
        throw th;     // Catch: Exception -> L16
    L16:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzk("Exception occurred while getting webview content height", e);
        return;
    L23:
        return;
    }
}
