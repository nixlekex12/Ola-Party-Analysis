package com.tradplus.ads.google;

import com.google.android.gms.ads.LoadAdError;
import com.tradplus.ads.base.common.TPError;

/* JADX INFO: loaded from: classes4.dex */
public class GoogleErrorUtil {
    public GoogleErrorUtil() {
    }

    public static TPError getTradPlusErrorCode(TPError r1, LoadAdError r2) {
        r1.setErrorMessage(r2.getMessage());
        r1.setErrorCode(r2.getCode() + "");
        return r1;
    }
}
