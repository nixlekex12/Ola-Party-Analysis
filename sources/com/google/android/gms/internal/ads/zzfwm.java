package com.google.android.gms.internal.ads;

import android.os.Bundle;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;

/* JADX INFO: loaded from: classes3.dex */
final class zzfwm extends zzfvp {
    final /* synthetic */ zzfwn zza;
    private final zzfws zzb;

    zzfwm(zzfwn r1, zzfws r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzfvq
    public final void zzb(Bundle r3) {
        int r0 = r3.getInt(HiAnalyticsConstant.HaKey.BI_KEY_RESULT, 8150);
        String r4 = r3.getString("sessionToken");
        zzfwq r1 = zzfwr.zzc();
        r1.zzb(r0);
        if (r4 == null) goto L5;
        r1.zza(r4);
    L5:
        this.zzb.zza(r1.zzc());
        if (r0 != 8157) goto L9;
        this.zza.zzc();
        return;
    }
}
