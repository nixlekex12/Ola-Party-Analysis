package com.google.android.gms.auth.api.phone;

import androidx.annotation.NonNull;
import com.google.android.gms.common.api.CommonStatusCodes;

/* JADX INFO: loaded from: classes2.dex */
public final class SmsRetrieverStatusCodes extends CommonStatusCodes {
    private SmsRetrieverStatusCodes() {
    }

    @NonNull
    public static String getStatusCodeString(int r0) {
        switch(r0) {
            case 36500: goto L9;
            case 36501: goto L7;
            case 36502: goto L5;
            default: goto L4;
        };
    L5:
        return "USER_PERMISSION_REQUIRED";
    L7:
        return "API_NOT_AVAILABLE";
    L9:
        return "PLATFORM_NOT_SUPPORTED";
    L4:
        return CommonStatusCodes.getStatusCodeString(r0);
    }
}
