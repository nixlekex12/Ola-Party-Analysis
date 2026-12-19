package com.facebook.ads.redexgen.X;

import com.facebook.ads.AdError;
import com.facebook.ads.internal.protocol.AdErrorType;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class L1 {
    public static AdError A00(C3386Jb r3) {
        if (r3.A03().isPublicError() == false) goto L7;
        return new AdError(r3.A03().getErrorCode(), r3.A04());
    L7:
        return new AdError(AdErrorType.UNKNOWN_ERROR.getErrorCode(), AdErrorType.UNKNOWN_ERROR.getDefaultErrorMessage());
    }
}
