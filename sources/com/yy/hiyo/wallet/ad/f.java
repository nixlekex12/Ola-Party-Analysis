package com.yy.hiyo.wallet.ad;

import com.google.android.gms.location.LocationRequest;
import com.yy.socialplatformbase.data.AdPlatform;

/* JADX INFO: loaded from: classes9.dex */
public final class f {
    public static final int a(int r1) {
        if (r1 != 5) goto L5;
        AdPlatform r2 = AdPlatform.facebook;
    L21:
        return r2.value();
    L5:
        if (r1 != 6) goto L7;
        r2 = AdPlatform.google;
        goto L21
    L7:
        if (r1 != 31) goto L9;
        r2 = AdPlatform.pangle;
        goto L21
    L9:
        if (r1 == 41) goto L16;
        switch(r1) {
            case 101: goto L15;
            case 102: goto L14;
            case 103: goto L13;
            case 104: goto L12;
            default: goto L11;
        };
    L11:
        r2 = AdPlatform.unknown;
        goto L21
    L12:
        r2 = AdPlatform.liffoff;
        goto L21
    L13:
        r2 = AdPlatform.tradplus;
        goto L21
    L14:
        r2 = AdPlatform.unity;
        goto L21
    L15:
        r2 = AdPlatform.vungle;
        goto L21
    L16:
        r2 = AdPlatform.topon;
        goto L21
    }

    public static final int b(int r1) {
        if (r1 != AdPlatform.facebook.value()) goto L6;
        return 5;
    L6:
        if (r1 != AdPlatform.google.value()) goto L9;
        return 6;
    L9:
        if (r1 != AdPlatform.vungle.value()) goto L12;
        return 101;
    L12:
        if (r1 != AdPlatform.unity.value()) goto L15;
        return LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY;
    L15:
        if (r1 != AdPlatform.pangle.value()) goto L18;
        return 31;
    L18:
        if (r1 != AdPlatform.topon.value()) goto L21;
        return 41;
    L21:
        if (r1 != AdPlatform.tradplus.value()) goto L24;
        return 103;
    L24:
        if (r1 != AdPlatform.liffoff.value()) goto L26;
        return LocationRequest.PRIORITY_LOW_POWER;
    L26:
        return 0;
    }
}
