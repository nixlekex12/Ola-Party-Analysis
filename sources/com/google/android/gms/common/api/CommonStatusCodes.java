package com.google.android.gms.common.api;

import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;

/* JADX INFO: loaded from: classes2.dex */
public class CommonStatusCodes {

    @Deprecated
    public static final int SERVICE_DISABLED = 3;

    @Deprecated
    public static final int SERVICE_VERSION_UPDATE_REQUIRED = 2;

    @KeepForSdk
    protected CommonStatusCodes() {
    }

    @NonNull
    public static String getStatusCodeString(int r2) {
        switch(r2) {
            case -1: goto L43;
            case 0: goto L41;
            case 1: goto L4;
            case 2: goto L39;
            case 3: goto L37;
            case 4: goto L35;
            case 5: goto L33;
            case 6: goto L31;
            case 7: goto L29;
            case 8: goto L27;
            case 9: goto L4;
            case 10: goto L25;
            case 11: goto L4;
            case 12: goto L4;
            case 13: goto L23;
            case 14: goto L21;
            case 15: goto L19;
            case 16: goto L17;
            case 17: goto L15;
            case 18: goto L13;
            case 19: goto L11;
            case 20: goto L9;
            case 21: goto L7;
            case 22: goto L5;
            default: goto L4;
        };
    L5:
        return "RECONNECTION_TIMED_OUT";
    L7:
        return "RECONNECTION_TIMED_OUT_DURING_UPDATE";
    L9:
        return "CONNECTION_SUSPENDED_DURING_CALL";
    L11:
        return "REMOTE_EXCEPTION";
    L13:
        return "DEAD_CLIENT";
    L15:
        return "API_NOT_CONNECTED";
    L17:
        return "CANCELED";
    L19:
        return "TIMEOUT";
    L21:
        return "INTERRUPTED";
    L23:
        return "ERROR";
    L25:
        return "DEVELOPER_ERROR";
    L27:
        return "INTERNAL_ERROR";
    L29:
        return "NETWORK_ERROR";
    L31:
        return "RESOLUTION_REQUIRED";
    L33:
        return "INVALID_ACCOUNT";
    L35:
        return "SIGN_IN_REQUIRED";
    L37:
        return "SERVICE_DISABLED";
    L39:
        return "SERVICE_VERSION_UPDATE_REQUIRED";
    L41:
        return "SUCCESS";
    L43:
        return "SUCCESS_CACHE";
    L4:
        return "unknown status code: " + r2;
    }
}
