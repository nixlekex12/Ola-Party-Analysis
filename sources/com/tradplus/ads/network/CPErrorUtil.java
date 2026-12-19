package com.tradplus.ads.network;

import com.tradplus.ads.base.common.TPError;
import com.tradplus.crosspro.network.base.CPError;

/* JADX INFO: loaded from: classes4.dex */
public class CPErrorUtil {
    public CPErrorUtil() {
    }

    public static TPError getErrorCode(int r2, String r3) {
        TPError r0 = new TPError("Can not init config data.");
        r0.setErrorCode(TPError.parseErrorCode(r2));
        r0.setErrorMessage(r3);
        return r0;
    }

    public static TPError getTradPlusErrorCode(CPError r3) {
        TPError r0 = new TPError();
        String r1 = r3.getCode();
        r1.hashCode();
        if (r1.equals("201") == false) goto L5;
        String r2 = "Third-party network failed to respond in a timely manner.";
    L8:
        r0.setTpErrorCode(r2);
        r0.setErrorCode(r3.getCode() + "");
        r0.setErrorMessage(r3.getDesc());
        return r0;
    L5:
        if (r1.equals("301") == true) goto L7;
        r2 = "Unspecified error.";
        goto L8
    L7:
        r2 = "Third-party network failed to provide an ad.";
        goto L8
    }
}
