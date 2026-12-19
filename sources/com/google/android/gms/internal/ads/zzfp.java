package com.google.android.gms.internal.ads;

import android.telephony.TelephonyCallback;
import android.telephony.TelephonyDisplayInfo;
import com.applovin.impl.jt;

/* JADX INFO: loaded from: classes3.dex */
final class zzfp extends TelephonyCallback implements TelephonyCallback.DisplayInfoListener {
    private final zzfs zza;

    public zzfp(zzfs r1) {
        this.zza = r1;
    }

    public final void onDisplayInfoChanged(TelephonyDisplayInfo r4) {
        int r5 = jt.a(r4);
        int r0 = 5;
        if (r5 != 3) goto L5;
    L9:
        boolean r6 = true;
    L10:
        zzfs r2 = this.zza;
        if (true != r6) goto L14;
        r0 = 10;
    L14:
        zzfs.zzc(r2, r0);
        return;
    L5:
        if (r5 == 4) goto L9;
        if (r5 == 5) goto L9;
        r6 = false;
        goto L10
    }
}
