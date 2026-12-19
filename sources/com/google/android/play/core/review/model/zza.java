package com.google.android.play.core.review.model;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zza {
    private static final Map zza = null;
    private static final Map zzb = null;

    static {
        HashMap r0 = new HashMap();
        zza = r0;
        HashMap r1 = new HashMap();
        zzb = r1;
        r0.put(-1, "The Play Store app is either not installed or not the official version.");
        r0.put(-2, "Call first requestReviewFlow to get the ReviewInfo.");
        r0.put(-100, "Retry with an exponential backoff. Consider filing a bug if fails consistently.");
        r1.put(-1, "PLAY_STORE_NOT_FOUND");
        r1.put(-2, "INVALID_REQUEST");
        r1.put(-100, "INTERNAL_ERROR");
    }

    public static String zza(int r2) {
        Map r0 = zza;
        Integer r3 = Integer.valueOf(r2);
        if (r0.containsKey(r3) == true) goto L7;
        return "";
    L7:
        return ((String) r0.get(r3)) + " (https://developer.android.com/reference/com/google/android/play/core/review/model/ReviewErrorCode.html#" + ((String) zzb.get(r3)) + ")";
    }
}
