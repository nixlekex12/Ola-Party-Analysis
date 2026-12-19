package com.google.android.gms.auth.api.accounttransfer;

import androidx.annotation.NonNull;
import com.google.android.gms.common.api.CommonStatusCodes;

/* JADX INFO: loaded from: classes2.dex */
public final class AccountTransferStatusCodes extends CommonStatusCodes {
    private AccountTransferStatusCodes() {
    }

    @NonNull
    public static String getStatusCodeString(int r0) {
        switch(r0) {
            case 20500: goto L13;
            case 20501: goto L11;
            case 20502: goto L9;
            case 20503: goto L7;
            case 20504: goto L5;
            default: goto L4;
        };
    L5:
        return "SESSION_INACTIVE";
    L7:
        return "CHALLENGE_NOT_ALLOWED";
    L9:
        return "INVALID_REQUEST";
    L11:
        return "NO_DATA_AVAILABLE";
    L13:
        return "NOT_ALLOWED_SECURITY";
    L4:
        return CommonStatusCodes.getStatusCodeString(r0);
    }
}
