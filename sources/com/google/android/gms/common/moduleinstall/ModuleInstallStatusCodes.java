package com.google.android.gms.common.moduleinstall;

import androidx.annotation.NonNull;
import com.google.android.gms.common.api.CommonStatusCodes;

/* JADX INFO: loaded from: classes2.dex */
public final class ModuleInstallStatusCodes extends CommonStatusCodes {
    private ModuleInstallStatusCodes() {
    }

    @NonNull
    public static String getStatusCodeString(int r0) {
        switch(r0) {
            case 46000: goto L11;
            case 46001: goto L9;
            case 46002: goto L7;
            case 46003: goto L5;
            default: goto L4;
        };
    L5:
        return "INSUFFICIENT_STORAGE";
    L7:
        return "MODULE_NOT_FOUND";
    L9:
        return "NOT_ALLOWED_MODULE";
    L11:
        return "UNKNOWN_MODULE";
    L4:
        return CommonStatusCodes.getStatusCodeString(r0);
    }
}
