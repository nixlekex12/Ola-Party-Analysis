package com.google.android.libraries.places.api.net;

import androidx.annotation.RecentlyNonNull;
import com.google.android.gms.common.api.CommonStatusCodes;

/* JADX INFO: loaded from: classes3.dex */
public final class PlacesStatusCodes extends CommonStatusCodes {
    public PlacesStatusCodes() {
    }

    @RecentlyNonNull
    public static String getStatusCodeString(int r0) {
        switch(r0) {
            case 9010: goto L11;
            case 9011: goto L9;
            case 9012: goto L7;
            case 9013: goto L5;
            default: goto L4;
        };
    L5:
        return "NOT_FOUND";
    L7:
        return "INVALID_REQUEST";
    L9:
        return "REQUEST_DENIED";
    L11:
        return "OVER_QUERY_LIMIT";
    L4:
        return CommonStatusCodes.getStatusCodeString(r0);
    }

    public static boolean isError(int r0) {
        if (r0 <= 0) goto L5;
        return true;
    L5:
        return false;
    }
}
