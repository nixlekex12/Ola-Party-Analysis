package com.google.android.gms.location;

import androidx.annotation.NonNull;
import com.google.android.gms.common.api.CommonStatusCodes;

/* JADX INFO: loaded from: classes3.dex */
public final class GeofenceStatusCodes extends CommonStatusCodes {
    private GeofenceStatusCodes() {
    }

    @NonNull
    public static String getStatusCodeString(int r0) {
        switch(r0) {
            case 1000: goto L11;
            case 1001: goto L9;
            case 1002: goto L7;
            case 1003: goto L4;
            case 1004: goto L5;
            default: goto L4;
        };
    L5:
        return "GEOFENCE_INSUFFICIENT_LOCATION_PERMISSION";
    L7:
        return "GEOFENCE_TOO_MANY_PENDING_INTENTS";
    L9:
        return "GEOFENCE_TOO_MANY_GEOFENCES";
    L11:
        return "GEOFENCE_NOT_AVAILABLE";
    L4:
        return CommonStatusCodes.getStatusCodeString(r0);
    }
}
