package com.tradplus.ads.fpangolin;

import com.tradplus.ads.base.common.TPError;

/* JADX INFO: loaded from: classes4.dex */
public class PangleErrorUtil {
    public PangleErrorUtil() {
    }

    public static TPError getTradPlusErrorCode(int r2, String r3) {
        TPError r0 = new TPError();
        if (r2 != 40006) goto L5;
        String r1 = "The PlacementId was incorrect";
    L12:
        r0.setTpErrorCode(r1);
        r0.setErrorCode(r2 + "");
        r0.setErrorMessage(r3);
        return r0;
    L5:
        if (r2 != 40016) goto L7;
        r1 = "Configuration Error Occurred. Please check your appID and placementIDs.";
        goto L12
    L7:
        if (r2 == 40020) goto L9;
        r1 = "Unspecified error.";
        goto L12
    L9:
        r1 = "Frequency is limited";
        goto L12
    }
}
