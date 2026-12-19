package com.google.android.gms.auth.api.signin;

import androidx.annotation.NonNull;
import com.google.android.gms.common.api.CommonStatusCodes;

/* JADX INFO: loaded from: classes2.dex */
public final class GoogleSignInStatusCodes extends CommonStatusCodes {
    private GoogleSignInStatusCodes() {
    }

    @NonNull
    public static String getStatusCodeString(int r0) {
        switch(r0) {
            case 12500: goto L9;
            case 12501: goto L7;
            case 12502: goto L5;
            default: goto L4;
        };
    L5:
        return "Sign-in in progress";
    L7:
        return "Sign in action cancelled";
    L9:
        return "A non-recoverable sign in failure occurred";
    L4:
        return CommonStatusCodes.getStatusCodeString(r0);
    }
}
