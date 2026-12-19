package com.tradplus.ads.facebook;

import com.facebook.ads.AdError;
import com.tradplus.ads.base.common.TPError;

/* JADX INFO: loaded from: classes4.dex */
public class FacebookErrorUtil {
    public FacebookErrorUtil() {
    }

    public static TPError getTradPlusErrorCode(AdError r3) {
        TPError r0 = new TPError();
        int r1 = r3.getErrorCode();
        if (r1 != 2000) goto L5;
        String r2 = "Unable to parse response from server.";
    L11:
        r0.setTpErrorCode(r2);
        r0.setErrorCode(r3.getErrorCode() + "");
        r0.setErrorMessage(r3.getErrorMessage());
        return r0;
    L5:
        if (r1 == 2002) goto L12;
        switch(r1) {
            case 1000: goto L10;
            case 1001: goto L9;
            case 1002: goto L8;
            default: goto L7;
        };
    L7:
        r2 = "Unspecified error.";
        goto L11
    L8:
        r2 = "Ad was re-loaded too frequently";
        goto L11
    L9:
        r2 = "Third-party network failed to provide an ad.";
        goto L11
    L10:
        r2 = "Network is unavailable.";
        goto L11
    L12:
        r2 = "Unable to download images or Video associated with ad.";
        goto L11
    }
}
